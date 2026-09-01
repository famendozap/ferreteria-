package com.ferreteria.pedidos.service;
import com.ferreteria.pedidos.dto.DetallePedidoDTO;
import com.ferreteria.pedidos.dto.PedidoRequestDTO;
import com.ferreteria.pedidos.model.*;
import com.ferreteria.pedidos.repository.PedidoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {
    private static final Logger log = LoggerFactory.getLogger(PedidoService.class);

    @Autowired
    private PedidoRepository repository;
    @Autowired
    private RestTemplate restTemplate;

    /**
     * Crea el pedido a partir del carrito que envia el frontend. El
     * subtotal/total se recalculan en el backend (nunca se confia en lo
     * que mande el cliente), y al confirmar se descuenta el stock
     * llamando al microservicio de Inventario via Eureka (lb://INVENTARIO).
     */
    public Pedido crear(PedidoRequestDTO request) {
        Pedido pedido = new Pedido();
        pedido.setMailCliente(request.getMailCliente());
        pedido.setTipoEntrega(request.getTipoEntrega());
        pedido.setDireccionDespacho(request.getDireccionDespacho());
        pedido.setComuna(request.getComuna());
        pedido.setFormaPago(request.getFormaPago());
        pedido.setEstado(EstadoPedido.PENDIENTE);

        int subtotal = 0;
        for (DetallePedidoDTO d : request.getDetalle()) {
            DetallePedido detalle = new DetallePedido();
            detalle.setPedido(pedido);
            detalle.setCodigoProducto(d.getCodigoProducto());
            detalle.setNombreProducto(d.getNombreProducto());
            detalle.setPrecioUnitario(d.getPrecioUnitario());
            detalle.setCantidad(d.getCantidad());
            int sub = d.getPrecioUnitario() * d.getCantidad();
            detalle.setSubtotal(sub);
            subtotal += sub;
            pedido.getDetalle().add(detalle);
        }

        int costoDespacho = 0;
        if (pedido.getTipoEntrega() == TipoEntrega.DESPACHO_OBRA && pedido.getComuna() != null) {
            costoDespacho = consultarCostoDespacho(pedido.getComuna());
        }

        pedido.setSubtotal(subtotal);
        pedido.setCostoDespacho(costoDespacho);
        pedido.setTotal(subtotal + costoDespacho);

        Pedido guardado = repository.save(pedido);
        descontarStockEnInventario(guardado);
        return guardado;
    }

    /** Llama al microservicio de Despacho para obtener el costo segun la comuna. Si no responde, no bloquea el pedido (queda en 0 y se ajusta manualmente). */
    private int consultarCostoDespacho(String comuna) {
        try {
            var respuesta = restTemplate.getForObject(
                    "http://DESPACHO/despacho/verificar/" + comuna, java.util.Map.class);
            if (respuesta != null && Boolean.TRUE.equals(respuesta.get("cubierta"))) {
                Object costo = respuesta.get("costoDespacho");
                return costo != null ? ((Number) costo).intValue() : 0;
            }
        } catch (Exception e) {
            log.warn("No se pudo consultar el microservicio de Despacho: {}", e.getMessage());
        }
        return 0;
    }

    /** Descuenta stock en Inventario por cada linea del pedido. Si Inventario no responde, el pedido igual queda creado (se reconcilia despues) y solo se deja registro en el log. */
    private void descontarStockEnInventario(Pedido pedido) {
        for (DetallePedido d : pedido.getDetalle()) {
            try {
                restTemplate.patchForObject(
                        "http://INVENTARIO/productos/descontar-stock/" + d.getCodigoProducto() + "/" + d.getCantidad(),
                        null, Object.class);
            } catch (Exception e) {
                log.warn("No se pudo descontar stock de {} en Inventario: {}", d.getCodigoProducto(), e.getMessage());
            }
        }
    }

    public List<Pedido> listarPorCliente(String mail) {
        return repository.findByMailClienteOrderByFechaCreacionDesc(mail);
    }
    public List<Pedido> listarTodos() {
        return repository.findAll();
    }
    public List<Pedido> listarPorEstado(EstadoPedido estado) {
        return repository.findByEstado(estado);
    }
    public Optional<Pedido> buscarPorId(Integer id) {
        return repository.findById(id);
    }
    public Optional<Pedido> actualizarEstado(Integer id, EstadoPedido estado) {
        return repository.findById(id).map(p -> {
            p.setEstado(estado);
            return repository.save(p);
        });
    }
}

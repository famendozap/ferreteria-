package com.ferreteria.inventario.service;
import com.ferreteria.inventario.dto.ProductoDTO;
import com.ferreteria.inventario.model.Producto;
import com.ferreteria.inventario.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductoService {
    @Autowired
    private ProductoRepository repository;

    public String estadoStock(Producto p) {
        if (p.getStock() <= 0) return "SIN_STOCK";
        if (p.getStock() <= p.getStockMinimo()) return "BAJO";
        return "OK";
    }

    public ProductoDTO toDTO(Producto p) {
        return new ProductoDTO(p.getId(), p.getCodigo(), p.getCategoria(), p.getSubcategoria(),
                p.getNombre(), p.getMarca(), p.getUnidad(), p.getPrecioVenta(), p.getStock(), estadoStock(p));
    }

    public List<ProductoDTO> listar() {
        return repository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }
    public Optional<ProductoDTO> buscarPorId(Integer id) {
        return repository.findById(id).map(this::toDTO);
    }
    public Optional<ProductoDTO> buscarPorCodigo(String codigo) {
        return repository.findByCodigo(codigo).map(this::toDTO);
    }
    public List<ProductoDTO> buscarPorCategoria(String categoria) {
        return repository.findByCategoriaIgnoreCase(categoria).stream().map(this::toDTO).collect(Collectors.toList());
    }
    public List<ProductoDTO> buscarPorNombre(String nombre) {
        return repository.findByNombreContainingIgnoreCase(nombre).stream().map(this::toDTO).collect(Collectors.toList());
    }
    public List<ProductoDTO> conStockBajo() {
        return repository.findConStockBajo().stream().map(this::toDTO).collect(Collectors.toList());
    }
    public Producto guardar(Producto producto) {
        return repository.save(producto);
    }
    public Optional<Producto> actualizar(Integer id, Producto datosNuevos) {
        return repository.findById(id).map(p -> {
            p.setCategoria(datosNuevos.getCategoria());
            p.setSubcategoria(datosNuevos.getSubcategoria());
            p.setNombre(datosNuevos.getNombre());
            p.setMarca(datosNuevos.getMarca());
            p.setUnidad(datosNuevos.getUnidad());
            p.setPrecioCompra(datosNuevos.getPrecioCompra());
            p.setPrecioVenta(datosNuevos.getPrecioVenta());
            p.setStock(datosNuevos.getStock());
            p.setStockMinimo(datosNuevos.getStockMinimo());
            return repository.save(p);
        });
    }
    // Usado por el microservicio de Pedidos (via API REST) para descontar stock al confirmar un pedido.
    public Optional<Producto> descontarStock(String codigo, Integer cantidad) {
        return repository.findByCodigo(codigo).map(p -> {
            int nuevoStock = Math.max(0, p.getStock() - cantidad);
            p.setStock(nuevoStock);
            return repository.save(p);
        });
    }
    public boolean eliminar(Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}

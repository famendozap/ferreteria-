package com.ferreteria.pedidos.repository;
import com.ferreteria.pedidos.model.EstadoPedido;
import com.ferreteria.pedidos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
    List<Pedido> findByMailClienteOrderByFechaCreacionDesc(String mailCliente);
    List<Pedido> findByEstado(EstadoPedido estado);
}

package com.ferreteria.despacho.repository;
import com.ferreteria.despacho.model.ZonaCobertura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
@Repository
public interface ZonaCoberturaRepository extends JpaRepository<ZonaCobertura, Integer> {
    Optional<ZonaCobertura> findByComunaIgnoreCase(String comuna);
    List<ZonaCobertura> findByActivaTrue();
}

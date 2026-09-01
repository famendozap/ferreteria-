package com.ferreteria.despacho.service;
import com.ferreteria.despacho.dto.CoberturaResponseDTO;
import com.ferreteria.despacho.model.ZonaCobertura;
import com.ferreteria.despacho.repository.ZonaCoberturaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DespachoService {
    @Autowired
    private ZonaCoberturaRepository repository;

    public List<ZonaCobertura> listar() {
        return repository.findByActivaTrue();
    }

    public CoberturaResponseDTO verificarCobertura(String comuna) {
        Optional<ZonaCobertura> zona = repository.findByComunaIgnoreCase(comuna);
        if (zona.isEmpty() || !Boolean.TRUE.equals(zona.get().getActiva())) {
            return new CoberturaResponseDTO(false, comuna, null,
                    "Esa comuna aun no esta dentro de la zona de cobertura. Puedes retirar en tienda.");
        }
        ZonaCobertura z = zona.get();
        return new CoberturaResponseDTO(true, z.getComuna(), z.getCostoDespacho(),
                "Cobertura confirmada para " + z.getComuna() + ".");
    }

    public ZonaCobertura guardar(ZonaCobertura zona) {
        return repository.save(zona);
    }
    public boolean eliminar(Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}

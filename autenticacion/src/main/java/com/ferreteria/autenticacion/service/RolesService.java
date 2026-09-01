package com.ferreteria.autenticacion.service;
import com.ferreteria.autenticacion.model.Roles;
import com.ferreteria.autenticacion.repository.RolesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class RolesService {
    @Autowired
    private RolesRepository repository;
    public List<Roles> listar() {
        return repository.findAll();
    }
    public Roles guardar(Roles roles) {
        return repository.save(roles);
    }
}

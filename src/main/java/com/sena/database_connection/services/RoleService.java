package com.sena.database_connection.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sena.database_connection.entities.Role;
import com.sena.database_connection.repositories.RoleRepository;

@Service
public class RoleService {

    // Repositorio encargado de las operaciones sobre la tabla roles
    private RoleRepository repository;

    // Constructor con inyección de dependencias
    public RoleService(RoleRepository repository) {
        this.repository = repository;
    }

    // Método para obtener todos los roles registrados
    public List<Role> obtenerTodos() {
        return this.repository.findAll();
    }

    // Método para obtener un rol por id
    public Optional<Role> porId(Long id) {
        return this.repository.findById(id);
    }

    // Método para crear un rol
    public Role crear(Role role) {
        return this.repository.save(role);
    }

    // Método para actualizar un rol existente
    public Role actualizar(Role role) {
        Optional<Role> roleFound = this.porId(role.getId());

        if (roleFound.isEmpty()) {
            return null;
        }

        return this.repository.save(role);
    }

    // Método para eliminar un rol por id
    public Role eliminar(Long id) {
        Optional<Role> roleFound = this.porId(id);

        if (roleFound.isEmpty()) {
            return null;
        }

        this.repository.delete(roleFound.get());
        return roleFound.get();
    }
}

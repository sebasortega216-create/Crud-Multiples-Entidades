package com.sena.database_connection.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sena.database_connection.entities.Profile;
import com.sena.database_connection.repositories.ProfileRepository;

@Service
public class ProfileService {

    // Repositorio encargado de las operaciones sobre la tabla profiles
    private ProfileRepository repository;

    // Constructor con inyección de dependencias
    public ProfileService(ProfileRepository repository) {
        this.repository = repository;
    }

    // Método para obtener todos los perfiles registrados
    public List<Profile> obtenerTodos() {
        return this.repository.findAll();
    }

    // Método para obtener un perfil por id
    public Optional<Profile> porId(Long id) {
        return this.repository.findById(id);
    }

    // Método para crear un perfil
    public Profile crear(Profile profile) {
        return this.repository.save(profile);
    }

    // Método para actualizar un perfil existente
    public Profile actualizar(Profile profile) {
        Optional<Profile> profileFound = this.porId(profile.getId());

        if (profileFound.isEmpty()) {
            return null;
        }

        return this.repository.save(profile);
    }

    // Método para eliminar un perfil por id
    public Profile eliminar(Long id) {
        Optional<Profile> profileFound = this.porId(id);

        if (profileFound.isEmpty()) {
            return null;
        }

        this.repository.delete(profileFound.get());
        return profileFound.get();
    }
}

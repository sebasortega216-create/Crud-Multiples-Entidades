package com.sena.database_connection.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.database_connection.dtos.ProfileDto;
import com.sena.database_connection.entities.Profile;
import com.sena.database_connection.entities.User;
import com.sena.database_connection.services.ProfileService;

@RestController
@RequestMapping("/profile")
public class ProfileController {

    // Servicio encargado de la lógica de perfiles
    private ProfileService service;

    // Constructor con inyección de dependencias
    public ProfileController(ProfileService service) {
        this.service = service;
    }

    // Endpoint para obtener todos los perfiles
    @GetMapping()
    public List<Profile> get() {
        return this.service.obtenerTodos();
    }

    // Endpoint para obtener un perfil por id
    @GetMapping("/{id}")
    public ResponseEntity<Profile> getById(@PathVariable("id") Long id) {
        Optional<Profile> profile = this.service.porId(id);

        if (profile.isEmpty()) {
            return ResponseEntity.status(404).body(null);
        }

        return ResponseEntity.status(200).body(profile.get());
    }

    // Endpoint para crear un perfil
    @PostMapping
    public Profile create(@RequestBody ProfileDto body) {
        Profile profile = new Profile();

        profile.setUsername(body.getUsername());
        profile.setDescription(body.getDescription());

        // Se asocia el usuario mediante el id recibido
        if (body.getUserId() != null) {
            User user = new User();
            user.setId(body.getUserId());
            profile.setUser(user);
        }

        return this.service.crear(profile);
    }

    // Endpoint para actualizar un perfil existente
    @PutMapping("/{id}")
    public ResponseEntity<Profile> update(@PathVariable("id") Long id, @RequestBody ProfileDto body) {
        Profile profile = new Profile();

        profile.setId(id);
        profile.setUsername(body.getUsername());
        profile.setDescription(body.getDescription());

        if (body.getUserId() != null) {
            User user = new User();
            user.setId(body.getUserId());
            profile.setUser(user);
        }

        Profile profileUpdated = this.service.actualizar(profile);

        if (profileUpdated == null) {
            return ResponseEntity.status(404).body(null);
        }

        return ResponseEntity.status(200).body(profileUpdated);
    }

    // Endpoint para eliminar un perfil por id
    @DeleteMapping("/{id}")
    public ResponseEntity<Profile> delete(@PathVariable("id") Long id) {
        Profile profileDeleted = this.service.eliminar(id);

        if (profileDeleted == null) {
            return ResponseEntity.status(404).body(null);
        }

        return ResponseEntity.status(200).body(profileDeleted);
    }
}

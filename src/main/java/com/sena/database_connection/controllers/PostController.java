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

import com.sena.database_connection.dtos.PostDto;
import com.sena.database_connection.entities.Post;
import com.sena.database_connection.entities.User;
import com.sena.database_connection.services.PostService;

@RestController
@RequestMapping("/post")
public class PostController {

    // Servicio encargado de la lógica de posts
    private PostService service;

    // Constructor con inyección de dependencias
    public PostController(PostService service) {
        this.service = service;
    }

    // Endpoint para obtener todos los posts
    @GetMapping()
    public List<Post> get() {
        return this.service.obtenerTodos();
    }

    // Endpoint para obtener un post por id
    @GetMapping("/{id}")
    public ResponseEntity<Post> getById(@PathVariable("id") Long id) {
        Optional<Post> post = this.service.porId(id);

        if (post.isEmpty()) {
            return ResponseEntity.status(404).body(null);
        }

        return ResponseEntity.status(200).body(post.get());
    }

    // Endpoint para crear un post
    @PostMapping
    public Post create(@RequestBody PostDto body) {
        Post post = new Post();

        post.setTitle(body.getTitle());
        post.setDescription(body.getDescription());
        post.setLikes(body.getLikes());

        // Se asocia el usuario mediante el id recibido
        if (body.getUserId() != null) {
            User user = new User();
            user.setId(body.getUserId());
            post.setUser(user);
        }

        return this.service.crear(post);
    }

    // Endpoint para actualizar un post existente
    @PutMapping("/{id}")
    public ResponseEntity<Post> update(@PathVariable("id") Long id, @RequestBody PostDto body) {
        Post post = new Post();

        post.setId(id);
        post.setTitle(body.getTitle());
        post.setDescription(body.getDescription());
        post.setLikes(body.getLikes());

        if (body.getUserId() != null) {
            User user = new User();
            user.setId(body.getUserId());
            post.setUser(user);
        }

        Post postUpdated = this.service.actualizar(post);

        if (postUpdated == null) {
            return ResponseEntity.status(404).body(null);
        }

        return ResponseEntity.status(200).body(postUpdated);
    }

    // Endpoint para eliminar un post por id
    @DeleteMapping("/{id}")
    public ResponseEntity<Post> delete(@PathVariable("id") Long id) {
        Post postDeleted = this.service.eliminar(id);

        if (postDeleted == null) {
            return ResponseEntity.status(404).body(null);
        }

        return ResponseEntity.status(200).body(postDeleted);
    }
}

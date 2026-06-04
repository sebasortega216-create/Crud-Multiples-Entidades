package com.sena.database_connection.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sena.database_connection.entities.Post;
import com.sena.database_connection.repositories.PostRepository;

@Service
public class PostService {

    // Repositorio encargado de las operaciones sobre la tabla posts
    private PostRepository repository;

    // Constructor con inyección de dependencias
    public PostService(PostRepository repository) {
        this.repository = repository;
    }

    // Método para obtener todos los posts registrados
    public List<Post> obtenerTodos() {
        return this.repository.findAll();
    }

    // Método para obtener un post por id
    public Optional<Post> porId(Long id) {
        return this.repository.findById(id);
    }

    // Método para crear un post
    public Post crear(Post post) {
        return this.repository.save(post);
    }

    // Método para actualizar un post existente
    public Post actualizar(Post post) {
        Optional<Post> postFound = this.porId(post.getId());

        if (postFound.isEmpty()) {
            return null;
        }

        return this.repository.save(post);
    }

    // Método para eliminar un post por id
    public Post eliminar(Long id) {
        Optional<Post> postFound = this.porId(id);

        if (postFound.isEmpty()) {
            return null;
        }

        this.repository.delete(postFound.get());
        return postFound.get();
    }
}

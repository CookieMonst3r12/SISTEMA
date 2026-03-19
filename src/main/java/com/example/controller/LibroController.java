package com.example.controller;

import com.example.model.Libro;
import com.example.repository.LibroRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroRepository repo;

    public LibroController(LibroRepository repo) {
        this.repo = repo;
    }

    // GET - Listar todos los libros
    @GetMapping
    public List<Libro> listar() {
        return repo.findAll();
    }

    // GET - Obtener un libro por ID
    @GetMapping("/{id}")
    public Libro obtener(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    // POST - Agregar un nuevo libro
    @PostMapping
    public Libro agregar(@RequestBody Libro libro) {
        return repo.save(libro);
    }

    // DELETE - Eliminar un libro por ID
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
package com.example.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidad que representa un Libro en el Sistema Bibliotecario.
 * Se mapea a la tabla "libros" en la base de datos MySQL.
 */
@Entity
@Table(name = "libros")
public class Libro {

    /** Identificador único del libro, se autogenera */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Título del libro */
    private String titulo;

    /** Nombre del autor del libro */
    private String autor;

    /** Código ISBN único del libro */
    private String isbn;

    /** Categoría o género del libro */
    private String categoria;

    /** Cantidad de ejemplares disponibles */
    private Integer cantidad;

    /** Fecha y hora en que se registró el libro, se asigna automáticamente */
    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro = LocalDateTime.now();

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}
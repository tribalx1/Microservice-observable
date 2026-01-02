package com.example.bookservice.domain;

import jakarta.persistence.*;

/**
 * Entité représentant un livre dans la base de données.
 */
@Entity
@Table(name = "book")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 120)
    private String title;

    @Column(nullable = false, length = 80)
    private String author;

    @Column(nullable = false)
    private int stock;

    public Book() {}

    public Book(String title, String author, int stock) {
        this.title = title;
        this.author = author;
        this.stock = stock;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getStock() { return stock; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setStock(int stock) { this.stock = stock; }

    /**
     * Décrémente le stock du livre. Lève une exception si le stock est épuisé.
     */
    public void decrementStock() {
        if (stock <= 0) throw new IllegalStateException("Stock épuisé");
        stock--;
    }
}

package com.example.bookservice.web;

import com.example.bookservice.domain.Book;
import com.example.bookservice.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Contrôleur REST pour la gestion des livres.
 * Expose les endpoints CRUD et d'emprunt.
 */
@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    /**
     * Récupère tous les livres disponibles.
     */
    @GetMapping
    public List<Book> all() { return service.all(); }

    /**
     * Crée un nouveau livre.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody Book b) { return service.create(b); }

    /**
     * Emprunte un livre par son identifiant.
     */
    @PostMapping("/{id}/borrow")
    public BookService.BorrowResult borrow(@PathVariable long id) {
        return service.borrow(id);
    }
}

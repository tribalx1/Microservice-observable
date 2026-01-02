package com.example.bookservice.service;

import com.example.bookservice.domain.Book;
import com.example.bookservice.repo.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Service métier pour la gestion des livres.
 * Fournit les opérations principales sur les livres.
 */
@Service
public class BookService {
    private final BookRepository repo;
    private final PricingClient pricing;

    public BookService(BookRepository repo, PricingClient pricing) {
        this.repo = repo;
        this.pricing = pricing;
    }

    /**
     * Retourne la liste de tous les livres.
     */
    public List<Book> all() {
        return repo.findAll();
    }

    /**
     * Crée un nouveau livre après vérification de l'unicité du titre.
     */
    public Book create(Book b) {
        repo.findByTitle(b.getTitle()).ifPresent(x -> {
            throw new IllegalArgumentException("Titre déjà utilisé");
        });
        return repo.save(b);
    }

    /**
     * Emprunte un livre (décrémente le stock et récupère le prix).
     */
    @Transactional
    public BorrowResult borrow(long id) {
        // Verrouillage pessimiste sur la ligne du livre
        Book book = repo.findByIdForUpdate(id)
                .orElseThrow(() -> new IllegalArgumentException("Livre non trouvé"));
        book.decrementStock(); // Peut lever une exception si stock épuisé
        double price = pricing.getPrice(id);
        return new BorrowResult(book.getId(), book.getTitle(), book.getStock(), price);
    }

    /**
     * Structure de retour pour l'emprunt d'un livre.
     */
    public record BorrowResult(Long id, String title, int stockLeft, double price) {}
}

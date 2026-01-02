package com.example.bookservice.repo;

import com.example.bookservice.domain.Book;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

/**
 * Interface d'accès aux livres en base de données.
 * Fournit des méthodes de recherche personnalisées.
 */
public interface BookRepository extends JpaRepository<Book, Long> {
    /**
     * Recherche un livre par son titre.
     */
    Optional<Book> findByTitle(String title);

    /**
     * Recherche un livre par son id avec verrouillage pessimiste.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select b from Book b where b.id = :id")
    Optional<Book> findByIdForUpdate(@Param("id") Long id);
}

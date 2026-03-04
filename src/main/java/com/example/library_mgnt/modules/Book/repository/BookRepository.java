package com.example.library_mgnt.modules.Book.repository;

import com.example.library_mgnt.modules.Book.entity.Book;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, String>, JpaSpecificationExecutor<Book> {
    // Find by status
    List<Book> findByStatus(Book.BookStatus status);

    // Find available books (at least 1 copy available)
    List<Book> findByCopiesAvailableGreaterThan(Integer copies);

    // Full-text search by title or author (case-insensitive)
    @Query("SELECT b FROM Book b WHERE " +
            "LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(b.author) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Book> searchByKeyword(@Param("keyword") String keyword);

    // Find by genre (case-insensitive)
    List<Book> findByGenreIgnoreCase(String genre);

    // Find by author (case-insensitive, partial match)
    List<Book> findByAuthorContainingIgnoreCase(String author);

    boolean existsByTitleAndAuthor(@NotBlank(message = "Title is required") String title, @NotBlank(message = "Author is required") String author);
}

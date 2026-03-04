package com.example.library_mgnt.modules.Book.controller;

import com.example.library_mgnt.modules.Book.dto.BookDTO;
import com.example.library_mgnt.modules.Book.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    // ── POST /api/books ───────────────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<BookDTO.Response> addBook(@Valid @RequestBody BookDTO.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.addBook(request));
    }

    // ── GET /api/books/{id} ───────────────────────────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<BookDTO.Response> getBookById(@PathVariable String id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    // ── GET /api/books ────────────────────────────────────────────────────────
    // Supports pagination: ?page=0&size=10&sort=title,asc
    @GetMapping
    public ResponseEntity<Page<BookDTO.Response>> getAllBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(bookService.getAllBooks(pageable));
    }

    // ── GET /api/books/available ──────────────────────────────────────────────
    @GetMapping("/available")
    public ResponseEntity<List<BookDTO.Response>> getAvailableBooks() {
        return ResponseEntity.ok(bookService.getAvailableBooks());
    }

    // ── GET /api/books/search?keyword=java ───────────────────────────────────
    @GetMapping("/search")
    public ResponseEntity<List<BookDTO.Response>> searchByKeyword(@RequestParam String keyword) {
        return ResponseEntity.ok(bookService.searchByKeyword(keyword));
    }

    // ── GET /api/books/genre/{genre} ──────────────────────────────────────────
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<BookDTO.Response>> getByGenre(@PathVariable String genre) {
        return ResponseEntity.ok(bookService.getBooksByGenre(genre));
    }

    // ── POST /api/books/filter ────────────────────────────────────────────────
    // Flexible multi-field filter with pagination
    @PostMapping("/filter")
    public ResponseEntity<Page<BookDTO.Response>> filterBooks(
            @RequestBody BookDTO.SearchRequest filters,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(bookService.filterBooks(filters, pageable));
    }

    // ── PUT /api/books/{id} ───────────────────────────────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<BookDTO.Response> updateBook(
            @PathVariable String id,
            @Valid @RequestBody BookDTO.Request request) {
        return ResponseEntity.ok(bookService.updateBook(id, request));
    }

    // ── DELETE /api/books/{id} ────────────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable String id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}


package com.example.library_mgnt.modules.Book.service;

import com.example.library_mgnt.modules.Book.dto.BookDTO;
import com.example.library_mgnt.modules.Book.dto.BookMapper;
import com.example.library_mgnt.modules.Book.entity.Book;
import com.example.library_mgnt.modules.Book.repository.BookRepository;
import com.example.library_mgnt.modules.Book.repository.BookSpecification;
import com.example.library_mgnt.modules.Book.exception.DuplicateResourceException;
import com.example.library_mgnt.modules.Book.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    // ── CREATE ────────────────────────────────────────────────────────────────

    public BookDTO.Response addBook(BookDTO.Request request) {
        if (bookRepository.existsByTitleAndAuthor(request.getTitle(), request.getAuthor())) {
            throw new DuplicateResourceException("A book with ISBN " + request.getTitle() +  "by " + request.getAuthor() + " already exists.");
        }
        if (request.getCopiesAvailable() > request.getTotalCopies()) {
            throw new IllegalArgumentException("Copies available cannot exceed total copies.");
        }
        Book book = bookMapper.toEntity(request);
        Book saved = bookRepository.save(book);
        return bookMapper.toResponse(saved);
    }

    // ── READ ──────────────────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public BookDTO.Response getBookById(String id) {
        Book book = findBookOrThrow(id);
        return bookMapper.toResponse(book);
    }



    @Transactional(readOnly = true)
    public Page<BookDTO.Response> getAllBooks(Pageable pageable) {
        return bookRepository.findAll(pageable)
                .map(bookMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public List<BookDTO.Response> getAvailableBooks() {
        return bookRepository.findByCopiesAvailableGreaterThan(0)
                .stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }

    // ── SEARCH & FILTER ───────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<BookDTO.Response> searchByKeyword(String keyword) {
        return bookRepository.searchByKeyword(keyword)
                .stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<BookDTO.Response> filterBooks(BookDTO.SearchRequest filters, Pageable pageable) {
        return bookRepository.findAll(BookSpecification.withFilters(filters), pageable)
                .map(bookMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public List<BookDTO.Response> getBooksByGenre(String genre) {
        return bookRepository.findByGenreIgnoreCase(genre)
                .stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }


    // ── UPDATE ────────────────────────────────────────────────────────────────

    public BookDTO.Response updateBook(String id, BookDTO.Request request) {
        Book book = findBookOrThrow(id);

        if (request.getCopiesAvailable() > request.getTotalCopies()) {
            throw new IllegalArgumentException("Copies available cannot exceed total copies.");
        }

        bookMapper.updateEntity(book, request);
        Book updated = bookRepository.save(book);
        return bookMapper.toResponse(updated);
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    public void deleteBook(String id) {
        Book book = findBookOrThrow(id);
        bookRepository.delete(book);
    }

    // ── HELPERS ───────────────────────────────────────────────────────────────

    private Book findBookOrThrow(String id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book with ID " + id + " not found."));
    }
}


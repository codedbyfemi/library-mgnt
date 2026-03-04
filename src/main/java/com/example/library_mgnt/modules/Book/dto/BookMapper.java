package com.example.library_mgnt.modules.Book.dto;

import com.example.library_mgnt.modules.Book.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public Book toEntity(BookDTO.Request dto) {
        return Book.builder()
                .title(dto.getTitle())
                .author(dto.getAuthor())
                .genre(dto.getGenre())
                .totalCopies(dto.getTotalCopies())
                .copiesAvailable(dto.getCopiesAvailable())
                .build();
    }

    public BookDTO.Response toResponse(Book book) {
        return BookDTO.Response.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .genre(book.getGenre())
                .copiesAvailable(book.getCopiesAvailable())
                .totalCopies(book.getTotalCopies())
                .status(book.getStatus())
                .createdAt(book.getCreatedAt())
                .updatedAt(book.getUpdatedAt())
                .build();
    }

    public void updateEntity(Book book, BookDTO.Request dto) {
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setGenre(dto.getGenre());
        book.setTotalCopies(dto.getTotalCopies());
        book.setCopiesAvailable(dto.getCopiesAvailable());
    }
}


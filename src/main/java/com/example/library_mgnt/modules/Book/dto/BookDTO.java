package com.example.library_mgnt.modules.Book.dto;

import com.example.library_mgnt.modules.Book.entity.Book.BookStatus;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

public class BookDTO {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {

        @NotBlank(message = "Title is required")
        private String title;

        @NotBlank(message = "Author is required")
        private String author;

        @NotBlank(message = "Genre is required")
        private String genre;

        @NotNull(message = "Total copies is required")
        @Min(value = 1, message = "Total copies must be at least 1")
        private Integer totalCopies;

        @NotNull(message = "Copies available is required")
        @Min(value = 0, message = "Copies available cannot be negative")
        private Integer copiesAvailable;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private String id;
        private String title;
        private String author;
        private String genre;
        private Integer copiesAvailable;
        private Integer totalCopies;
        private BookStatus status;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SearchRequest {
        private String title;
        private String author;
        private String genre;
        private BookStatus status;
    }
}

package com.example.library_mgnt.modules.Book.repository;

import com.example.library_mgnt.modules.Book.dto.BookDTO;
import com.example.library_mgnt.modules.Book.entity.Book;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class BookSpecification {

    public static Specification<Book> withFilters(BookDTO.SearchRequest filters) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters.getTitle() != null && !filters.getTitle().isBlank()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("title")),
                        "%" + filters.getTitle().toLowerCase() + "%"
                ));
            }

            if (filters.getAuthor() != null && !filters.getAuthor().isBlank()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("author")),
                        "%" + filters.getAuthor().toLowerCase() + "%"
                ));
            }

            if (filters.getGenre() != null && !filters.getGenre().isBlank()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("genre")),
                        "%" + filters.getGenre().toLowerCase() + "%"
                ));
            }

            if (filters.getStatus() != null) {
                predicates.add(criteriaBuilder.equal(root.get("status"), filters.getStatus()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}

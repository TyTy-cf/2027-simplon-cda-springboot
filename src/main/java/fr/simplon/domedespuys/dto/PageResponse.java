package fr.simplon.domedespuys.dto;

import com.fasterxml.jackson.annotation.JsonView;
import org.springframework.data.domain.Page;

import java.util.List;

public record PageResponse<T>(
        @JsonView(Object.class) List<T> content,
        @JsonView(Object.class) int page,
        @JsonView(Object.class) int size,
        @JsonView(Object.class) long totalElements,
        @JsonView(Object.class) int totalPages) {

    public static <T> PageResponse<T> of(Page<T> page) {
        return new PageResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }
}
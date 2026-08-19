package com.ctechcompiler.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

// A DTO (Data Transfer Object) to safely send snippet data to the frontend
// without causing a JSON recursive loop with the User object.
@Getter
@Setter
@AllArgsConstructor
public class CodeSnippetDto {
    private Long id;
    private String title;
    private String code;
    private Integer durationMinutes;
    private LocalDateTime availableFrom;  // NEW
    private LocalDateTime availableTo;    // NEW
}
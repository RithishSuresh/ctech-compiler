package com.ctechcompiler.backend.service;

import com.ctechcompiler.backend.dto.CodeSnippetDto;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TestAccessService {

    /**
     * Check if test is accessible using DTO
     */
    public boolean isTestAccessible(CodeSnippetDto dto) {
        LocalDateTime now = LocalDateTime.now();

        // If no time restrictions, test is always accessible
        if (dto.getAvailableFrom() == null || dto.getAvailableTo() == null) {
            return true;
        }

        return now.isAfter(dto.getAvailableFrom()) && now.isBefore(dto.getAvailableTo());
    }
}
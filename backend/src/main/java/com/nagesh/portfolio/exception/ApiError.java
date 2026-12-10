package com.nagesh.portfolio.exception;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Standardized error payload returned by {@link GlobalExceptionHandler}.
 */
public record ApiError(
        int status,
        String error,
        String message,
        Map<String, String> fieldErrors,
        LocalDateTime timestamp
) {
}

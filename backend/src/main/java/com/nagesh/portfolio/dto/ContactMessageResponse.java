package com.nagesh.portfolio.dto;

import java.time.LocalDateTime;

/**
 * Response returned after saving or retrieving a contact message.
 */
public record ContactMessageResponse(
        Long id,
        String senderName,
        String senderEmail,
        String subject,
        String message,
        LocalDateTime createdAt,
        Boolean readStatus
) {
}

package com.nagesh.portfolio.dto;

/**
 * Data transfer object for roles, certifications, and achievements.
 */
public record ExperienceDto(
        Long id,
        String title,
        String organization,
        String period,
        String type,
        String description,
        Integer displayOrder
) {
}

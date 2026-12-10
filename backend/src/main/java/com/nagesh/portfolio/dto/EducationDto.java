package com.nagesh.portfolio.dto;

/**
 * Data transfer object for an education entry.
 */
public record EducationDto(
        Long id,
        String institution,
        String degree,
        String period,
        String location,
        String score,
        Integer displayOrder
) {
}

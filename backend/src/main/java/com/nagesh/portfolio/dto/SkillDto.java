package com.nagesh.portfolio.dto;

/**
 * Data transfer object for a technical skill item.
 */
public record SkillDto(
        Long id,
        String name,
        String category,
        Integer proficiency,
        Integer displayOrder
) {
}

package com.nagesh.portfolio.dto;

import java.util.List;

/**
 * Data transfer object representing a portfolio project.
 */
public record ProjectDto(
        Long id,
        String title,
        String summary,
        List<String> techStack,
        String category,
        String githubUrl,
        String liveUrl,
        String imageUrl,
        Boolean featured,
        Integer displayOrder
) {
}

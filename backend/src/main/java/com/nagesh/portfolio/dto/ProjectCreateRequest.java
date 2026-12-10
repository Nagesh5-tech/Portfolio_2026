package com.nagesh.portfolio.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request body for adding a new portfolio project.
 */
public record ProjectCreateRequest(
        @NotBlank(message = "Project title is required")
        @Size(max = 180, message = "Title must be at most 180 characters")
        String title,

        @NotBlank(message = "Project summary is required")
        String summary,

        @NotBlank(message = "Tech stack is required")
        @Size(max = 255, message = "Tech stack must be at most 255 characters")
        String techStack,

        @NotBlank(message = "Category is required")
        @Size(max = 40, message = "Category must be at most 40 characters")
        String category,

        String githubUrl,
        String liveUrl,
        String imageUrl,
        Boolean featured,
        Integer displayOrder
) {
}

package com.nagesh.portfolio.dto;

/**
 * Data transfer object for portfolio owner profile details.
 */
public record ProfileDto(
        Long id,
        String fullName,
        String headline,
        String subHeadline,
        String bio,
        String location,
        String email,
        String phone,
        String githubUrl,
        String linkedinUrl,
        String instagramUrl,
        String cvUrl,
        String avatarUrl
) {
}

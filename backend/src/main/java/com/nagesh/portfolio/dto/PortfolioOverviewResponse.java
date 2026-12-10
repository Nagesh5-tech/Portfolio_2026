package com.nagesh.portfolio.dto;

import java.util.List;

/**
 * Aggregated payload for the portfolio homepage.
 */
public record PortfolioOverviewResponse(
        ProfileDto profile,
        List<SkillDto> skills,
        List<EducationDto> education,
        List<ExperienceDto> experiences,
        List<ProjectDto> projects
) {
}

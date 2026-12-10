package com.nagesh.portfolio.service;

import com.nagesh.portfolio.dto.EducationDto;
import com.nagesh.portfolio.dto.ExperienceDto;
import com.nagesh.portfolio.dto.PortfolioOverviewResponse;
import com.nagesh.portfolio.dto.ProfileDto;
import com.nagesh.portfolio.dto.SkillDto;

import java.util.List;

/**
 * Business service for retrieving portfolio profile, skills, education, and experience.
 */
public interface PortfolioService {

    PortfolioOverviewResponse getPortfolioOverview();

    ProfileDto getProfile();

    List<SkillDto> getSkills(String category);

    List<EducationDto> getEducation();

    List<ExperienceDto> getExperiences(String type);
}

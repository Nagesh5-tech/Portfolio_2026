package com.nagesh.portfolio.service.impl;

import com.nagesh.portfolio.dto.EducationDto;
import com.nagesh.portfolio.dto.ExperienceDto;
import com.nagesh.portfolio.dto.PortfolioOverviewResponse;
import com.nagesh.portfolio.dto.ProfileDto;
import com.nagesh.portfolio.dto.ProjectDto;
import com.nagesh.portfolio.dto.SkillDto;
import com.nagesh.portfolio.entity.Education;
import com.nagesh.portfolio.entity.Experience;
import com.nagesh.portfolio.entity.Profile;
import com.nagesh.portfolio.entity.Skill;
import com.nagesh.portfolio.exception.ResourceNotFoundException;
import com.nagesh.portfolio.repository.EducationRepository;
import com.nagesh.portfolio.repository.ExperienceRepository;
import com.nagesh.portfolio.repository.ProfileRepository;
import com.nagesh.portfolio.repository.SkillRepository;
import com.nagesh.portfolio.service.PortfolioService;
import com.nagesh.portfolio.service.ProjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Default implementation of {@link PortfolioService}.
 */
@Service
@Transactional(readOnly = true)
public class PortfolioServiceImpl implements PortfolioService {

    private final ProfileRepository profileRepository;
    private final SkillRepository skillRepository;
    private final EducationRepository educationRepository;
    private final ExperienceRepository experienceRepository;
    private final ProjectService projectService;

    public PortfolioServiceImpl(ProfileRepository profileRepository,
                                SkillRepository skillRepository,
                                EducationRepository educationRepository,
                                ExperienceRepository experienceRepository,
                                ProjectService projectService) {
        this.profileRepository = profileRepository;
        this.skillRepository = skillRepository;
        this.educationRepository = educationRepository;
        this.experienceRepository = experienceRepository;
        this.projectService = projectService;
    }

    @Override
    public PortfolioOverviewResponse getPortfolioOverview() {
        ProfileDto profile = getProfile();
        List<SkillDto> skills = getSkills(null);
        List<EducationDto> education = getEducation();
        List<ExperienceDto> experiences = getExperiences(null);
        List<ProjectDto> projects = projectService.getProjects(null);
        return new PortfolioOverviewResponse(profile, skills, education, experiences, projects);
    }

    @Override
    public ProfileDto getProfile() {
        Profile profile = profileRepository.findAll().stream()
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Portfolio profile has not been configured."));
        return toProfileDto(profile);
    }

    @Override
    public List<SkillDto> getSkills(String category) {
        List<Skill> skills = (category == null || category.isBlank())
                ? skillRepository.findAllByOrderByDisplayOrderAsc()
                : skillRepository.findByCategoryIgnoreCaseOrderByDisplayOrderAsc(category.trim());
        return skills.stream().map(this::toSkillDto).toList();
    }

    @Override
    public List<EducationDto> getEducation() {
        return educationRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(this::toEducationDto)
                .toList();
    }

    @Override
    public List<ExperienceDto> getExperiences(String type) {
        List<Experience> experiences = (type == null || type.isBlank())
                ? experienceRepository.findAllByOrderByDisplayOrderAsc()
                : experienceRepository.findByTypeIgnoreCaseOrderByDisplayOrderAsc(type.trim());
        return experiences.stream().map(this::toExperienceDto).toList();
    }

    private ProfileDto toProfileDto(Profile p) {
        return new ProfileDto(
                p.getId(),
                p.getFullName(),
                p.getHeadline(),
                p.getSubHeadline(),
                p.getBio(),
                p.getLocation(),
                p.getEmail(),
                p.getPhone(),
                p.getGithubUrl(),
                p.getLinkedinUrl(),
                p.getInstagramUrl(),
                p.getCvUrl(),
                p.getAvatarUrl()
        );
    }

    private SkillDto toSkillDto(Skill s) {
        return new SkillDto(s.getId(), s.getName(), s.getCategory(), s.getProficiency(), s.getDisplayOrder());
    }

    private EducationDto toEducationDto(Education e) {
        return new EducationDto(e.getId(), e.getInstitution(), e.getDegree(), e.getPeriod(), e.getLocation(), e.getScore(), e.getDisplayOrder());
    }

    private ExperienceDto toExperienceDto(Experience e) {
        return new ExperienceDto(e.getId(), e.getTitle(), e.getOrganization(), e.getPeriod(), e.getType(), e.getDescription(), e.getDisplayOrder());
    }
}

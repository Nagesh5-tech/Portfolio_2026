package com.nagesh.portfolio.service.impl;

import com.nagesh.portfolio.dto.ProjectCreateRequest;
import com.nagesh.portfolio.dto.ProjectDto;
import com.nagesh.portfolio.entity.Project;
import com.nagesh.portfolio.exception.ResourceNotFoundException;
import com.nagesh.portfolio.repository.ProjectRepository;
import com.nagesh.portfolio.service.ProjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

/**
 * Default implementation of {@link ProjectService}.
 */
@Service
@Transactional(readOnly = true)
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public List<ProjectDto> getProjects(String category) {
        List<Project> projects = (category == null || category.isBlank() || "ALL".equalsIgnoreCase(category.trim()))
                ? projectRepository.findAllByOrderByDisplayOrderAsc()
                : projectRepository.findByCategoryIgnoreCaseOrderByDisplayOrderAsc(category.trim());
        return projects.stream().map(this::toProjectDto).toList();
    }

    @Override
    public ProjectDto getProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
        return toProjectDto(project);
    }

    @Override
    @Transactional
    public ProjectDto createProject(ProjectCreateRequest request) {
        Project project = new Project();
        project.setTitle(request.title().trim());
        project.setSummary(request.summary().trim());
        project.setTechStack(request.techStack().trim());
        project.setCategory(request.category().trim().toUpperCase());
        project.setGithubUrl(request.githubUrl());
        project.setLiveUrl(request.liveUrl());
        project.setImageUrl(request.imageUrl());
        project.setFeatured(request.featured() != null ? request.featured() : true);
        project.setDisplayOrder(request.displayOrder() != null ? request.displayOrder() : 99);
        Project saved = projectRepository.save(project);
        return toProjectDto(saved);
    }

    private ProjectDto toProjectDto(Project p) {
        List<String> stack = Arrays.stream(p.getTechStack().split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
        return new ProjectDto(
                p.getId(),
                p.getTitle(),
                p.getSummary(),
                stack,
                p.getCategory(),
                p.getGithubUrl(),
                p.getLiveUrl(),
                p.getImageUrl(),
                p.getFeatured(),
                p.getDisplayOrder()
        );
    }
}

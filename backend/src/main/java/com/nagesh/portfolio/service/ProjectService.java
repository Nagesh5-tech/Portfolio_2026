package com.nagesh.portfolio.service;

import com.nagesh.portfolio.dto.ProjectCreateRequest;
import com.nagesh.portfolio.dto.ProjectDto;

import java.util.List;

/**
 * Business service for portfolio projects.
 */
public interface ProjectService {

    List<ProjectDto> getProjects(String category);

    ProjectDto getProjectById(Long id);

    ProjectDto createProject(ProjectCreateRequest request);
}

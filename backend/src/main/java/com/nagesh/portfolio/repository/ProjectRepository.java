package com.nagesh.portfolio.repository;

import com.nagesh.portfolio.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repository for managing {@link Project} records in MySQL.
 */
public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findAllByOrderByDisplayOrderAsc();

    List<Project> findByCategoryIgnoreCaseOrderByDisplayOrderAsc(String category);
}

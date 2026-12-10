package com.nagesh.portfolio.repository;

import com.nagesh.portfolio.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repository for managing {@link Experience} records in MySQL.
 */
public interface ExperienceRepository extends JpaRepository<Experience, Long> {

    List<Experience> findAllByOrderByDisplayOrderAsc();

    List<Experience> findByTypeIgnoreCaseOrderByDisplayOrderAsc(String type);
}

package com.nagesh.portfolio.repository;

import com.nagesh.portfolio.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repository for managing {@link Skill} records in MySQL.
 */
public interface SkillRepository extends JpaRepository<Skill, Long> {

    List<Skill> findAllByOrderByDisplayOrderAsc();

    List<Skill> findByCategoryIgnoreCaseOrderByDisplayOrderAsc(String category);
}

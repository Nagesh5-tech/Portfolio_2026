package com.nagesh.portfolio.repository;

import com.nagesh.portfolio.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for managing {@link Profile} records in MySQL.
 */
public interface ProfileRepository extends JpaRepository<Profile, Long> {
}

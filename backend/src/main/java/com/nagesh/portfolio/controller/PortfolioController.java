package com.nagesh.portfolio.controller;

import com.nagesh.portfolio.dto.EducationDto;
import com.nagesh.portfolio.dto.ExperienceDto;
import com.nagesh.portfolio.dto.PortfolioOverviewResponse;
import com.nagesh.portfolio.dto.ProfileDto;
import com.nagesh.portfolio.dto.SkillDto;
import com.nagesh.portfolio.service.PortfolioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller exposing portfolio profile, skills, education, and experience endpoints.
 */
@RestController
@RequestMapping("/api")
public class PortfolioController {

    private final PortfolioService portfolioService;

    public PortfolioController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping("/portfolio")
    public ResponseEntity<PortfolioOverviewResponse> getPortfolioOverview() {
        return ResponseEntity.ok(portfolioService.getPortfolioOverview());
    }

    @GetMapping("/profile")
    public ResponseEntity<ProfileDto> getProfile() {
        return ResponseEntity.ok(portfolioService.getProfile());
    }

    @GetMapping("/skills")
    public ResponseEntity<List<SkillDto>> getSkills(@RequestParam(required = false) String category) {
        return ResponseEntity.ok(portfolioService.getSkills(category));
    }

    @GetMapping("/education")
    public ResponseEntity<List<EducationDto>> getEducation() {
        return ResponseEntity.ok(portfolioService.getEducation());
    }

    @GetMapping("/experience")
    public ResponseEntity<List<ExperienceDto>> getExperience(@RequestParam(required = false) String type) {
        return ResponseEntity.ok(portfolioService.getExperiences(type));
    }
}

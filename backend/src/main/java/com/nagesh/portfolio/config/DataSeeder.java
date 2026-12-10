package com.nagesh.portfolio.config;

import com.nagesh.portfolio.entity.Education;
import com.nagesh.portfolio.entity.Experience;
import com.nagesh.portfolio.entity.Profile;
import com.nagesh.portfolio.entity.Project;
import com.nagesh.portfolio.entity.Skill;
import com.nagesh.portfolio.repository.EducationRepository;
import com.nagesh.portfolio.repository.ExperienceRepository;
import com.nagesh.portfolio.repository.ProfileRepository;
import com.nagesh.portfolio.repository.ProjectRepository;
import com.nagesh.portfolio.repository.SkillRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Seeds CV-aligned portfolio records into MySQL on first startup and upgrades legacy seed rows if present.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final ProfileRepository profileRepository;
    private final SkillRepository skillRepository;
    private final EducationRepository educationRepository;
    private final ExperienceRepository experienceRepository;
    private final ProjectRepository projectRepository;

    public DataSeeder(ProfileRepository profileRepository,
                      SkillRepository skillRepository,
                      EducationRepository educationRepository,
                      ExperienceRepository experienceRepository,
                      ProjectRepository projectRepository) {
        this.profileRepository = profileRepository;
        this.skillRepository = skillRepository;
        this.educationRepository = educationRepository;
        this.experienceRepository = experienceRepository;
        this.projectRepository = projectRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        boolean hasLegacySeed = projectRepository.findAll().stream()
                .anyMatch(p -> p.getTitle() != null && p.getTitle().contains("Calorie Burn"));

        if (hasLegacySeed) {
            profileRepository.deleteAllInBatch();
            skillRepository.deleteAllInBatch();
            educationRepository.deleteAllInBatch();
            experienceRepository.deleteAllInBatch();
            projectRepository.deleteAllInBatch();
        }

        seedProfile();
        seedSkills();
        seedEducation();
        seedExperience();
        seedProjects();
    }

    private void seedProfile() {
        if (profileRepository.count() > 0) {
            profileRepository.findAll().stream()
                    .filter(p -> !"/images/background.png".equals(p.getAvatarUrl()))
                    .forEach(p -> {
                        p.setAvatarUrl("/images/background.png");
                        profileRepository.save(p);
                    });
            return;
        }
        Profile profile = new Profile();
        profile.setFullName("Hanumantharayappa Gari Nagesh");
        profile.setHeadline("Java Backend Developer");
        profile.setSubHeadline("Architecting modular RESTful APIs with Java, Spring Boot, Spring Security, Hibernate/JPA, and MySQL—with stateless JWT auth and payment gateway integrations.");
        profile.setBio("Motivated Java Backend Developer (2025 B.Tech CSE graduate) with hands-on experience in Java, Spring Boot, Spring Security, Hibernate/JPA, and MySQL. Skilled in architecting modular RESTful APIs, implementing stateless JWT authentication with role-based access control, and integrating third-party payment gateways to deliver scalable, production-ready web applications.");
        profile.setLocation("Nandyal, Andhra Pradesh, India");
        profile.setEmail("yajamanhanumantharayappa@gmail.com");
        profile.setPhone("+91 7032576931");
        profile.setGithubUrl("https://github.com/Nagesh5-tech");
        profile.setLinkedinUrl("https://www.linkedin.com/in/nagesh1357");
        profile.setInstagramUrl("https://www.instagram.com/nature_lover_nagesh/");
        profile.setCvUrl("/my-cv.pdf");
        profile.setAvatarUrl("/images/background.png");
        profileRepository.save(profile);
    }

    private void seedSkills() {
        if (skillRepository.count() > 0) {
            return;
        }
        skillRepository.saveAll(List.of(
                new Skill("Java", "LANGUAGES", 92, 1),
                new Skill("SQL", "LANGUAGES", 88, 2),
                new Skill("Spring Boot", "BACKEND", 90, 3),
                new Skill("Spring Security", "BACKEND", 86, 4),
                new Skill("Spring Data JPA", "BACKEND", 88, 5),
                new Skill("Hibernate ORM", "BACKEND", 88, 6),
                new Skill("JDBC & RESTful APIs", "BACKEND", 90, 7),
                new Skill("React.js", "FRONTEND", 82, 8),
                new Skill("Razorpay Payment Gateway", "FRONTEND", 85, 9),
                new Skill("CORS & HttpOnly Cookies", "FRONTEND", 85, 10),
                new Skill("JWT Authentication", "SECURITY", 88, 11),
                new Skill("Role-Based Access Control (RBAC)", "SECURITY", 86, 12),
                new Skill("BCrypt Password Hashing", "SECURITY", 88, 13),
                new Skill("MySQL", "DATABASES", 90, 14),
                new Skill("Oracle", "DATABASES", 78, 15),
                new Skill("IntelliJ IDEA & Eclipse", "TOOLS", 88, 16),
                new Skill("VS Code", "TOOLS", 86, 17),
                new Skill("Git & GitHub", "TOOLS", 88, 18),
                new Skill("Maven, Postman & Tomcat", "TOOLS", 86, 19),
                new Skill("Object-Oriented Programming (OOP)", "CONCEPTS", 92, 20),
                new Skill("MVC Architecture", "CONCEPTS", 90, 21),
                new Skill("Exception Handling & Multi-Threading", "CONCEPTS", 85, 22)
        ));
    }

    private void seedEducation() {
        if (educationRepository.count() > 0) {
            return;
        }
        educationRepository.saveAll(List.of(
                new Education(
                        "Rajeev Gandhi Memorial College of Engineering and Technology",
                        "Bachelor of Technology in Computer Science and Engineering",
                        "2020 - 2025",
                        "Nandyal, Andhra Pradesh",
                        "CGPA: 7.0 / 10.0",
                        1
                ),
                new Education(
                        "Government Junior College",
                        "Senior Secondary / Intermediate",
                        "2018 - 2020",
                        "Madakasira, Andhra Pradesh",
                        "Percentage: 87.0%",
                        2
                ),
                new Education(
                        "Zilla Parishad High School",
                        "Secondary School Certificate",
                        "2016 - 2018",
                        "Morubagal, Andhra Pradesh",
                        "Percentage: 85.0%",
                        3
                )
        ));
    }

    private void seedExperience() {
        if (experienceRepository.count() > 0) {
            return;
        }
        experienceRepository.saveAll(List.of(
                new Experience(
                        "Java Full Stack Developer",
                        "AWS EduSkills",
                        "Certification",
                        "CERTIFICATION",
                        "Issued in collaboration with AWS EduSkills, covering end-to-end Java full-stack web application development.",
                        1
                ),
                new Experience(
                        "Soft Skills Certification",
                        "NPTEL",
                        "Certification",
                        "CERTIFICATION",
                        "Issued in collaboration with NPTEL, focusing on professional communication and teamwork.",
                        2
                )
        ));
    }

    private void seedProjects() {
        String ecommerceRepo = "https://github.com/Nagesh5-tech/E-Commerce-Project-2026";
        String emsRepo = "https://github.com/Nagesh5-tech/employeeapi";

        if (projectRepository.count() > 0) {
            List<Project> existing = projectRepository.findAll();
            boolean updated = false;
            for (Project project : existing) {
                if ("E-Commerce Platform".equals(project.getTitle())
                        && "https://github.com/Nagesh5-tech".equals(project.getLiveUrl())) {
                    project.setGithubUrl(ecommerceRepo);
                    project.setLiveUrl(ecommerceRepo);
                    updated = true;
                } else if ("Employee Management System".equals(project.getTitle())
                        && "https://github.com/Nagesh5-tech".equals(project.getLiveUrl())) {
                    project.setGithubUrl(emsRepo);
                    project.setLiveUrl(emsRepo);
                    updated = true;
                }
            }
            if (updated) {
                projectRepository.saveAll(existing);
            }
            return;
        }

        projectRepository.saveAll(List.of(
                new Project(
                        "E-Commerce Platform",
                        "Architected a modular e-commerce backend organized into six independent services (Authentication, User Management, Product Catalog, Cart, Order, Payment) with stateless JWT via HttpOnly cookies, Admin/Customer RBAC, BCrypt hashing, normalized MySQL JPA schema, Razorpay checkout integration, and a React.js frontend.",
                        "Java, Spring Boot, Spring Security, Spring Data JPA, JWT, MySQL, React.js, Razorpay",
                        "FULLSTACK",
                        ecommerceRepo,
                        ecommerceRepo,
                        "/images/ecommerce-preview.svg",
                        true,
                        1
                ),
                new Project(
                        "Employee Management System",
                        "Built a modular console-based CRUD application in Java using Hibernate ORM and MySQL for persistent employee record management. Modeled domain entities with Hibernate annotations and Java wrapper classes, managed explicit transaction boundaries via Hibernate Session API and native JDBC, and enforced deterministic connection closure.",
                        "Java, Hibernate ORM, MySQL, JDBC, OOP",
                        "BACKEND",
                        emsRepo,
                        emsRepo,
                        "/images/ems-preview.svg",
                        true,
                        2
                )
        ));
    }
}

package com.nagesh.portfolio;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PortfolioIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnSeededPortfolioOverview() throws Exception {
        mockMvc.perform(get("/api/portfolio"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.profile.fullName", is("Hanumantharayappa Gari Nagesh")))
                .andExpect(jsonPath("$.profile.headline", is("Java Backend Developer")))
                .andExpect(jsonPath("$.profile.githubUrl", is("https://github.com/Nagesh5-tech")))
                .andExpect(jsonPath("$.profile.linkedinUrl", is("https://www.linkedin.com/in/nagesh1357")))
                .andExpect(jsonPath("$.skills", hasSize(greaterThanOrEqualTo(15))))
                .andExpect(jsonPath("$.education", hasSize(3)))
                .andExpect(jsonPath("$.projects", hasSize(2)))
                .andExpect(jsonPath("$.projects[0].liveUrl", is("https://github.com/Nagesh5-tech/E-Commerce-Project-2026")))
                .andExpect(jsonPath("$.projects[1].liveUrl", is("https://github.com/Nagesh5-tech/employeeapi")));
    }

    @Test
    void shouldFilterProjectsByCategory() throws Exception {
        mockMvc.perform(get("/api/projects").param("category", "BACKEND"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].title", is("Employee Management System")));
    }

    @Test
    void shouldReturn404ForMissingProject() throws Exception {
        mockMvc.perform(get("/api/projects/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)));
    }

    @Test
    void shouldPersistValidContactMessageAndRejectInvalid() throws Exception {
        String validPayload = """
                {
                  "senderName": "Recruiter",
                  "senderEmail": "recruiter@example.com",
                  "subject": "Java Backend Developer Role",
                  "message": "Hi Nagesh, we liked your Spring Boot and Hibernate projects!"
                }
                """;

        mockMvc.perform(post("/api/contact")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validPayload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.senderName", is("Recruiter")))
                .andExpect(jsonPath("$.readStatus", is(false)));

        String invalidPayload = """
                {
                  "senderName": "",
                  "senderEmail": "not-an-email",
                  "message": "short"
                }
                """;

        mockMvc.perform(post("/api/contact")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidPayload))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.senderName").exists())
                .andExpect(jsonPath("$.fieldErrors.senderEmail").exists())
                .andExpect(jsonPath("$.fieldErrors.message").exists());
    }
}

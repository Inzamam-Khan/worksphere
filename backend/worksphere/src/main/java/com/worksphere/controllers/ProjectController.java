package com.worksphere.controllers;

import com.worksphere.dto.ApiResponse;
import com.worksphere.dto.CreateProjectRequest;
import com.worksphere.dto.ProjectResponse;
import com.worksphere.services.ProjectService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProjectResponse>> createProject(@Valid @RequestBody CreateProjectRequest request
    ) {

        ProjectResponse project = projectService.createProject(request);

        ApiResponse<ProjectResponse> response = new ApiResponse<>(
                true,
                "Project created successfully",
                project
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProjectResponse>> getProjectById(
            @PathVariable Long id
    ) {

        ProjectResponse project= projectService.getProjectById(id);

        ApiResponse<ProjectResponse> response
                = new ApiResponse<>(
                        true,
                        "Project retrieved successfully",
                        project
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProjectResponse>>> getAllProjects() {

        List<ProjectResponse> projects
                = projectService.getAllProjects();

        ApiResponse<List<ProjectResponse>> response
                = new ApiResponse<>(
                        true,
                        "Projects retrieved successfully",
                        projects
                );

        return ResponseEntity.ok(response);
    }
}

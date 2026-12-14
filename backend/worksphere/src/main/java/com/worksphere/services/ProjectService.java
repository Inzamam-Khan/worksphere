package com.worksphere.services;

import com.worksphere.dto.CreateProjectRequest;
import com.worksphere.dto.ProjectResponse;

import java.util.List;

public interface ProjectService {

    ProjectResponse createProject(CreateProjectRequest request);

    ProjectResponse getProjectById(Long id);

    List<ProjectResponse> getAllProjects();
}
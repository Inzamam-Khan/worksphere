package com.worksphere.services.impl;

import com.worksphere.dto.CreateProjectRequest;
import com.worksphere.dto.ProjectResponse;
import com.worksphere.exception.ResourceNotFoundException;
import com.worksphere.repository.ProjectRepository;
import com.worksphere.services.ProjectService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override public ProjectResponse createProject(CreateProjectRequest request) {

        ProjectResponse project = new ProjectResponse(
                null,
                request.getName(),
                request.getDescription()
        );

        return projectRepository.save(project);
    }

    @Override public ProjectResponse getProjectById(Long id) {

        return projectRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException( "Project not found with id: " + id));
    }

    @Override
    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll();
    }
}

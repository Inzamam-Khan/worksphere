package com.worksphere.repository;

import com.worksphere.dto.ProjectResponse;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ProjectRepository {

    private final Map<Long, ProjectResponse> projects = new HashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(0);

    public ProjectResponse save(ProjectResponse project) {
        Long id = idGenerator.incrementAndGet();
        ProjectResponse savedProject = new ProjectResponse(
                id,
                project.getName(),
                project.getDescription()
        );

        projects.put(id, savedProject);

        return savedProject;
    }

    public Optional<ProjectResponse> findById(Long id) {
        return Optional.ofNullable(projects.get(id));
    }

    public List<ProjectResponse> findAll() {
        return new ArrayList<>(projects.values());
    }
}

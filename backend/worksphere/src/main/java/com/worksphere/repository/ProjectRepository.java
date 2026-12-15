package com.worksphere.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.worksphere.entity.Project;


public interface ProjectRepository extends JpaRepository<Project, Long> {}

    // private final Map<Long, ProjectResponse> projects = new HashMap<>();

    // private final AtomicLong idGenerator = new AtomicLong(0);

    // public ProjectResponse save(ProjectResponse project) {
    //     Long id = idGenerator.incrementAndGet();
    //     ProjectResponse savedProject = new ProjectResponse(
    //             id,
    //             project.getName(),
    //             project.getDescription()
    //     );

    //     projects.put(id, savedProject);

    //     return savedProject;
    // }

    // public Optional<ProjectResponse> findById(Long id) {
    //     return Optional.ofNullable(projects.get(id));
    // }

    // public List<ProjectResponse> findAll() {
    //     return new ArrayList<>(projects.values());
    // }
// }

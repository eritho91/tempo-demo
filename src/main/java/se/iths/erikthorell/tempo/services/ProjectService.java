package se.iths.erikthorell.tempo.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import se.iths.erikthorell.tempo.entities.Project;
import se.iths.erikthorell.tempo.repositories.ProjectRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public Project createProject(String name, String description) {
        Project project = new Project();
        project.setName(name);
        project.setDescription(description);

        return projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }
}
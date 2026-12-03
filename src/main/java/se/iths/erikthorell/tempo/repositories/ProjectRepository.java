package se.iths.erikthorell.tempo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.erikthorell.tempo.entities.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}

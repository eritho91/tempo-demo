package se.iths.erikthorell.tempo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.erikthorell.tempo.entities.TimeEntry;

import java.util.Optional;

public interface TimeEntryRepository extends JpaRepository<TimeEntry, Long> {
    Optional<TimeEntry> findFirstByEndTimeIsNullOrderByStartTimeDesc();
}
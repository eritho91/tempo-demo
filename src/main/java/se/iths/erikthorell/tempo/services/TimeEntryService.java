package se.iths.erikthorell.tempo.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import se.iths.erikthorell.tempo.entities.Project;
import se.iths.erikthorell.tempo.entities.TimeEntry;
import se.iths.erikthorell.tempo.repositories.TimeEntryRepository;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TimeEntryService {

    private final TimeEntryRepository timeEntryRepository;

    public TimeEntry startTimer(Project project) {

        if (getActiveTimeEntry().isPresent()) {
            throw new IllegalStateException("A timer is already running");
        }

        TimeEntry timeEntry = new TimeEntry();
        timeEntry.setProject(project);
        timeEntry.setStartTime(LocalDateTime.now());

        return timeEntryRepository.save(timeEntry);
    }

    public TimeEntry stopTimer(TimeEntry timeEntry) {
        timeEntry.setEndTime(LocalDateTime.now());

        return timeEntryRepository.save(timeEntry);
    }

    public List<TimeEntry> getAllTimeEntries() {
        return timeEntryRepository.findAll();
    }

    //Registrera arbetstid utan timer
    public TimeEntry createTimeEntry(
            Project project,
            LocalDateTime startTime,
            LocalDateTime endTime) {

        if (project == null || startTime == null || endTime == null) {
            throw new IllegalArgumentException("All fields are required");
        }

        //Sluttiden kan inte infalla före eller samtidigt som starttiden
        if (!endTime.isAfter(startTime)) {
            throw new IllegalArgumentException("Invalid time interval");
        }

        TimeEntry timeEntry = new TimeEntry();
        timeEntry.setProject(project);
        timeEntry.setStartTime(startTime);
        timeEntry.setEndTime(endTime);

        return timeEntryRepository.save(timeEntry);
    }

    public Map<Long, Long> getTotalSecondsByProject() {
        Map<Long, Long> totals = new HashMap<>();

        for (TimeEntry entry : timeEntryRepository.findAll()) {
            if (entry.getEndTime() != null) {
                long seconds = Duration.between(
                        entry.getStartTime(),
                        entry.getEndTime()
                ).toSeconds();

                totals.merge(entry.getProject().getId(), seconds, Long::sum);
            }
        }

        return totals;
    }

    public Optional<TimeEntry> getActiveTimeEntry() {
        return timeEntryRepository
                .findFirstByEndTimeIsNullOrderByStartTimeDesc();
    }
}
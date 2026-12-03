package se.iths.erikthorell.tempo.views;

import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.shared.Registration;
import se.iths.erikthorell.tempo.entities.Project;
import se.iths.erikthorell.tempo.entities.TimeEntry;
import se.iths.erikthorell.tempo.services.ProjectService;
import se.iths.erikthorell.tempo.services.TimeEntryService;

import java.time.Duration;
import java.time.LocalDateTime;

@Route(value = "timer", layout = MainLayout.class)
public class TimeEntryView extends VerticalLayout {

    private TimeEntry activeTimeEntry;
    private final H2 timer = new H2("00:00:00");
    private Registration pollRegistration;

    public TimeEntryView(ProjectService projectService,
                         TimeEntryService timeEntryService) {

        H1 heading = new H1("Time tracking");

        ComboBox<Project> projects = new ComboBox<>("Project");
        projects.setItems(projectService.getAllProjects());
        projects.setItemLabelGenerator(Project::getName);

        Button startButton = new Button("Start");
        Button stopButton = new Button("Stop");

        stopButton.setEnabled(false);

        // Återställer pågående timer
        timeEntryService.getActiveTimeEntry().ifPresent(entry -> {
            activeTimeEntry = entry;

            projects.setValue(entry.getProject());
            projects.setEnabled(false);

            startButton.setEnabled(false);
            stopButton.setEnabled(true);

            updateTimer();
        });

        startButton.addClickListener(event -> {
            if (projects.getValue() == null) {
                Notification.show("Select a project");
                return;
            }

            activeTimeEntry = timeEntryService.startTimer(projects.getValue());

            projects.setEnabled(false);
            startButton.setEnabled(false);
            stopButton.setEnabled(true);

            updateTimer();
        });

        stopButton.addClickListener(event -> {
            timeEntryService.stopTimer(activeTimeEntry);

            activeTimeEntry = null;

            projects.setEnabled(true);
            startButton.setEnabled(true);
            stopButton.setEnabled(false);

            timer.setText("00:00:00");
        });

        add(heading, projects, timer, startButton, stopButton);
    }

    @Override
    protected void onAttach(AttachEvent event) {
        event.getUI().setPollInterval(1000);

        pollRegistration = event.getUI()
                .addPollListener(pollEvent -> updateTimer());
    }

    @Override
    protected void onDetach(DetachEvent event) {
        pollRegistration.remove();
        event.getUI().setPollInterval(-1);
    }

    private void updateTimer() {
        if (activeTimeEntry == null) {
            return;
        }

        long seconds = Duration.between(
                activeTimeEntry.getStartTime(),
                LocalDateTime.now()
        ).toSeconds();

        timer.setText(String.format(
                "%02d:%02d:%02d",
                seconds / 3600,
                (seconds % 3600) / 60,
                seconds % 60
        ));
    }
}
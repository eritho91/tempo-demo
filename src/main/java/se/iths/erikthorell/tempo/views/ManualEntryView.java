package se.iths.erikthorell.tempo.views;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import se.iths.erikthorell.tempo.entities.Project;
import se.iths.erikthorell.tempo.services.ProjectService;
import se.iths.erikthorell.tempo.services.TimeEntryService;

@Route(value = "manual", layout = MainLayout.class)
public class ManualEntryView extends VerticalLayout {

    public ManualEntryView(ProjectService projectService,
                           TimeEntryService timeEntryService) {

        H1 heading = new H1("Manual time entry");

        ComboBox<Project> projects = new ComboBox<>("Project");
        projects.setItems(projectService.getAllProjects());
        projects.setItemLabelGenerator(Project::getName);

        DateTimePicker startTime = new DateTimePicker("Start time");
        DateTimePicker endTime = new DateTimePicker("End time");

        Button saveButton = new Button("Save");

        saveButton.addClickListener(event -> {
            try {
                timeEntryService.createTimeEntry(
                        projects.getValue(),
                        startTime.getValue(),
                        endTime.getValue()
                );

                Notification.show("Time entry saved");

                projects.clear();
                startTime.clear();
                endTime.clear();

            } catch (IllegalArgumentException e) {
                Notification.show(e.getMessage());
            }
        });

        add(heading, projects, startTime, endTime, saveButton);
    }
}
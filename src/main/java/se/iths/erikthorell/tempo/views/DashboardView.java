package se.iths.erikthorell.tempo.views;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.router.Route;
import se.iths.erikthorell.tempo.entities.Project;
import se.iths.erikthorell.tempo.services.ProjectService;
import se.iths.erikthorell.tempo.services.TimeEntryService;

import java.util.Map;

@Route(value = "dashboard", layout = MainLayout.class)
public class DashboardView extends VerticalLayout {

    public DashboardView(ProjectService projectService,
                         TimeEntryService timeEntryService) {

        H1 heading = new H1("Dashboard");

        Map<Long, Long> totals =
                timeEntryService.getTotalSecondsByProject();

        long totalSeconds = totals.values()
                .stream()
                .mapToLong(Long::longValue)
                .sum();

        add(heading);
        add(new H3("Total working time: " + formatTime(totalSeconds)));

        for (Project project : projectService.getAllProjects()) {

            long seconds = totals.getOrDefault(project.getId(), 0L);

            Span label = new Span(
                    project.getName() + " - " + formatTime(seconds)
            );

            ProgressBar progressBar = new ProgressBar();

            progressBar.setValue(totalSeconds == 0
                    ? 0
                    : (double) seconds / totalSeconds);

            add(label, progressBar);
        }
    }

    private String formatTime(long seconds) {
        return seconds / 3600 + " h "
                + (seconds % 3600) / 60 + " min";
    }
}
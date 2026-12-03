package se.iths.erikthorell.tempo.views;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import se.iths.erikthorell.tempo.entities.TimeEntry;
import se.iths.erikthorell.tempo.services.TimeEntryService;

import java.time.Duration;

@Route(value = "history", layout = MainLayout.class)
public class HistoryView extends VerticalLayout {

    public HistoryView(TimeEntryService timeEntryService) {

        H1 heading = new H1("Time history");

        Grid<TimeEntry> grid = new Grid<>(TimeEntry.class, false);

        grid.addColumn(entry -> entry.getProject().getName())
                .setHeader("Project");

        grid.addColumn(TimeEntry::getStartTime)
                .setHeader("Start time");

        grid.addColumn(TimeEntry::getEndTime)
                .setHeader("End time");

        grid.addColumn(entry -> {
            if (entry.getEndTime() == null) {
                return "Running";
            }

            return Duration.between(
                    entry.getStartTime(),
                    entry.getEndTime()
            ).toMinutes() + " min";

        }).setHeader("Duration");

        grid.setItems(timeEntryService.getAllTimeEntries());

        add(heading, grid);
    }
}
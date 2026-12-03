package se.iths.erikthorell.tempo.views;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;
import se.iths.erikthorell.tempo.entities.Project;
import se.iths.erikthorell.tempo.services.ProjectService;
import com.vaadin.flow.component.button.Button;

//Vaadin-annotation som kopplar klassen till en URL
//Tom sträng = Vyn visas på applikationens startsida
@Route(value = "", layout = MainLayout.class)
//Klassen ärver från en vertikal komponentbehållare
public class ProjectView extends VerticalLayout {

    //Skapar visuella komponenter
    public ProjectView(ProjectService projectService){
        H1 heading = new H1("Tempo");
        TextField name = new TextField("Project name");
        TextField description = new TextField("Description");

        //Skapar tabell som visar projekten från databasen via service
        Grid<Project> grid = new Grid<>(Project.class, false);
        grid.addColumn(Project::getName).setHeader("Name");
        grid.addColumn(Project::getDescription).setHeader("Description");
        grid.setItems(projectService.getAllProjects());


        Button saveButton = new Button("Save project");
        saveButton.addClickListener(event -> {
            projectService.createProject(
                    name.getValue(),
                    description.getValue()
            );
            //Uppdaterar tabellen
            grid.setItems(projectService.getAllProjects());
            //Tömmer textfälten
            name.clear();
            description.clear();
        });

        //Lägger till komponenterna i behållaren
        add(heading, name, description, saveButton, grid);
    }
}

package se.iths.erikthorell.tempo.views;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;

//Ärver AppLayout som är en gemensam grundlayout
public class MainLayout extends AppLayout {

    public MainLayout() {

        H2 title = new H2("Tempo");

        //Navigationsmenyn
        SideNav navigation = new SideNav();

        navigation.addItem(
                new SideNavItem("Dashboard", DashboardView.class),
                new SideNavItem("Projects", ProjectView.class),
                new SideNavItem("Timer", TimeEntryView.class),
                new SideNavItem("History", HistoryView.class),
                new SideNavItem("Manual Entry", ManualEntryView.class)
        );

        //Knapp som öppnar och stänger sidomenyn
        addToNavbar(new DrawerToggle(), title);
        addToDrawer(navigation);
    }
}
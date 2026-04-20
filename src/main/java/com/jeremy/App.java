package com.jeremy;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {

        TabPane tabPane = new TabPane();

        
        Tab genresTab = new Tab("Genres", new Genres().getView());
        Tab moviesTab = new Tab("Movies", new Movies().getView());
        Tab customersTab = new Tab("Customers", new Customers().getView());
        Tab rentalsTab = new Tab("Rentals", new Rentals().getView());

        
        genresTab.setClosable(false);
        moviesTab.setClosable(false);
        customersTab.setClosable(false);
        rentalsTab.setClosable(false);

        
        tabPane.getTabs().addAll(genresTab, moviesTab, customersTab, rentalsTab);

        Scene scene = new Scene(tabPane, 650, 500);
        stage.setTitle("Movie Library System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
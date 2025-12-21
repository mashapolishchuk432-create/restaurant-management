package ua.project.restaurant;

import javafx.application.Application;
import javafx.stage.Stage;
import ua.project.restaurant.model.Restaurant;
import ua.project.restaurant.ui.MainWindow;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        Restaurant restaurant = new Restaurant();
        new MainWindow(stage, restaurant);
    }

    public static void main(String[] args) {
        launch(args);
    }
}

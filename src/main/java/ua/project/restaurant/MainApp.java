package ua.project.restaurant;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ua.project.restaurant.ui.MainWindow;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        MainWindow window = new MainWindow();
        Scene scene = new Scene(window.getRoot(), 700, 500);

        stage.setTitle("Restaurant Manager");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

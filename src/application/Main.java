package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        FormUI formUI = new FormUI();

        Scene scene = new Scene(formUI.createContent(), 900, 700);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Employment Application Form");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

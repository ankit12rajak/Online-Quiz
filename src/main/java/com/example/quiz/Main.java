package com.example.quiz;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class Main extends Application {
    private static final String CSS_PATH = "/css/style.css";

    @Override
    public void start(Stage stage) throws Exception {
        // Load Login FXML
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/login.fxml"));
        Scene scene = new Scene(root, 600, 520);

        // Apply CSS
        applyCss(scene);

        stage.setTitle("QuizMaster");
        stage.setScene(scene);
        stage.show();
    }

    /** Utility method: apply style.css to any Scene */
    public static void applyCss(Scene scene) {
        URL cssUrl = Main.class.getResource(CSS_PATH);
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        } else {
            System.err.println("❌ style.css not found! Put it in src/main/resources/css/");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

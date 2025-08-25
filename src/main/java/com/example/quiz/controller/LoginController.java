package com.example.quiz.controller;

import com.example.quiz.Main;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class LoginController {
    public void goToSignup(ActionEvent event) throws Exception {
        // Load signup.fxml
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/signup.fxml"));
        Scene scene = new Scene(root, 600, 520);

        // ✅ Apply CSS
        Main.applyCss(scene);

        // Get current stage and switch
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;

    @FXML
    private void handleLogin() {
        String email = emailField.getText();
        String password = passwordField.getText();

        if (email.equals("admin") && password.equals("admin")) {
            System.out.println("Login success!");
            // TODO: redirect to dashboard
        } else {
            System.out.println("Invalid credentials");
        }
    }

    @FXML
    private void goToSignup() throws Exception {
        Stage stage = (Stage) emailField.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/signup.fxml"));
        stage.setScene(new Scene(loader.load(), 500, 450));
    }
}

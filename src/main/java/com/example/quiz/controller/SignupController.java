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

public class SignupController {

     public void goToLogin(ActionEvent event) throws Exception {
        // Load login.fxml
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/login.fxml"));
        Scene scene = new Scene(root, 600, 520);

        // ✅ Apply CSS
        Main.applyCss(scene);

        // Get current stage and switch
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;

    @FXML
    private void handleSignup() {
        String name = nameField.getText();
        String email = emailField.getText();
        String pass = passwordField.getText();
        String confirm = confirmPasswordField.getText();

        if (!pass.equals(confirm)) {
            System.out.println("Passwords do not match!");
            return;
        }
        System.out.println("User registered: " + name + " / " + email);
        // TODO: Save user via DAO
    }

    @FXML
    private void goToLogin() throws Exception {
        Stage stage = (Stage) emailField.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
        stage.setScene(new Scene(loader.load(), 500, 400));
    }
}

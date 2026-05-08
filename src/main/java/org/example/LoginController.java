
package org.example.lab12;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.User;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class LoginController {
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    private ArrayList<User> users = new ArrayList<>();

    public LoginController() {
        try {
            File readFile = new File("Users.txt");
            Scanner reader = new Scanner(readFile);

            while (reader.hasNextLine()) {
                String line = reader.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.trim().split("\\s+");

                if (parts.length != 2) {
                    continue;
                }

                String username = parts[0];
                String password = parts[1];

                try {
                    User user = new User(username, password);
                    users.add(user);
                } catch (IllegalArgumentException e) {
                    System.out.println(line + " -> " + e.getMessage());
                }
            }

            reader.close();

            Collections.sort(users, (u1, u2) -> u1.getName().compareTo(u2.getName()));

        } catch (Exception e) {
            System.out.println("File not found.");
        }
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        for (User user : users) {
            if (user.getName().equals(username) &&
                    user.getPassword().equals(password)) {

                openWelcomeScreen();
                return;
            }
        }

        messageLabel.setText("user or password do not match");
    }

    private void openWelcomeScreen() {
        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource("/org/example/lab12/welcome.fxml")
            );

            Stage stage = (Stage) usernameField.getScene().getWindow();
            Scene scene = new Scene(root, 600, 400);

            stage.setScene(scene);
            stage.setTitle("Welcome");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
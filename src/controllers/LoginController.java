package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import dao.UserDAO;
import models.User;


public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    public void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        User user = UserDAO.authenticate(username, password);

        try {
    FXMLLoader loader;

    if (user.getRole().equals("ADMIN")) {
        loader = new FXMLLoader(getClass().getResource("/views/admin_dashboard.fxml"));
    } else if (user.getRole().equals("LIBRARIAN")) {
        loader = new FXMLLoader(getClass().getResource("/views/librarian_dashboard.fxml"));
    } else {
        loader = new FXMLLoader(getClass().getResource("/views/member_dashboard.fxml"));
    }

    Scene scene = new Scene(loader.load());
    Stage stage = (Stage) usernameField.getScene().getWindow();
    stage.setScene(scene);
    stage.show();

} catch (Exception e) {
    e.printStackTrace();
}

    }
}


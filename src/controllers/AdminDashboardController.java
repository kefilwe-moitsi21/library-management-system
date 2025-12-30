package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import models.User;
import javafx.scene.control.Button;
import javafx.scene.Node;



public class AdminDashboardController {

    private User loggedInUser;

    // call this to pass user data
    public void setUser(User user) {
        this.loggedInUser = user;
    }

    @FXML
    private Button logoutButton;


   @FXML
    public void logout() {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/login.fxml"));
        Scene scene = new Scene(loader.load());
        
        // Get window from the logout button
        Stage stage = (Stage) logoutButton.getScene().getWindow();
        
        stage.setScene(scene);
        stage.show();
    } catch (Exception e) {
        e.printStackTrace();
    }
}


   @FXML
public void openManageUsers() {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/manage_users.fxml"));
        Scene scene = new Scene(loader.load());
        Stage stage = (Stage) logoutButton.getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    } catch (Exception e) {
        e.printStackTrace();
    }
}


    @FXML
    public void openManageBooks() {
        System.out.println("Opening Manage Books...");
    }

    @FXML
    public void openReports(ActionEvent event) {
    loadScene(event, "/views/report.fxml");
}
private void loadScene(ActionEvent event, String fxmlPath) {
    try {
        Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

}


package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import dao.UserDAO;
import models.User;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.Node;



public class ManageUsersController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField nameField;
    @FXML private ComboBox<String> roleCombo;

    @FXML private TableView<User> usersTable;
    @FXML private TableColumn<User, Integer> colId;
    @FXML private TableColumn<User, String> colUsername;
    @FXML private TableColumn<User, String> colRole;
    @FXML private TableColumn<User, String> colName;

    private ObservableList<User> userList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        roleCombo.getItems().addAll("ADMIN", "LIBRARIAN", "MEMBER");

        colId.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());
        colUsername.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getUsername()));
        colRole.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getRole()));
        colName.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

        loadUsers();
    }

    private void loadUsers() {
        userList = FXCollections.observableArrayList(UserDAO.getAllUsers());
        usersTable.setItems(userList);
    }

    @FXML
    public void addUser() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String name = nameField.getText();
        String role = roleCombo.getValue();

        if (username.isEmpty() || password.isEmpty() || name.isEmpty() || role == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Please fill all fields!");
            alert.show();
            return;
        }

        UserDAO.addUser(username, password, role, name);
        loadUsers();

        usernameField.clear();
        passwordField.clear();
        nameField.clear();
        roleCombo.setValue(null);
    }
    
    private void loadScene(String fxml, ActionEvent event) {
    try {
        Parent root = FXMLLoader.load(getClass().getResource(fxml));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    } catch (Exception e) {
        e.printStackTrace();
    }
}


    @FXML
    public void goBack(ActionEvent event) {
    loadScene("/views/admin_dashboard.fxml", event);
}

}


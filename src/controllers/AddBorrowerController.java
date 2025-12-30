package controllers;

import dao.BorrowerDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class AddBorrowerController {

    @FXML private TextField txtName;
    @FXML private TextField txtPhone;
    @FXML private TextField txtEmail;

    @FXML
    public void saveBorrower(ActionEvent event) {

        String name = txtName.getText();
        String phone = txtPhone.getText();
        String email = txtEmail.getText();

        if (name.isEmpty() || phone.isEmpty()) {
            showAlert("Error", "Name and Phone number are required.");
            return;
        }

        // VALIDATE PHONE NUMBER
        if (!phone.matches("\\d{10}")) {
            showAlert("Invalid Phone", "Phone must be 10 digits.");
            return;
        }

        boolean success = BorrowerDAO.addBorrower(name, phone, email);

        if (success) {
            showAlert("Success", "Borrower added!");
            txtName.clear();
            txtPhone.clear();
            txtEmail.clear();
        } else {
            showAlert("Error", "Could not save borrower.");
        }
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.show();
    }

    @FXML
    public void goBack(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/librarian_dashboard.fxml"));
            Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

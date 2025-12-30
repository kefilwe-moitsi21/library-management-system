package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class LibrarianDashboardController {

    // OPEN MANAGE BOOKS
    public void openManageBooks(ActionEvent event) {
        loadScene("/views/manage_books.fxml", event);
    }

    // OPEN BORROW PAGE
    public void openBorrowBook(ActionEvent event) {
        loadScene("/views/borrow_book.fxml", event);
    }

    // OPEN RETURN PAGE
    public void openReturnBook(ActionEvent event) {
        loadScene("/views/return_book.fxml", event);
    }

    @FXML
public void openAddBorrower(ActionEvent event) {
    loadScene("/views/add_borrower.fxml", event);
}


    // LOGOUT
    public void logout(ActionEvent event) {
        loadScene("/views/login.fxml", event);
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


}


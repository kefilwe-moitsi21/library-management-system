package controllers;

import dao.BorrowerDAO;
import dao.ReturnDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import models.Book;
import models.Borrower;

public class ReturnBookController {

    @FXML private ComboBox<Borrower> comboUsers;          // NOW Borrowers
    @FXML private ComboBox<Book> comboBorrowedBooks;     // Books borrowed by borrower

    @FXML
    public void initialize() {
        // Load real borrowers (NOT admin users)
        comboUsers.setItems(FXCollections.observableArrayList(
                BorrowerDAO.getAllBorrowers()
        ));

        comboUsers.setOnAction(event -> loadBorrowedBooks());
    }

    private void loadBorrowedBooks() {
        Borrower borrower = comboUsers.getValue();
        if (borrower == null) return;

        comboBorrowedBooks.setItems(
                FXCollections.observableArrayList(
                        ReturnDAO.getBorrowedBooksByBorrower(borrower.getId())
                )
        );
    }

    @FXML
    public void returnBook(ActionEvent event) {
        Borrower borrower = comboUsers.getValue();
        Book book = comboBorrowedBooks.getValue();

        if (borrower == null || book == null) {
            showAlert("Error", "Please select a borrower AND a borrowed book.");
            return;
        }

        boolean success = ReturnDAO.returnBook(borrower.getId(), book.getId());

        if (success) {
            showAlert("Success", "Book returned successfully!");
            loadBorrowedBooks();
        } else {
            showAlert("Error", "Failed to return book.");
        }
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.show();
    }

    @FXML
    public void goBack(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/librarian_dashboard.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

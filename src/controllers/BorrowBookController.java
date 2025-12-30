package controllers;

import dao.BookDAO;
import dao.BorrowDAO;
import dao.BorrowerDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import models.Book;
import models.Borrower;

public class BorrowBookController {

    @FXML private ComboBox<Book> comboBooks;
    @FXML private ComboBox<Borrower> comboBorrowers;
    @FXML private TextField txtSearchBorrower;
    @FXML private Button btnBorrow;

    // INITIALIZE PAGE
    @FXML
    public void initialize() {
        // Load books
        comboBooks.setItems(FXCollections.observableArrayList(BookDAO.getAllBooks()));

        // Load borrowers
        comboBorrowers.setItems(FXCollections.observableArrayList(BorrowerDAO.getAllBorrowers()));
    }

    // SEARCH BORROWER
    @FXML
    public void searchBorrower() {
        String keyword = txtSearchBorrower.getText().trim();

        comboBorrowers.setItems(
                FXCollections.observableArrayList(
                        BorrowerDAO.searchBorrower(keyword)
                )
        );
    }

    // BORROW BOOK
    @FXML
    public void borrowBook(ActionEvent event) {

        Borrower borrower = comboBorrowers.getValue();
        Book book = comboBooks.getValue();

        if (borrower == null || book == null) {
            showAlert("Error", "Select both borrower and book.");
            return;
        }

        // Check stock
        if (book.getQuantity() <= 0) {
            showAlert("Unavailable", "This book is out of stock.");
            return;
        }

        // BORROW
        boolean success = BorrowDAO.borrowBook(borrower.getId(), book.getId());

        if (success) {
            // Update quantity
            BookDAO.updateBook(
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getIsbn(),
                    book.getQuantity() - 1
            );

            showAlert("Success", "Book borrowed successfully!");

            // Refresh book list
            comboBooks.setItems(FXCollections.observableArrayList(BookDAO.getAllBooks()));

        } else {
            showAlert("Error", "Failed to borrow book.");
        }
    }

    // ALERT HELPERS
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
    }

    // GO BACK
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

package controllers;

import dao.BookDAO;
import models.Book;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class ManageBooksController {

    @FXML private TableView<Book> tableBooks;
    @FXML private TableColumn<Book, Integer> colId;
    @FXML private TableColumn<Book, String> colTitle;
    @FXML private TableColumn<Book, String> colAuthor;
    @FXML private TableColumn<Book, String> colIsbn;
    @FXML private TableColumn<Book, Integer> colQuantity;

    @FXML private TextField txtTitle, txtAuthor, txtIsbn, txtQuantity;

    private ObservableList<Book> bookList;

    @FXML
public void onRowSelect() {
    Book selected = tableBooks.getSelectionModel().getSelectedItem();
    if (selected != null) {
        txtTitle.setText(selected.getTitle());
        txtAuthor.setText(selected.getAuthor());
        txtIsbn.setText(selected.getIsbn());
        txtQuantity.setText(String.valueOf(selected.getQuantity()));
    }
}

    @FXML
public void initialize() {
    colId.setCellValueFactory(new PropertyValueFactory<>("id"));
    colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
    colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
    colIsbn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
    colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));

    loadBooks();

    // FIX: enable row selection
    tableBooks.setOnMouseClicked(event -> onRowSelect());
}


    private void loadBooks() {
        bookList = FXCollections.observableArrayList(BookDAO.getAllBooks());
        tableBooks.setItems(bookList);
    }

    @FXML
    public void addBook(ActionEvent event) {
        try {
            String title = txtTitle.getText();
            String author = txtAuthor.getText();
            String isbn = txtIsbn.getText();
            int qty = Integer.parseInt(txtQuantity.getText());

            BookDAO.addBook(title, author, isbn, qty);
            loadBooks();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void updateBook(ActionEvent event) {
        Book selected = tableBooks.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        try {
            BookDAO.updateBook(
                selected.getId(),
                txtTitle.getText(),
                txtAuthor.getText(),
                txtIsbn.getText(),
                Integer.parseInt(txtQuantity.getText())
            );
            loadBooks();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void deleteBook(ActionEvent event) {
        Book selected = tableBooks.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        BookDAO.deleteBook(selected.getId());
        loadBooks();
    }

    @FXML
    public void goBack(ActionEvent event) {
        loadScene("/views/librarian_dashboard.fxml", event);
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


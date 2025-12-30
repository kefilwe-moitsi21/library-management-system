package controllers;

import dao.ReportDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import models.BorrowRecord;

public class ReportController {

    @FXML private TableView<BorrowRecord> tableReports;

    @FXML private TableColumn<BorrowRecord, String> colUser;
    @FXML private TableColumn<BorrowRecord, String> colBook;
    @FXML private TableColumn<BorrowRecord, String> colBorrowDate;
    @FXML private TableColumn<BorrowRecord, String> colReturnDate;

    @FXML
    public void initialize() {

        colUser.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("username"));
        colBook.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("bookTitle"));
        colBorrowDate.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("borrowDate"));
        colReturnDate.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("returnDate"));

        tableReports.setItems(
                FXCollections.observableArrayList(
                        ReportDAO.getAllBorrowRecords()
                )
        );
    }

    @FXML
    public void goBack(ActionEvent event) {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                    getClass().getResource("/views/admin_dashboard.fxml")
            );
            javafx.scene.Parent root = loader.load();
            javafx.stage.Stage stage =
                    (javafx.stage.Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new javafx.scene.Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package models;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ReportEntry {

    private final StringProperty userName;
    private final StringProperty bookTitle;
    private final StringProperty borrowDate;
    private final StringProperty returnDate;
    private final StringProperty status;

    public ReportEntry(String userName, String bookTitle, String borrowDate, String returnDate, String status) {
        this.userName = new SimpleStringProperty(userName);
        this.bookTitle = new SimpleStringProperty(bookTitle);
        this.borrowDate = new SimpleStringProperty(borrowDate);
        this.returnDate = new SimpleStringProperty(returnDate);
        this.status = new SimpleStringProperty(status);
    }

    public StringProperty userNameProperty() { return userName; }
    public StringProperty bookTitleProperty() { return bookTitle; }
    public StringProperty borrowDateProperty() { return borrowDate; }
    public StringProperty returnDateProperty() { return returnDate; }
    public StringProperty statusProperty() { return status; }
}


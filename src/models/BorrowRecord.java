package models;

public class BorrowRecord {
    private int id;
    private String username;
    private String bookTitle;
    private String borrowDate;
    private String returnDate;

    public BorrowRecord(int id, String username, String bookTitle, String borrowDate, String returnDate) {
        this.id = id;
        this.username = username;
        this.bookTitle = bookTitle;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getBookTitle() { return bookTitle; }
    public String getBorrowDate() { return borrowDate; }
    public String getReturnDate() { return returnDate; }
}

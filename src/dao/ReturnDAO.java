package dao;

import models.Book;
import utils.DBConnection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ReturnDAO {

    public static List<Book> getBorrowedBooksByBorrower(int borrowerId) {
    List<Book> list = new ArrayList<>();

    String query = """
        SELECT b.id, b.title, b.author, b.isbn, b.quantity
        FROM borrow_records br
        JOIN books b ON br.book_id = b.id
        WHERE br.borrower_id = ? AND br.return_date IS NULL
    """;

    try {
        PreparedStatement stmt = DBConnection.getConnection().prepareStatement(query);
        stmt.setInt(1, borrowerId);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            list.add(new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("isbn"),
                    rs.getInt("quantity")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}


public static boolean returnBook(int borrowerId, int bookId) {
    String query = "UPDATE borrow_records SET return_date = CURRENT_DATE WHERE borrower_id = ? AND book_id = ? AND return_date IS NULL";

    try {
        PreparedStatement stmt = DBConnection.getConnection().prepareStatement(query);
        stmt.setInt(1, borrowerId);
        stmt.setInt(2, bookId);

        stmt.executeUpdate();
        return true;

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}

}


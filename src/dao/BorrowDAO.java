package dao;

import utils.DBConnection;
import java.sql.PreparedStatement;
import java.sql.Date;

public class BorrowDAO {

 public static boolean borrowBook(int borrowerId, int bookId) {
    String query = "INSERT INTO borrow_records (borrower_id, book_id, borrow_date) VALUES (?, ?, CURRENT_DATE)";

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

package dao;

import models.BorrowRecord;
import utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportDAO {

    public static List<BorrowRecord> getAllBorrowRecords() {
        List<BorrowRecord> list = new ArrayList<>();

        String query = """
            SELECT br.id,
                   bw.name AS borrowerName,
                   b.title AS bookTitle,
                   br.borrow_date,
                   br.return_date
            FROM borrow_records br
            JOIN borrowers bw ON br.borrower_id = bw.id
            JOIN books b ON br.book_id = b.id
            ORDER BY br.borrow_date DESC
        """;

        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(new BorrowRecord(
                        rs.getInt("id"),
                        rs.getString("borrowerName"),
                        rs.getString("bookTitle"),
                        rs.getString("borrow_date"),
                        rs.getString("return_date")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}

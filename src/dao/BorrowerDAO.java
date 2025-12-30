package dao;

import models.Borrower;
import utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BorrowerDAO {

    public static boolean addBorrower(String name, String phone, String email) {
        String query = "INSERT INTO borrowers (name, phone, email) VALUES (?,?,?)";

        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(query);
            stmt.setString(1, name);
            stmt.setString(2, phone);
            stmt.setString(3, email);
            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static List<Borrower> getAllBorrowers() {
        List<Borrower> list = new ArrayList<>();

        String query = "SELECT * FROM borrowers ORDER BY name ASC";

        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(new Borrower(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public static List<Borrower> searchBorrower(String keyword) {
    List<Borrower> list = new ArrayList<>();

    String query = "SELECT * FROM borrowers WHERE name LIKE ? ORDER BY name ASC";

    try {
        PreparedStatement stmt = DBConnection.getConnection().prepareStatement(query);
        stmt.setString(1, "%" + keyword + "%");
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            list.add(new Borrower(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("email")
            ));
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}

}

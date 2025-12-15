package dao;

import db.DBConnection;
import model.Book;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class BookDAO {
    public static boolean addBook(Book b) {
        String sql = "INSERT INTO books(title,author,publisher,year_published,total_quantity,available_quantity) VALUES(?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, b.getTitle());
            ps.setString(2, b.getAuthor());
            ps.setString(3, b.getPublisher());
            ps.setInt(4, b.getYearPublished());
            ps.setInt(5, b.getTotalQuantity());
            ps.setInt(6, b.getAvailableQuantity());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
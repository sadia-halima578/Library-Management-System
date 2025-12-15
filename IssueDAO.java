package dao;

import db.DBConnection;
import model.Issue;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Date;

public class IssueDAO {
    public static boolean issueBook(Issue issue) {
        String sql = "INSERT INTO issues(book_id, student_id, issue_date, due_date) VALUES (?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, issue.getBookId());
            ps.setInt(2, issue.getStudentId());
            ps.setDate(3, issue.getIssueDate());
            ps.setDate(4, issue.getDueDate());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean returnBook(int issueId, Date returnDate) {
        String sql = "UPDATE issues SET return_date=? WHERE issue_id=? AND return_date IS NULL";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, returnDate);
            ps.setInt(2, issueId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
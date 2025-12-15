package dao;

import db.DBConnection;
import model.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentDAO {
    public static boolean addStudent(Student s) {
        String sql = "INSERT INTO students(reg_no,name,department,email,phone) VALUES(?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getRegNo());
            ps.setString(2, s.getName());
            ps.setString(3, s.getDepartment());
            ps.setString(4, s.getEmail());
            ps.setString(5, s.getPhone());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
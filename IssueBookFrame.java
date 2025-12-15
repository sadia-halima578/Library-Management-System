package ui;

import dao.IssueDAO;
import model.Issue;
import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;

public class IssueBookFrame extends JFrame {
    JTextField bookId, studentId;

    public IssueBookFrame() {
        setTitle("Issue Book");
        setSize(300,200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel p = new JPanel(new GridLayout(3,2,10,10));
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        bookId = new JTextField();
        studentId = new JTextField();
        JButton issue = new JButton("Issue");

        p.add(new JLabel("Book ID")); p.add(bookId);
        p.add(new JLabel("Student ID")); p.add(studentId);
        p.add(new JLabel()); p.add(issue);

        add(p);

        issue.addActionListener(e -> {
            Issue i = new Issue();
            i.setBookId(Integer.parseInt(bookId.getText()));
            i.setStudentId(Integer.parseInt(studentId.getText()));
            i.setIssueDate(Date.valueOf(LocalDate.now()));
            i.setDueDate(Date.valueOf(LocalDate.now().plusWeeks(2)));

            if (IssueDAO.issueBook(i))
                JOptionPane.showMessageDialog(this,"Issued");
            else
                JOptionPane.showMessageDialog(this,"Error");
        });

        setVisible(true);
    }
}
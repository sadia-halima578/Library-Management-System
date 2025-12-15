package ui;

import dao.IssueDAO;
import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;

public class ReturnBookFrame extends JFrame {
    private JTextField txtIssueId;

    public ReturnBookFrame() {
        setTitle("Return Book");
        setSize(350, 180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Issue ID:"));
        txtIssueId = new JTextField();
        panel.add(txtIssueId);

        JButton btnReturn = new JButton("Return Book");
        panel.add(new JLabel());
        panel.add(btnReturn);

        add(panel);

        btnReturn.addActionListener(e -> {
            try {
                int issueId = Integer.parseInt(txtIssueId.getText().trim());
                boolean success = IssueDAO.returnBook(issueId, Date.valueOf(LocalDate.now()));
                if (success)
                    JOptionPane.showMessageDialog(this,"Book returned successfully!");
                else
                    JOptionPane.showMessageDialog(this,"Invalid Issue ID or already returned.");
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,"Issue ID must be a number!");
            }
        });

        setVisible(true);
    }
}
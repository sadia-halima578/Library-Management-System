package ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Library Management System");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JButton addBook = new JButton("Add Book");
        JButton issueBook = new JButton("Issue Book");
        JButton returnBook = new JButton("Return Book");
        JButton exit = new JButton("Exit");

        panel.add(addBook);
        panel.add(issueBook);
        panel.add(returnBook);
        panel.add(exit);
        add(panel);

        addBook.addActionListener(e -> new AddBookFrame());
        issueBook.addActionListener(e -> new IssueBookFrame());
        returnBook.addActionListener(e -> new ReturnBookFrame());
        exit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}
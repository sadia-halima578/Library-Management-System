package ui;

import dao.BookDAO;
import model.Book;
import javax.swing.*;
import java.awt.*;

public class AddBookFrame extends JFrame {
    private JTextField title, author, publisher, year, qty;

    public AddBookFrame() {
        setTitle("Add Book");
        setSize(350,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel p = new JPanel(new GridLayout(6,2,10,10));
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        title = new JTextField();
        author = new JTextField();
        publisher = new JTextField();
        year = new JTextField();
        qty = new JTextField();

        JButton save = new JButton("Save");

        p.add(new JLabel("Title")); p.add(title);
        p.add(new JLabel("Author")); p.add(author);
        p.add(new JLabel("Publisher")); p.add(publisher);
        p.add(new JLabel("Year")); p.add(year);
        p.add(new JLabel("Quantity")); p.add(qty);
        p.add(new JLabel()); p.add(save);

        add(p);

        save.addActionListener(e -> {
            Book b = new Book();
            b.setTitle(title.getText());
            b.setAuthor(author.getText());
            b.setPublisher(publisher.getText());
            b.setYearPublished(Integer.parseInt(year.getText()));
            b.setTotalQuantity(Integer.parseInt(qty.getText()));
            b.setAvailableQuantity(Integer.parseInt(qty.getText()));

            if (BookDAO.addBook(b))
                JOptionPane.showMessageDialog(this,"Book Added");
            else
                JOptionPane.showMessageDialog(this,"Error");
        });

        setVisible(true);
    }
}
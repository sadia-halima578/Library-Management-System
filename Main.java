import ui.MainFrame;
import java.sql.Connection;
import javax.swing.SwingUtilities;
import db.DBConnection;

public class Main {
    public static void main(String[] args) {
        Connection connection = DBConnection.getConnection();
        SwingUtilities.invokeLater(() -> {
            new MainFrame();
        });
    }
}
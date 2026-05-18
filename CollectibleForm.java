import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class CollectibleForm extends JFrame {
    private final JTextField collectibleTypeField = new JTextField(20);
    private final JTextField movieField = new JTextField(20);
    private final JTextField genreField = new JTextField(20);
    private final JTextField barcodeField = new JTextField(20);

    private static final String DB_URL = "jdbc:sqlite:collectibles.db";

    public CollectibleForm() {
        super("Collectible Entry Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;

        addRow(formPanel, gbc, 0, "Collectible Type:", collectibleTypeField);
        addRow(formPanel, gbc, 1, "Movie:", movieField);
        addRow(formPanel, gbc, 2, "Genre:", genreField);
        addRow(formPanel, gbc, 3, "Barcode:", barcodeField);

        JButton saveButton = new JButton("Save Collectible");
        saveButton.addActionListener(e -> saveCollectible());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(saveButton);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);

        initializeDatabase();
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row, String label, JTextField field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    private void initializeDatabase() {
        String createTableSql = """
            CREATE TABLE IF NOT EXISTS collectibles (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                collectible_type TEXT NOT NULL,
                movie TEXT NOT NULL,
                genre TEXT NOT NULL,
                barcode TEXT NOT NULL UNIQUE
            )
            """;

        try (Connection connection = DriverManager.getConnection(DB_URL);
             Statement statement = connection.createStatement()) {
            statement.execute(createTableSql);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error initializing database: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveCollectible() {
        String collectibleType = collectibleTypeField.getText().trim();
        String movie = movieField.getText().trim();
        String genre = genreField.getText().trim();
        String barcode = barcodeField.getText().trim();

        if (collectibleType.isEmpty() || movie.isEmpty() || genre.isEmpty() || barcode.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String insertSql = "INSERT INTO collectibles (collectible_type, movie, genre, barcode) VALUES (?, ?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(DB_URL);
             PreparedStatement preparedStatement = connection.prepareStatement(insertSql)) {

            preparedStatement.setString(1, collectibleType);
            preparedStatement.setString(2, movie);
            preparedStatement.setString(3, genre);
            preparedStatement.setString(4, barcode);
            preparedStatement.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Collectible saved successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            collectibleTypeField.setText("");
            movieField.setText("");
            genreField.setText("");
            barcodeField.setText("");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error saving collectible: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CollectibleForm form = new CollectibleForm();
            form.setVisible(true);
        });
    }
}

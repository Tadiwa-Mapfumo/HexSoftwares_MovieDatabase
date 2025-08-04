import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MovieForm extends JDialog {
    // Text fields for movie details input
    private JTextField titleField, genreField, yearField;
    // Reference to the movie database for adding/updating records
    private final MovieDatabase db;
    // Runnable callback to refresh the movie list after save
    private final Runnable onSave;
    // If editing, the movie object to be edited; null if adding new
    private final Movie movieToEdit;

    /**
     * Constructor for the form dialog to add or edit a movie.
     *
     * @param db        MovieDatabase instance to add or update movies
     * @param onSave    Callback to run after saving to refresh the movie list UI
     * @param movieToEdit Movie object to edit, or null to add new
     */
    public MovieForm(MovieDatabase db, Runnable onSave, Movie movieToEdit) {
        this.db = db;
        this.onSave = onSave;
        this.movieToEdit = movieToEdit;

        // Set dialog title depending on mode (add or edit)
        setTitle(movieToEdit == null ? "Add New Movie" : "Edit Movie");
        setModal(true); // Block input to other windows while open
        setSize(350, 250);
        setLocationRelativeTo(null); // Center on screen
        setLayout(new BorderLayout());

        // Define theme colors
        Color yellow = new Color(255, 204, 0);
        Color black = Color.BLACK;

        // Create top panel with a Back button to close the dialog
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(yellow);

        JButton backButton = new JButton("← Back");
        backButton.setForeground(black);
        backButton.setBackground(yellow);
        backButton.setBorder(BorderFactory.createEmptyBorder()); // No border for clean look
        backButton.setFocusPainted(false);
        backButton.setFont(new Font("Arial", Font.BOLD, 13));
        backButton.addActionListener(e -> dispose()); // Close dialog on click
        topPanel.add(backButton);
        add(topPanel, BorderLayout.NORTH);

        // Main form panel with labels and input fields in a grid layout
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); // Padding around form
        formPanel.setBackground(black);

        // Initialize text fields for user input
        titleField = new JTextField();
        genreField = new JTextField();
        yearField = new JTextField();

        // Add labels and input fields to form panel with theme colors
        formPanel.add(label("Title:", yellow));
        formPanel.add(titleField);
        formPanel.add(label("Genre:", yellow));
        formPanel.add(genreField);
        formPanel.add(label("Year:", yellow));
        formPanel.add(yearField);

        // Save button to add or update movie
        JButton saveButton = new JButton("Save");
        saveButton.setBackground(yellow);
        saveButton.setForeground(black);
        saveButton.setFocusPainted(false);
        saveButton.setFont(new Font("Arial", Font.BOLD, 14));
        saveButton.addActionListener(e -> {
            // Retrieve and validate input
            String title = titleField.getText().trim();
            String genre = genreField.getText().trim();
            int year;

            try {
                year = Integer.parseInt(yearField.getText().trim());
            } catch (NumberFormatException ex) {
                // Show error if year is not a number
                JOptionPane.showMessageDialog(this, "Year must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (title.isEmpty() || genre.isEmpty()) {
                // Show warning if any field is empty
                JOptionPane.showMessageDialog(this, "Please fill all fields.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Add new movie or update existing movie in database
            if (movieToEdit == null) {
                db.addMovie(title, genre, year);
            } else {
                db.updateMovie(movieToEdit.getId(), title, genre, year);
            }

            // Run the callback to refresh UI and close the form
            onSave.run();
            dispose();
        });

        formPanel.add(new JLabel()); // Empty cell to align Save button properly
        formPanel.add(saveButton);

        add(formPanel, BorderLayout.CENTER);

        // If editing, pre-fill the form fields with existing movie data
        if (movieToEdit != null) {
            titleField.setText(movieToEdit.getTitle());
            genreField.setText(movieToEdit.getGenre());
            yearField.setText(String.valueOf(movieToEdit.getYear()));
        }
    }

    /**
     * Helper method to create styled labels.
     *
     * @param text  Label text
     * @param color Text color
     * @return Configured JLabel
     */
    private JLabel label(String text, Color color) {
        JLabel label = new JLabel(text);
        label.setForeground(color);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        return label;
    }
}

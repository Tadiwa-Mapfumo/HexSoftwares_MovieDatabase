import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.stream.Collectors;

public class MovieApp extends JFrame {
    // The database instance to store and retrieve movies
    private MovieDatabase db;
    // Panel to list movies dynamically
    private JPanel moviePanel;
    // Panel containing form inputs for adding new movies, initially hidden
    private JPanel addPanel;
    // Search field for filtering movies by title
    private JTextField searchField;

    // Fields for movie data input in the add movie form
    private JTextField titleField;
    private JTextField genreField;
    private JTextField yearField;

    // Custom yellow color used throughout the UI for consistency
    private final Color yellow = new Color(255, 204, 0);

    public MovieApp() {
        db = new MovieDatabase(); // Initialize the movie database

        // Basic JFrame setup
        setTitle("Movie Database");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null); // Center on screen
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.BLACK); // Background color of the window

        // Create the top navigation bar panel with left-aligned flow layout
        JPanel navBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        navBar.setBackground(Color.BLACK);

        // Create buttons and search field for the nav bar
        JButton addButton = new JButton("Add Movie");
        JButton filterButton = new JButton("Filter");
        searchField = new JTextField(20);

        // Style the nav bar buttons and search field for consistent look
        styleNavButton(addButton);
        styleNavButton(filterButton);
        styleTextField(searchField);

        // Show/hide the add movie form when clicking "Add Movie"
        addButton.addActionListener(e -> {
            addPanel.setVisible(!addPanel.isVisible());
            if (addPanel.isVisible()) {
                titleField.requestFocus(); // Focus on title field when form opens
            }
        });

        // Show themed message for filter button (feature coming soon)
        filterButton.addActionListener(e -> showThemedFilterMessage());

        // On typing in search, update movie list filtered by search query
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                loadMovies(searchField.getText().trim());
            }
        });

        // Add nav bar components to the nav bar panel
        navBar.add(addButton);
        navBar.add(filterButton);
        navBar.add(searchField);

        // Add the nav bar to the top of the frame
        add(navBar, BorderLayout.NORTH);

        // Initialize the panel that will contain the list of movies
        moviePanel = new JPanel();
        moviePanel.setLayout(new BoxLayout(moviePanel, BoxLayout.Y_AXIS)); // Vertical stacking
        moviePanel.setBackground(Color.BLACK);

        // Add scrolling capability to movie list panel
        JScrollPane scrollPane = new JScrollPane(moviePanel);
        scrollPane.setBorder(null); // Remove default border for cleaner look
        add(scrollPane, BorderLayout.CENTER); // Add scroll pane to center of frame

        // Setup the add movie form panel (initially hidden)
        addPanel = new JPanel(new GridLayout(6, 2, 10, 10)); // 6 rows, 2 cols, with gaps
        addPanel.setBackground(Color.BLACK);
        addPanel.setBorder(new EmptyBorder(10, 10, 10, 10)); // Padding around panel
        addPanel.setVisible(false); // Hidden initially

        // Initialize form input fields
        titleField = new JTextField();
        genreField = new JTextField();
        yearField = new JTextField();

        // Add labels and fields to the form panel
        addPanel.add(label("Title:", yellow));
        addPanel.add(titleField);
        addPanel.add(label("Genre:", yellow));
        addPanel.add(genreField);
        addPanel.add(label("Year:", yellow));
        addPanel.add(yearField);

        // Create a back button to hide the add movie form
        JButton backButton = new JButton("← Back");
        backButton.setBackground(Color.BLACK);
        backButton.setForeground(yellow);
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createEmptyBorder());
        backButton.addActionListener(e -> addPanel.setVisible(false));

        // Create a save button to add movie from form data
        JButton saveButton = new JButton("Save");
        saveButton.setBackground(yellow);
        saveButton.setForeground(Color.BLACK);
        saveButton.addActionListener(e -> addMovie());

        // Add back and save buttons to the form panel
        addPanel.add(backButton);
        addPanel.add(saveButton);

        // Add the form panel to the bottom of the frame
        add(addPanel, BorderLayout.SOUTH);

        loadMovies(); // Load and display movies initially
        setVisible(true); // Show the window
    }

    /**
     * Helper method to create a JLabel with consistent font and color.
     */
    private JLabel label(String text, Color color) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(color);
        lbl.setFont(new Font("Dialog", Font.BOLD, 14));
        return lbl;
    }

    /**
     * Adds a new movie to the database from the input fields, with validation.
     */
    private void addMovie() {
        String title = titleField.getText().trim();
        String genre = genreField.getText().trim();
        String yearStr = yearField.getText().trim();

        // Validate that no field is empty
        if (title.isEmpty() || genre.isEmpty() || yearStr.isEmpty()) {
            showError("All fields are required.");
            return;
        }

        int year;
        try {
            year = Integer.parseInt(yearStr); // Validate year is numeric
        } catch (NumberFormatException e) {
            showError("Year must be a number.");
            return;
        }

        db.addMovie(title, genre, year); // Add movie to database

        // Clear form fields and hide the form
        titleField.setText("");
        genreField.setText("");
        yearField.setText("");
        addPanel.setVisible(false);

        loadMovies(); // Refresh movie list to show new entry
    }

    /**
     * Displays a themed error message dialog.
     */
    private void showError(String message) {
        // Customize JOptionPane colors for dark theme with yellow accent
        UIManager.put("OptionPane.background", Color.BLACK);
        UIManager.put("Panel.background", Color.BLACK);
        UIManager.put("OptionPane.messageForeground", yellow);
        UIManager.put("Button.background", Color.BLACK);
        UIManager.put("Button.foreground", yellow);
        UIManager.put("Button.focus", yellow);

        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);

        // Reset UIManager properties to defaults after dialog
        UIManager.put("OptionPane.background", null);
        UIManager.put("Panel.background", null);
        UIManager.put("OptionPane.messageForeground", null);
        UIManager.put("Button.background", null);
        UIManager.put("Button.foreground", null);
        UIManager.put("Button.focus", null);
    }

    /**
     * Shows a themed informational message about filter functionality.
     */
    private void showThemedFilterMessage() {
        // Customize JOptionPane for dark theme
        UIManager.put("OptionPane.background", Color.BLACK);
        UIManager.put("Panel.background", Color.BLACK);
        UIManager.put("OptionPane.messageForeground", yellow);
        UIManager.put("Button.background", Color.BLACK);
        UIManager.put("Button.foreground", yellow);
        UIManager.put("Button.focus", yellow);

        JOptionPane.showMessageDialog(this, "Filter functionality coming soon!", "Filter", JOptionPane.INFORMATION_MESSAGE);

        // Reset UIManager properties to defaults
        UIManager.put("OptionPane.background", null);
        UIManager.put("Panel.background", null);
        UIManager.put("OptionPane.messageForeground", null);
        UIManager.put("Button.background", null);
        UIManager.put("Button.foreground", null);
        UIManager.put("Button.focus", null);
    }

    /**
     * Styles navigation bar buttons with black background, yellow text, and yellow border.
     */
    private void styleNavButton(JButton button) {
        button.setBackground(Color.BLACK);
        button.setForeground(yellow);
        button.setFocusPainted(false); // Removes the focus rectangle on click
        button.setBorder(BorderFactory.createLineBorder(yellow)); // Yellow border line
    }

    /**
     * Styles text fields with dark gray background and yellow text/caret/border.
     */
    private void styleTextField(JTextField field) {
        field.setBackground(Color.DARK_GRAY);
        field.setForeground(yellow);
        field.setCaretColor(yellow);
        field.setBorder(BorderFactory.createLineBorder(yellow));
    }

    /**
     * Loads all movies without any filter.
     */
    private void loadMovies() {
        loadMovies(""); // Calls overloaded method with empty query string
    }

    /**
     * Loads and displays movies filtered by the search query (case-insensitive).
     */
    private void loadMovies(String query) {
        moviePanel.removeAll(); // Clear current movie list display
        List<Movie> movies = db.getAllMovies();

        // Filter movies by query if not empty
        if (!query.isEmpty()) {
            movies = movies.stream()
                    .filter(m -> m.getTitle().toLowerCase().contains(query.toLowerCase()))
                    .collect(Collectors.toList());
        }

        // Create UI components for each movie and add to moviePanel
        for (Movie movie : movies) {
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBorder(new EmptyBorder(10, 10, 10, 10));
            panel.setBackground(Color.BLACK);

            // Change background color on hover for better UX
            panel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    panel.setBackground(new Color(30, 30, 30));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    panel.setBackground(Color.BLACK);
                }
            });

            // Movie title and year label
            JLabel label = new JLabel(movie.getTitle() + " (" + movie.getYear() + ")");
            label.setForeground(yellow);
            label.setFont(new Font("Dialog", Font.PLAIN, 18));
            panel.add(label, BorderLayout.WEST);

            // "..." label for popup menu access
            JLabel dots = new JLabel("...");
            dots.setFont(new Font("Dialog", Font.BOLD, 24));
            dots.setForeground(yellow);
            dots.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            // Popup menu with Edit and Delete options
            JPopupMenu menu = new JPopupMenu();
            menu.setBackground(Color.BLACK);

            JMenuItem edit = new JMenuItem("Edit");
            JMenuItem delete = new JMenuItem("Delete");

            // Style menu items for dark theme
            edit.setBackground(Color.BLACK);
            delete.setBackground(Color.BLACK);
            edit.setForeground(yellow);
            delete.setForeground(yellow);

            // Edit movie action: open MovieForm (not shown in this snippet)
            edit.addActionListener(e -> new MovieForm(db, this::loadMovies, movie));

            // Delete movie action with confirmation dialog
            delete.addActionListener(e -> {
                int response = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete '" + movie.getTitle() + "'?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );
                if (response == JOptionPane.YES_OPTION) {
                    db.deleteMovie(movie.getId());
                    loadMovies(query); // Reload filtered movie list
                }
            });

            // Add menu items to popup menu
            menu.add(edit);
            menu.add(delete);

            // Show popup menu when "..." is clicked
            dots.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    menu.show(dots, e.getX(), e.getY());
                }
            });

            // Add dots label to the right of the movie panel
            panel.add(dots, BorderLayout.EAST);
            // Add the entire movie panel to the list container
            moviePanel.add(panel);
        }

        // Refresh UI to display updated movie list
        moviePanel.revalidate();
        moviePanel.repaint();
    }

    // Main method to launch the app safely on the Swing event dispatch thread
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MovieApp::new);
    }
}

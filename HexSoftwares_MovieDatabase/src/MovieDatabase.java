import java.sql.*;
import java.util.ArrayList;

public class MovieDatabase {

    /**
     * Adds a new movie to the database.
     * @param title The title of the movie.
     * @param genre The genre of the movie.
     * @param year The release year of the movie.
     */
    public void addMovie(String title, String genre, int year) {
        // Use try-with-resources to auto-close the connection
        try (Connection conn = DBUtil.getConnection()) {
            // Prepare SQL INSERT statement with placeholders
            String sql = "INSERT INTO movies (title, genre, year) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);

            // Set the parameters for the placeholders
            stmt.setString(1, title);
            stmt.setString(2, genre);
            stmt.setInt(3, year);

            // Execute the INSERT operation
            stmt.executeUpdate();
        } catch (SQLException e) {
            // Print stack trace if an error occurs during database operation
            e.printStackTrace();
        }
    }

    /**
     * Deletes a movie from the database by its unique ID.
     * @param id The ID of the movie to delete.
     */
    public void deleteMovie(int id) {
        try (Connection conn = DBUtil.getConnection()) {
            // Prepare DELETE statement with a placeholder for the movie ID
            String sql = "DELETE FROM movies WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);

            // Set the movie ID parameter
            stmt.setInt(1, id);

            // Execute the DELETE operation
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieves all movies stored in the database.
     * @return An ArrayList of Movie objects containing all movie records.
     */
    public ArrayList<Movie> getAllMovies() {
        ArrayList<Movie> list = new ArrayList<>();

        // Try-with-resources for connection, statement, and result set
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM movies")) {

            // Iterate through the result set
            while (rs.next()) {
                // Create a new Movie object for each row and add to the list
                list.add(new Movie(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("genre"),
                    rs.getInt("year")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Return the list of movies
        return list;
    }

    /**
     * Updates an existing movie's information based on its ID.
     * @param id The ID of the movie to update.
     * @param title The new title.
     * @param genre The new genre.
     * @param year The new release year.
     */
    public void updateMovie(int id, String title, String genre, int year) {
        try (Connection conn = DBUtil.getConnection()) {
            // Prepare UPDATE statement with placeholders for movie attributes
            String sql = "UPDATE movies SET title = ?, genre = ?, year = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);

            // Set the parameters for the placeholders
            stmt.setString(1, title);
            stmt.setString(2, genre);
            stmt.setInt(3, year);
            stmt.setInt(4, id);

            // Execute the UPDATE operation
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

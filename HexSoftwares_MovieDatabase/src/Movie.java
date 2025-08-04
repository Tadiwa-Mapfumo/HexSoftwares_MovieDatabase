// Movie.java
// Class to represent a Movie entity with attributes and basic getters

public class Movie {
    // Unique identifier for the movie, typically from the database primary key
    private int id;
    
    // Title of the movie
    private String title;
    
    // Genre of the movie (e.g., Action, Comedy, Drama)
    private String genre;
    
    // Release year of the movie
    private int year;

    // Constructor to initialize all attributes of the Movie
    public Movie(int id, String title, String genre, int year) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.year = year;
    }

    // Getter for movie ID
    public int getId() { return id; }
    
    // Getter for movie title
    public String getTitle() { return title; }
    
    // Getter for movie genre
    public String getGenre() { return genre; }
    
    // Getter for movie release year
    public int getYear() { return year; }

    // Override toString to provide a readable representation of the Movie object
    public String toString() {
        // Format: "id: title (genre, year)"
        return id + ": " + title + " (" + genre + ", " + year + ")";
    }
}

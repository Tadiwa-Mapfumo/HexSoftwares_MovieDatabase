# 🎬 Java Movie Database Application

A modern desktop application built using Java Swing and MySQL to manage a list of movies. Users can add, edit, delete, and search movies through a responsive black-and-yellow themed GUI. Ideal for practicing CRUD operations and desktop GUI design.

## 🖥️ Features

- 🧾 View all movies in a stylish table layout
- ➕ Add new movies with title, genre, and release year
- ✏️ Edit existing movie entries
- 🗑️ Delete movies from the database
- 🔍 Live search functionality with placeholder guidance
- 🎨 Modern UI: black background with yellow accents
- 🔙 Back button in both Add and Edit forms for easy navigation
- 💾 MySQL integration for persistent storage

## 📸 Screenshots

> *(Add your screenshots here showing the dashboard, add/edit forms, etc.)*

## 🛠️ Tech Stack

- **Language:** Java (Swing)
- **Database:** MySQL
- **IDE:** Visual Studio Code / IntelliJ / NetBeans
- **UI Theme:** Custom Black and Yellow

## 🗃️ Database Schema

```sql
CREATE TABLE movies (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    genre VARCHAR(50),
    year INT
);

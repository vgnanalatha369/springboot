package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class MovieManagementController {

    // 1. GET - Display all movies
    @GetMapping("/movies")
    public String getAllMovies() {
        return "Displaying all movies";
    }

    // 2. GET - Search movie by ID
    @GetMapping("/movies/{id}")
    public String getMovieById(@PathVariable int id) {
        return "Movie ID: " + id;
    }

    // 3. GET - Search movies by genre
    @GetMapping("/movies/search")
    public String searchMoviesByGenre(@RequestParam String genre) {
        return "Movies Genre: " + genre;
    }

    // 4. POST - Add a new movie
    @PostMapping("/movies")
    public String addMovie(@RequestBody Movie movie) {
        return "Movie added successfully: " + movie;
    }

    // 5. PUT - Update movie details
    @PutMapping("/movies/{id}")
    public String updateMovie(
            @PathVariable int id,
            @RequestBody Movie movie) {

        return "Movie ID: " + id +
               " updated successfully: " + movie;
    }

    // 6. DELETE - Delete movie
    @DeleteMapping("/movies/{id}")
    public String deleteMovie(@PathVariable int id) {
        return "Movie ID: " + id + " deleted successfully";
    }
}

// Movie class
class Movie {

    private int movieId;
    private String movieName;
    private String director;
    private String genre;
    private double rating;

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Movie ID: " + movieId +
               ", Movie Name: " + movieName +
               ", Director: " + director +
               ", Genre: " + genre +
               ", Rating: " + rating;
    }
}


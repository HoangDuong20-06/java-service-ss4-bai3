package org.test.bai3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.test.bai3.modal.Movie;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    private static final List<Movie> mockMovieDatabase = new ArrayList<>();

    static {
        mockMovieDatabase.add(new Movie("M001", "Interstellar", "Sci-Fi", 2014));
        mockMovieDatabase.add(new Movie("M002", "Inception", "Sci-Fi", 2010));
        mockMovieDatabase.add(new Movie("M003", "The Conjuring", "Horror", 2013));
        mockMovieDatabase.add(new Movie("M004", "The Hangover", "Comedy", 2009));
        mockMovieDatabase.add(new Movie("M005", "Avatar", "Sci-Fi", 2009));
    }
    @GetMapping("/{movieId}")
    public ResponseEntity<?> getMovieById(@PathVariable String movieId) {
        return mockMovieDatabase.stream()
                .filter(movie -> movie.getMovieId().equalsIgnoreCase(movieId))
                .findFirst()
                .map(movie -> ResponseEntity.ok((Object) movie))
                .orElse(ResponseEntity.status(404).body("Không tìm thấy bộ phim có ID: " + movieId));
    }
    @GetMapping
    public ResponseEntity<List<Movie>> getMovies(@RequestParam(required = false) String genre) {

        if (genre == null || genre.trim().isEmpty()) {
            return ResponseEntity.ok(mockMovieDatabase);
        }
        List<Movie> filteredMovies = mockMovieDatabase.stream()
                .filter(movie -> movie.getGenre().equalsIgnoreCase(genre.trim()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(filteredMovies);
    }
}

package com.moviedb.controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.moviedb.entity.Movie;
import com.moviedb.service.MovieService;
@RestController
@RequestMapping("/api/movies")
public class MovieController {
    private final MovieService movieService;
    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }
    @PostMapping
    public Movie addMovie(@RequestBody Movie movie) {
        return movieService.addMovie(movie);
    }
    @GetMapping
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }
    @GetMapping("/search")
    public List<Movie> searchMovies(@RequestParam String title) {
        return movieService.searchMovies(title);
    }
    @GetMapping("/recommend")
    public List<Movie> recommendMovies(
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String mood,
            @RequestParam(required = false) String language,
            @RequestParam(required = false) Double rating,
            @RequestParam(required = false) Integer year
    ) {
        return movieService.recommendMovies(genre, mood, language, rating, year);
    }
    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable Long id) {
        if (movieService.deleteMovie(id)) {
            return "Movie deleted successfully";
        }
        return "Movie not found";
    }
}
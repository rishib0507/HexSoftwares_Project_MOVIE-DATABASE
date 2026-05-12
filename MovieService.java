package com.moviedb.service;

import com.moviedb.entity.Movie;
import com.moviedb.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public List<Movie> searchMovies(String title) {
        return movieRepository.findByTitleContainingIgnoreCase(title);
    }

    public boolean deleteMovie(Long id) {
        if (movieRepository.existsById(id)) {
            movieRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Movie> recommendMovies(String genre, String mood, String language, Double rating, Integer year) {
        return movieRepository.findAll()
                .stream()
                .map(movie -> new MovieScore(movie, calculateScore(movie, genre, mood, language, rating, year)))
                .filter(movieScore -> movieScore.score > 0)
                .sorted(Comparator.comparingInt(MovieScore::getScore).reversed())
                .limit(10)
                .map(MovieScore::getMovie)
                .toList();
    }

    private int calculateScore(Movie movie, String genre, String mood, String language, Double rating, Integer year) {
        int score = 0;

        if (genre != null && !genre.isBlank() &&
                movie.getGenre().toLowerCase().contains(genre.toLowerCase())) {
            score += 40;
        }

        if (mood != null && !mood.isBlank() &&
                movie.getMood().toLowerCase().contains(mood.toLowerCase())) {
            score += 35;
        }

        if (language != null && !language.isBlank() &&
                movie.getLanguage().equalsIgnoreCase(language)) {
            score += 25;
        }

        if (rating != null && movie.getRating() >= rating) {
            score += 20;
        }

        if (year != null && movie.getReleaseYear() >= year) {
            score += 15;
        }

        if (movie.getRating() >= 8.5) {
            score += 15;
        } else if (movie.getRating() >= 8.0) {
            score += 10;
        } else if (movie.getRating() >= 7.0) {
            score += 5;
        }

        if (movie.getReleaseYear() >= 2020) {
            score += 8;
        } else if (movie.getReleaseYear() >= 2010) {
            score += 5;
        }

        return score;
    }

    private static class MovieScore {
        private final Movie movie;
        private final int score;

        public MovieScore(Movie movie, int score) {
            this.movie = movie;
            this.score = score;
        }

        public Movie getMovie() {
            return movie;
        }

        public int getScore() {
            return score;
        }
    }
}
package com.moviedb.service;

import com.moviedb.entity.Movie;
import com.moviedb.entity.WatchlistMovie;
import com.moviedb.repository.MovieRepository;
import com.moviedb.repository.WatchlistRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WatchlistService {

    private final WatchlistRepository watchlistRepository;
    private final MovieRepository movieRepository;

    public WatchlistService(WatchlistRepository watchlistRepository, MovieRepository movieRepository) {
        this.watchlistRepository = watchlistRepository;
        this.movieRepository = movieRepository;
    }

    public List<WatchlistMovie> getWatchlist() {
        return watchlistRepository.findAll();
    }

    public String addToWatchlist(Long movieId) {
        if (watchlistRepository.existsByMovieId(movieId)) {
            return "Movie already exists in watchlist";
        }

        Movie movie = movieRepository.findById(movieId).orElse(null);

        if (movie == null) {
            return "Movie not found";
        }

        WatchlistMovie watchlistMovie = new WatchlistMovie(
                movie.getId(),
                movie.getTitle(),
                movie.getGenre(),
                movie.getRating(),
                movie.getImageUrl()
        );

        watchlistRepository.save(watchlistMovie);

        return "Movie added to watchlist";
    }

    @Transactional
    public String removeFromWatchlist(Long movieId) {
        if (!watchlistRepository.existsByMovieId(movieId)) {
            return "Movie not found in watchlist";
        }

        watchlistRepository.deleteByMovieId(movieId);
        return "Movie removed from watchlist";
    }
}
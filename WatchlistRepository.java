package com.moviedb.repository;

import com.moviedb.entity.WatchlistMovie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WatchlistRepository extends JpaRepository<WatchlistMovie, Long> {

    boolean existsByMovieId(Long movieId);

    void deleteByMovieId(Long movieId);
}
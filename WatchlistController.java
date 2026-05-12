package com.moviedb.controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.moviedb.entity.WatchlistMovie;
import com.moviedb.service.WatchlistService;
@RestController
@RequestMapping("/api/watchlist")
public class WatchlistController {
    private final WatchlistService watchlistService;
    public WatchlistController(WatchlistService watchlistService) {
        this.watchlistService = watchlistService;
    }
    @GetMapping
    public List<WatchlistMovie> getWatchlist() {
        return watchlistService.getWatchlist();
    }
    @PostMapping("/{movieId}")
    public String addToWatchlist(@PathVariable Long movieId) {
        return watchlistService.addToWatchlist(movieId);
    }
    @DeleteMapping("/{movieId}")
    public String removeFromWatchlist(@PathVariable Long movieId) {
        return watchlistService.removeFromWatchlist(movieId);
    }
}
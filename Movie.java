package com.moviedb.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String genre;
    private String director;
    private int releaseYear;
    private double rating;
    private String language;
    private String mood;
    @Column(length = 1500)
    private String description;
    @Column(length = 1000)
    private String imageUrl;
    @Column(length = 1000)
    private String trailerUrl;
    public Movie() {
    }
    public Movie(String title, String genre, String director, int releaseYear,
                 double rating, String language, String mood,
                 String description, String imageUrl, String trailerUrl) {
        this.title = title;
        this.genre = genre;
        this.director = director;
        this.releaseYear = releaseYear;
        this.rating = rating;
        this.language = language;
        this.mood = mood;
        this.description = description;
        this.imageUrl = imageUrl;
        this.trailerUrl = trailerUrl;
    }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public String getDirector() { return director; }
    public int getReleaseYear() { return releaseYear; }
    public double getRating() { return rating; }
    public String getLanguage() { return language; }
    public String getMood() { return mood; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }
    public String getTrailerUrl() { return trailerUrl; }
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setDirector(String director) { this.director = director; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
    public void setRating(double rating) { this.rating = rating; }
    public void setLanguage(String language) { this.language = language; }
    public void setMood(String mood) { this.mood = mood; }
    public void setDescription(String description) { this.description = description; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public void setTrailerUrl(String trailerUrl) { this.trailerUrl = trailerUrl; }
}
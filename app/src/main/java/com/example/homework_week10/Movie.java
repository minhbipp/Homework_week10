package com.example.homework_week10;

public class Movie {
    private String title;
    private Integer year;
    private String genre;
    private String posterResource;

    public Movie(String title, Integer year, String genre, String posterResource) {

        this.title = (title == null || title.isEmpty()) ? "Missing Title" : title;
        this.year = (year != null && year > 0) ? year : 0; // Handle negative or null years
        this.genre = (genre == null || genre.isEmpty()) ? "Unknown Genre" : genre;
        this.posterResource = (posterResource == null) ? "placeholder" : posterResource;
    }

    // Standard Getters
    public String getTitle() { return title; }
    public Integer getYear() { return year; }
    public String getGenre() { return genre; }
    public String getPosterResource() { return posterResource; }
}
package com.example.musicapp.models;

public class Song {
    private int id;
    private String title;
    private String artist;
    private String duration;
    private String audioUrl;
    private String thumbnailUrl;
    private String category;

    // Constructors
    public Song() {}

    public Song(String title, String artist, String duration, String audioUrl, String thumbnailUrl, String category) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
        this.audioUrl = audioUrl;
        this.thumbnailUrl = thumbnailUrl;
        this.category = category;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getArtist() { return artist; }
    public void setArtist(String artist) { this.artist = artist; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public String getAudioUrl() { return audioUrl; }
    public void setAudioUrl(String audioUrl) { this.audioUrl = audioUrl; }

    public String getThumbnailUrl() { return thumbnailUrl; }
    public void setThumbnailUrl(String thumbnailUrl) { this.thumbnailUrl = thumbnailUrl; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
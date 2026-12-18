package com.example.project;
public class Destination {
    private String id;
    private String name;
    private String location;
    private String description;
    private int imageResId;
    private boolean isFavorite = false;

    public Destination(String id, String name, String location, String description, int imageResId) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.description = description;
        this.imageResId = imageResId;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public int getImageResId() { return imageResId; }

    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}
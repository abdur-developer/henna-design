package com.example.myapplication.model;

public class FavItem {
    private String title;
    private String key_id;
    private int imageResource;

    public FavItem() {
    }

    public FavItem(String title, String key_id, int imageResource) {
        this.title = title;
        this.key_id = key_id;
        this.imageResource = imageResource;
    }

    public String getTitle() {
        return title;
    }

    public String getKey_id() {
        return key_id;
    }

    public int getImageResource() {
        return imageResource;
    }
}

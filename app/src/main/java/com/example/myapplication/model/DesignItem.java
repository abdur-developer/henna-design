package com.example.myapplication.model;

public class DesignItem {
    private int imageResource;
    private String title;
    private String key_id;
    private String favStatus;

    public DesignItem() {
    }

    public DesignItem(int imageResource, String title, String key_id, String favStatus) {
        this.imageResource = imageResource;
        this.title = title;
        this.key_id = key_id;
        this.favStatus = favStatus;
    }

    public int getImageResource() {
        return imageResource;
    }

    public String getTitle() {
        return title;
    }

    public String getKey_id() {
        return key_id;
    }

    public String getFavStatus() {
        return favStatus;
    }
}

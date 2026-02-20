package com.example.myapplication.model;

public class ItemModel {
    private final String title;
    private final int ImgResId;

    public ItemModel(String title, int imgResId) {
        this.title = title;
        ImgResId = imgResId;
    }

    public String getTitle() {
        return title;
    }

    public int getImgResId() {
        return ImgResId;
    }
}

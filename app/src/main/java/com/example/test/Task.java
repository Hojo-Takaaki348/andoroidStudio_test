package com.example.test;

public class Task {
    private String title;
    private boolean is_completed;


    public void setTitle(String title) {
        this.title = title;
        this.is_completed = false;
    }

    public String getTitle() {
        return title;
    }

    public void changeCheck() {
        this.is_completed = !this.is_completed;
    }
}

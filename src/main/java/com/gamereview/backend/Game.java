package com.gamereview.backend;



public class Game {
    int id;
    String title;
    double averageScore;

    Game(int id, String title, double averageScore) {
        this.id = id;
        this.title = title;
        this.averageScore = averageScore;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(double averageScore) {
        this.averageScore = averageScore;
    }



}

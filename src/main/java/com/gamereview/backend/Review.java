package com.gamereview.backend;

public class Review {
  private int id;
  private int gameId;
    private String author;
    private double score;
    private String comment;



    public Review(){

    }

   public  int getId() {
        return id;
    }
    public int getGameId() {
        return gameId;
    }
    public String getAuthor() {
        return author;
    }
    public double getScore() {
        return score;
    }
    public String getComment() {
        return comment;
    }

    public void setId(int id) {
        this.id = id;
    }


    public void setGameId(int gameId) {
        this.gameId = gameId;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void updateReview( double newScore, String newComment) {
     if(getGameId() == gameId && getAuthor().equals(author)) {
         this.score = newScore;
         this.comment = newComment;
     }
    }


}

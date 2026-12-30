package com.gamereview.backend;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
public class GameController {
    private final List<Review> reviews = new ArrayList<>();
    private final List<Game> games = List.of(
            new Game(1, "The Legend of Zelda: Breath of the Wild", 9.5),
            new Game(2, "Super Mario Odyssey", 9.7),
            new Game(3, "Red Dead Redemption 2", 9.8)
    );


    @GetMapping("/api/games")
    public List<Game> getGames() {
        return games;
    }

    @GetMapping("/api/games/{id}")
    public Game getGameById(@PathVariable int id) {
        for (Game game : games) {
            if (game.getId() == id) {
                return game;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Game with id " + id + " does not exist");


    }

    @PostMapping("/api/reviews")
    public Review createReview(@RequestBody Review newReview) {

    if(newReview.getScore() < 1 || newReview.getScore() > 10) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Score must be between 1 and 10");
    }
    boolean gameExists = false;
    for(Game game : games) {
        if(game.getId() == newReview.getGameId()) {
            gameExists = true;
            break;
        }
    }
        if(!gameExists) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Game with id " + newReview.getGameId() + " does not exist");
        }
    for(Review review : reviews) {
        if(review.getAuthor().equals(newReview.getAuthor()) && review.getGameId() == newReview.getGameId()) {
            review.updateReview(newReview.getScore(), newReview.getComment());
            return review;
        }
    }




    newReview.setId(reviews.size() + 1);
    reviews.add(newReview);
        return newReview;
    }


    @GetMapping("/api/reviews")
    public List<Review> getReviews() {
        return reviews;
    }
    @GetMapping("/api/games/{id}/reviews")
    public List<Review> getReviewsByGameId(@PathVariable int id) {
        List<Review> matchingReviews = new ArrayList<>();
        for (Review review : reviews) {
            if (review.getGameId() == id) {
                matchingReviews.add(review);
            }
        }
        return matchingReviews;
    }

    @GetMapping("/api/reviews/{id}/average-score")
    public Map<String, Object> calculateAverageScore(@PathVariable int id) {
        Game game = getGameById(id);

        double totalScore = 0;
        int reviewCount = 0;
        for (Review review : reviews) {
            if (review.getGameId() == id) {
                totalScore += review.getScore();
                reviewCount++;
            }
        }

        double average = (reviewCount > 0) ? totalScore / reviewCount : 0;

        Map<String, Object> response = new HashMap<>();
        response.put("gameId", game.getId());
        response.put("gameName", game.getTitle());
        response.put("averageScore", average);
        response.put("reviewCount", reviewCount);
        return response;
    }

    @DeleteMapping("/api/reviews/{id}")
    public List<Review> deleteReview(@PathVariable int id){

        for(Review delete : reviews){
            if(delete.getId() == id) {
                reviews.remove(delete);
                System.out.println("Review removed completion!");
                return reviews;
            }

        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Review not found!");

    }



}
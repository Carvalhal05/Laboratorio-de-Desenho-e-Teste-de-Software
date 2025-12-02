package com.mlcsc2.snake.model.game;

public class Score {

    private int score;

    public Score(int score) {
        this.score = score;
    }

    public void increment(int value) {
        score += value;
    }

    public int getScore() {
        return score;
    }

    // Reseta o score
    public void reset() {score = 0;}
}
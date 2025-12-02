package com.mlcsc2.snake;

import com.mlcsc2.snake.model.game.Score;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ScoreTest {

    @Test
    public void Score(){
        Score score = new Score(9);
        assertEquals(9,score.getScore());
    }

    @Test
    public void Increment(){
        Score score = new Score(9);
        score.increment(5);
        assertEquals(14,score.getScore());
    }

    @Test
    public void ScoreGet(){
        Score score = new Score(7);
        assertEquals(7, score.getScore());
    }

    @Test
    public void ScoreReset(){
        Score score = new Score(5);
        score.reset();
        assertEquals(0, score.getScore());
    }
}

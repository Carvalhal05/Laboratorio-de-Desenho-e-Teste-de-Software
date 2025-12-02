package com.mlcsc2.snake.model.coins;

import com.mlcsc2.snake.model.game.Position;
import com.mlcsc2.snake.model.game.Snake;
import com.mlcsc2.snake.model.game.Score;

public class CoinPadrao extends Coin {

    public CoinPadrao(Position pos) {
        super(pos, "#FFFF00");
    }

    public void padrao(Snake snake, Score score) {
        System.out.println("PADRAO");
        snake.grow();
        score.increment(1);
    }
}
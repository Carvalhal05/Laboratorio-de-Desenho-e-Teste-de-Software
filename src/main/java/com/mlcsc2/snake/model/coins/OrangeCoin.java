package com.mlcsc2.snake.model.coins;

import com.mlcsc2.snake.model.game.Position;
import com.mlcsc2.snake.model.game.Snake;
import com.mlcsc2.snake.model.game.Score;

public class OrangeCoin extends Coin {

    public OrangeCoin(Position pos) {
        super(pos, "#FF7F00");
    }

    public void dobro(Snake snake, Score score) {
        System.out.println("DOBRO");
        snake.grow();
        snake.grow();
        score.increment(1);
    }
}
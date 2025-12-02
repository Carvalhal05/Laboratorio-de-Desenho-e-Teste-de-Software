package com.mlcsc2.snake.model.coins;

import com.mlcsc2.snake.model.game.Position;
import com.mlcsc2.snake.model.game.Snake;
import com.mlcsc2.snake.states.GameState;

public class GreenCoin extends Coin {

    public GreenCoin(Position pos) {
        super(pos, "#00FF00");
    }

    public void diminui(Snake snake, GameState gameState) {
        System.out.println("DIMINUI");
        snake.decrease(gameState);
    }
}
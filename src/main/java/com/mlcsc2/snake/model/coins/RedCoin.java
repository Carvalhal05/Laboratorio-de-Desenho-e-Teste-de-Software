package com.mlcsc2.snake.model.coins;

import com.mlcsc2.snake.model.game.Position;
import com.mlcsc2.snake.states.GameState;

public class RedCoin extends Coin {

    public RedCoin(Position pos) {
        super(pos, "#FF0000");
    }

    public void acaba(GameState gameState) {
        System.out.println("GAME OVER");
        gameState.setRunning(false);
    }
}
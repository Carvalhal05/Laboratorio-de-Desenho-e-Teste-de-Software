package com.mlcsc2.snake.model.coins;

import com.mlcsc2.snake.model.game.Position;
import com.mlcsc2.snake.states.GameState;

public class PurpleCoin extends Coin {

    public PurpleCoin(Position pos) {
        super(pos, "#6B238E");
    }

    public void acelera(GameState gameState) {
        System.out.println("ACELERA");
        gameState.setGameSpeed(Math.max(50, gameState.getGameSpeed() - 50));
    }
}
package com.mlcsc2.snake.model.coins;

import com.mlcsc2.snake.model.game.Position;
import com.mlcsc2.snake.states.GameState;

public class BlueCoin extends Coin {

    public BlueCoin(Position pos) {
        super(pos, "#0000FF");
    }

    public void desacelera(GameState gameState) {
        System.out.println("DESACELERA");
        gameState.setGameSpeed(Math.max(200, gameState.getGameSpeed() + 50));
    }
}
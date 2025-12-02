package com.mlcsc2.snake.difficulties;

import com.mlcsc2.snake.model.coins.CoinManager;
import com.mlcsc2.snake.states.GameState;

public class Hard implements Difficulty {

    @Override
    public void setup(GameState gameState, CoinManager coinManager) {
        coinManager.creatingCoins(5);
        coinManager.creatingRedCoins(10);
        gameState.setGameSpeed(100);
    }

}
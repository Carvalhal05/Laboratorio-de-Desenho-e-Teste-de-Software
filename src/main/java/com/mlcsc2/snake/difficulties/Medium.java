package com.mlcsc2.snake.difficulties;

import com.mlcsc2.snake.model.coins.CoinManager;
import com.mlcsc2.snake.states.GameState;

public class Medium implements Difficulty {

    @Override
    public void setup(GameState gameState, CoinManager coinManager) {
        coinManager.creatingCoins(10);
        coinManager.creatingRedCoins(5);
        gameState.setGameSpeed(150);
    }

}
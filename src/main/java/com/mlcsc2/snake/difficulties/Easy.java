package com.mlcsc2.snake.difficulties;

import com.mlcsc2.snake.model.coins.CoinManager;
import com.mlcsc2.snake.states.GameState;

public class Easy implements Difficulty {

    @Override
    public void setup(GameState gameState, CoinManager coinManager) {
        coinManager.creatingCoins(8);
        coinManager.creatingRedCoins(2);
        gameState.setGameSpeed(250);
    }

}
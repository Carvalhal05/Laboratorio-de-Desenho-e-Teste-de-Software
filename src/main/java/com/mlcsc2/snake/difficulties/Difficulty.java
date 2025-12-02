package com.mlcsc2.snake.difficulties;

import com.mlcsc2.snake.model.coins.CoinManager;
import com.mlcsc2.snake.states.GameState;

public interface Difficulty {

    void setup(GameState gameState, CoinManager coinManager);

}
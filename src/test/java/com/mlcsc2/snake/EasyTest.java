package com.mlcsc2.snake;

import com.mlcsc2.snake.model.coins.CoinManager;
import com.mlcsc2.snake.difficulties.Easy;
import com.mlcsc2.snake.states.GameState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class EasyTest {

    private Easy easyDifficulty;
    private GameState gameState;
    private CoinManager coinManager;

    @BeforeEach
    public void setUp() {
        easyDifficulty = new Easy();
        gameState = mock(GameState.class);
        coinManager = mock(CoinManager.class);
    }

    @Test
    public void testSetup() {
        easyDifficulty.setup(gameState, coinManager);

        verify(coinManager, times(1)).creatingCoins(8);

        verify(coinManager, times(1)).creatingRedCoins(2);

        verify(gameState, times(1)).setGameSpeed(250);
    }
}

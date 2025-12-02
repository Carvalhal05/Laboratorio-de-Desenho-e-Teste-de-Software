package com.mlcsc2.snake;

import com.mlcsc2.snake.model.coins.CoinManager;
import com.mlcsc2.snake.difficulties.Hard;
import com.mlcsc2.snake.states.GameState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class HardTest {

    private Hard hardDifficulty;
    private GameState gameState;
    private CoinManager coinManager;

    @BeforeEach
    public void setUp() {
        hardDifficulty = new Hard();
        gameState = mock(GameState.class);
        coinManager = mock(CoinManager.class);
    }

    @Test
    public void testSetup() {
        hardDifficulty.setup(gameState, coinManager);

        verify(coinManager, times(1)).creatingCoins(5);

        verify(coinManager, times(1)).creatingRedCoins(10);

        verify(gameState, times(1)).setGameSpeed(100);
    }
}

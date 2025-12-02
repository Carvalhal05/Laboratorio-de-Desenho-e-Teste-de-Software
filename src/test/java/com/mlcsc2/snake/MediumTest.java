package com.mlcsc2.snake;

import com.mlcsc2.snake.model.coins.CoinManager;
import com.mlcsc2.snake.difficulties.Medium;
import com.mlcsc2.snake.states.GameState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class MediumTest {

    private Medium mediumDifficulty;
    private GameState gameState;
    private CoinManager coinManager;

    @BeforeEach
    public void setUp() {
        mediumDifficulty = new Medium();
        gameState = mock(GameState.class);
        coinManager = mock(CoinManager.class);
    }

    @Test
    public void testSetup() {
        mediumDifficulty.setup(gameState, coinManager);

        verify(coinManager, times(1)).creatingCoins(10);

        verify(coinManager, times(1)).creatingRedCoins(5);

        verify(gameState, times(1)).setGameSpeed(150);
    }
}

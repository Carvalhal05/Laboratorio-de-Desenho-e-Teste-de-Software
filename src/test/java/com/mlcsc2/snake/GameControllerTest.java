package com.mlcsc2.snake;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.mlcsc2.snake.controller.GameController;
import com.mlcsc2.snake.states.GameState;
import com.mlcsc2.snake.model.game.Snake;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameControllerTest {

    private GameController gameController;
    private GameState gameState;
    private Snake snake;

    @BeforeEach
    void setUp() {
        gameState = mock(GameState.class);

        snake = mock(Snake.class);

        when(gameState.getSnake()).thenReturn(snake);
    }

    @Test
    void testHandleInputArrowUp() {
        KeyStroke keyStroke = new KeyStroke(KeyType.ArrowUp);

        gameController = new GameController(gameState);

        gameController.handleInput(keyStroke);

        verify(snake).changeDirection(0, -1);
    }

    @Test
    void testHandleInputArrowDown() {
        KeyStroke keyStroke = new KeyStroke(KeyType.ArrowDown);

        gameController = new GameController(gameState);

        gameController.handleInput(keyStroke);

        verify(snake).changeDirection(0, 1);
    }

    @Test
    void testHandleInputPause() {
        KeyStroke keyStroke = KeyStroke.fromString("P");
        gameController = new GameController(gameState);

        gameController.handleInput(keyStroke);

        verify(gameState).switchPause();
    }

    @Test
    void testHandleInputEscape() {
        KeyStroke keyStroke = new KeyStroke(KeyType.Escape);

        gameController = new GameController(gameState);


        gameController.handleInput(keyStroke);

        verify(gameState).setRunning(false);
    }

    @Test
    void testHandleInputNullKeyStroke() {
        gameController = new GameController(gameState);

        GameState result = gameController.handleInput(null);

        assertSame(gameState, result, "O estado do jogo não deve ser alterado com KeyStroke nulo");
    }
}

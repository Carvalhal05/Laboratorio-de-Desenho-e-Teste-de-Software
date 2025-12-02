package com.mlcsc2.snake;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.screen.Screen;
import com.mlcsc2.snake.model.game.Position;
import com.mlcsc2.snake.model.game.Snake;
import com.mlcsc2.snake.states.GameState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockitoAnnotations;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class SnakeTest {

    private Snake snake;
    private GameState gameState;

    @BeforeEach
    void setUp() {
        Position initialPosition = new Position(5, 5);
        snake = new Snake(initialPosition, 1, 0); // Inicia movendo-se para a direita
        gameState = new GameState();
        MockitoAnnotations.openMocks(this); // Inicializa mocks
    }

    @Test
    void testInitialPosition() {
        Position head = snake.getHead();
        assertEquals(5, head.getX());
        assertEquals(5, head.getY());
    }

    @Test
    void testMovement() {
        snake.updatePos();
        Position head = snake.getHead();
        assertEquals(6, head.getX());
        assertEquals(5, head.getY());
    }

    @Test
    void testGrowth() {
        int initialSize = snake.getBody().size();
        snake.grow();
        assertEquals(initialSize + 1, snake.getBody().size());

        Position tail = snake.getBody().get(snake.getBody().size() - 1);
        assertEquals(5, tail.getX());
        assertEquals(5, tail.getY());
    }


    @Test
    void testSelfCollision() throws IOException, InterruptedException {
        Screen screenMock = mock(Screen.class);

        TerminalSize terminalSizeMock = mock(TerminalSize.class);
        when(terminalSizeMock.getColumns()).thenReturn(80);
        when(terminalSizeMock.getRows()).thenReturn(24);

        when(screenMock.getTerminalSize()).thenReturn(terminalSizeMock);

        Gui gui = new Gui(screenMock);

        // Faz a cobra crescer
        snake.grow();
        snake.grow();
        snake.grow();
        snake.grow();

        // Move a cobra para formar um loop e colidir consigo mesma
        snake.updatePos();
        snake.changeDirection(0, -1); // move para cima
        snake.updatePos();
        snake.changeDirection(-1, 0); // move para a esquerda
        snake.updatePos();
        snake.changeDirection(0, 1); // move para baixo
        snake.updatePos();

        snake.checkCollision(gameState, gui);

        assertFalse(gameState.isRunning(), "O jogo deveria parar após a cobra colidir consigo mesma.");
    }


    @Test
    void testWallCollision() throws IOException, InterruptedException {
        Screen mockScreen = mock(Screen.class);

        TerminalSize terminalSizeMock = mock(TerminalSize.class);
        when(terminalSizeMock.getColumns()).thenReturn(10);
        when(terminalSizeMock.getRows()).thenReturn(10);

        when(mockScreen.getTerminalSize()).thenReturn(terminalSizeMock);

        Gui mockGui = new Gui(mockScreen);

        snake = new Snake(new Position(0, 0), -1, 0); // Movendo para fora do tabuleiro (colisão com a parede)
        snake.updatePos();

        snake.checkCollision(gameState, mockGui);

        assertFalse(gameState.isRunning(), "O jogo deve terminar em caso de colisão com a parede.");
    }

    @Test
    void testDirectionChange() {
        snake.changeDirection(0, 1); // Muda para baixo
        assertEquals(0, snake.getDx());
        assertEquals(1, snake.getDy());

        snake.changeDirection(0, 1);
        assertEquals(0, snake.getDx());
        assertEquals(1, snake.getDy());
    }

    @Test
    void testDecrease() {
        snake.grow();
        int initialSize = snake.getBody().size();
        snake.decrease(gameState);
        assertEquals(initialSize - 1, snake.getBody().size());
    }
}

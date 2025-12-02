package com.mlcsc2.snake.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.mlcsc2.snake.states.GameState;

public class GameController implements Controller<GameState> {

    private final GameState state;

    public GameController(GameState state) {
        this.state = state;
    }

    @Override
    public GameState handleInput(KeyStroke keyStroke) {
        if (keyStroke == null) return state;

        switch (keyStroke.getKeyType()) {
            case ArrowUp -> state.getSnake().changeDirection(0, -1);
            case ArrowDown -> state.getSnake().changeDirection(0, 1);
            case ArrowLeft -> state.getSnake().changeDirection(-1, 0);
            case ArrowRight -> state.getSnake().changeDirection(1, 0);
            case Escape -> state.setRunning(false);
            case Character -> {
                if (keyStroke.getCharacter() == 'p' || keyStroke.getCharacter() == 'P') {
                    state.switchPause();
                }
            }
        }
        return state;
    }
}
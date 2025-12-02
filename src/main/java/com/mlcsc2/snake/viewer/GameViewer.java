package com.mlcsc2.snake.viewer;

import com.mlcsc2.snake.model.coins.Coin;
import com.mlcsc2.snake.Gui;
import com.mlcsc2.snake.states.GameState;

import java.io.IOException;

public class GameViewer implements Viewer {

    private final SnakeViewer snakeViewer;
    private final ScoreViewer scoreViewer;
    private final GameState state;

    public GameViewer(GameState state) {
        this.state = state;
        this.snakeViewer = new SnakeViewer(state.getSnake());
        this.scoreViewer = new ScoreViewer(state.getScore());
    }

    @Override
    public void draw(Gui gui) throws IOException {
        snakeViewer.draw(gui);

        for (Coin coin : state.getCoins()) {
            CoinViewer coinViewer = new CoinViewer(coin);
            coinViewer.draw(gui);
        }

        scoreViewer.draw(gui);
    }
}
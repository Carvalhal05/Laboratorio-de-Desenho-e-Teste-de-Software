package com.mlcsc2.snake.viewer;
import com.googlecode.lanterna.TextColor;
import com.mlcsc2.snake.Gui;
import com.mlcsc2.snake.model.game.Position;
import com.mlcsc2.snake.model.game.Snake;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.io.IOException;

public class SnakeViewer extends ElementViewer {

    private Snake snake;

    public SnakeViewer(Snake snake) {
        this.snake = snake;
    }

    @Override
    public void draw(Gui gui) throws IOException {
        TextGraphics snakeDraw = gui.getTextGraphics();
        snakeDraw.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));

        for (Position segment : snake.getBody()) {
            snakeDraw.setCharacter(segment.getX(), segment.getY(), '█'); // Desenha cada segmento da cobra
        }
    }
}
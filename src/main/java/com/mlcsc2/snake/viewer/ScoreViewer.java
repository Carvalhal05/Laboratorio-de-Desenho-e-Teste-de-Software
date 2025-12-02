package com.mlcsc2.snake.viewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.mlcsc2.snake.Gui;
import com.mlcsc2.snake.model.game.Score;


import java.io.IOException;

public class ScoreViewer implements Viewer {

    private Score score;

    public ScoreViewer(Score score) {
        this.score = score;
    }

    @Override
    public void draw(Gui gui) throws IOException {
        TextGraphics scoreDraw = gui.getTextGraphics();
        scoreDraw.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        scoreDraw.putString(1, 0, "Score: " + score.getScore()); // Exibe no canto superior esquerdo
    }
}
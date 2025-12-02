package com.mlcsc2.snake.viewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.mlcsc2.snake.model.coins.Coin;
import com.mlcsc2.snake.Gui;

import java.io.IOException;

public class CoinViewer extends ElementViewer {

    private Coin coin;

    public CoinViewer(Coin coin) {
        this.coin = coin;
    }

    @Override
    public void draw(Gui gui) throws IOException {
        TextGraphics coinDraw = gui.getTextGraphics();
        coinDraw.setForegroundColor(TextColor.Factory.fromString(coin.getColor()));
        coinDraw.setCharacter(coin.getPos().getX(), coin.getPos().getY(), '●');
    }

}
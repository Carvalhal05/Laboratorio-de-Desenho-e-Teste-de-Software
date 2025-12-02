package com.mlcsc2.snake.model.coins;

import com.mlcsc2.snake.model.game.Element;
import com.mlcsc2.snake.model.game.Position;

public abstract class Coin extends Element {
    private Position pos;
    private String color;

    public Coin(Position pos, String color) {
        super(pos.getX(), pos.getY());
        this.pos = pos;
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {this.color = color;}

    public Position getPos() {
        return pos;
    }

    public void setPos(Position pos) {this.pos = pos;}
}
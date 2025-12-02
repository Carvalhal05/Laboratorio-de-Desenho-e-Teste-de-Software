package com.mlcsc2.snake;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;

public class Gui {

    private final Screen screen;

    public Gui(Screen screen) {
        this.screen = screen;
    }

    public Action getNextAction() throws IOException {
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke == null) return Action.NONE;

        switch (keyStroke.getKeyType()) {
            case ArrowUp:
                return Action.UP;
            case ArrowDown:
                return Action.DOWN;
            case Enter:
                return Action.SELECT;

            default:
                return Action.NONE;
        }
    }

    public Screen getScreen() {
        return screen;
    }

    public void close() throws IOException {
        screen.stopScreen();
    }
    public void open() throws IOException {
        screen.startScreen();
    }

    public TextGraphics getTextGraphics() {
        return screen.newTextGraphics();
    }
}
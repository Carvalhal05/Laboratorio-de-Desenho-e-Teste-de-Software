package com.mlcsc2.snake.viewer;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.mlcsc2.snake.Gui;

import java.io.IOException;

public class MessageViewer implements Viewer {

    private final String message;

    public MessageViewer(String message) {
        this.message = message;
    }

    @Override
    public void draw(Gui gui) throws IOException {
        gui.getScreen().clear();
        for (int i = 0; i < message.length(); i++) {
            gui.getScreen().setCharacter(
                    gui.getScreen().getTerminalSize().getColumns() / 2 - message.length() / 2 + i,
                    gui.getScreen().getTerminalSize().getRows() / 2,
                    new TextCharacter(message.charAt(i), TextColor.ANSI.RED, TextColor.ANSI.BLACK, SGR.BOLD)
            );
        }
        gui.getScreen().refresh();

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        gui.getScreen().clear();
        gui.getScreen().refresh();
    }
}
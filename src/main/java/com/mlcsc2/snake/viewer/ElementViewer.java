package com.mlcsc2.snake.viewer;

import com.mlcsc2.snake.Gui;

import java.io.IOException;

public abstract class ElementViewer implements Viewer {

    @Override
    public abstract void draw(Gui gui) throws IOException;

}
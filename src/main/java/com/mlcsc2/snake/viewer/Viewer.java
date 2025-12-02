package com.mlcsc2.snake.viewer;

import com.mlcsc2.snake.Gui;

import java.io.IOException;

public interface Viewer<T> {

    void draw(Gui gui) throws IOException;

}
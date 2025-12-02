package com.mlcsc2.snake.states;

import com.mlcsc2.snake.Game;
import com.mlcsc2.snake.Gui;
import com.mlcsc2.snake.controller.Controller;
import com.mlcsc2.snake.viewer.Viewer;

import java.io.IOException;

public interface State<T> {
    Controller<T> getController();
    Viewer<T> getViewer();
    T getModel();
    void step(Game game, Gui gui) throws IOException, InterruptedException;

}
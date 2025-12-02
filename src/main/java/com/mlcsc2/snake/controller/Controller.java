package com.mlcsc2.snake.controller;

import com.googlecode.lanterna.input.KeyStroke;

public interface Controller<T> {

    T handleInput(KeyStroke keyStroke); // Método para lidar com a entrada

}
package com.mlcsc2.snake.states;

import com.mlcsc2.snake.Gui;
import com.mlcsc2.snake.Menu;
import com.mlcsc2.snake.controller.MenuController;
import com.mlcsc2.snake.viewer.MenuViewer;

import java.io.IOException;

public class MenuState {

    private final Menu menu;
    private MenuController controller;
    private MenuViewer viewer;

    public MenuState() {
        this.menu = new Menu();
        this.controller = new MenuController(menu);
        this.viewer = new MenuViewer(menu);
    }

    public void setController(MenuController controller) {
        this.controller = controller;
    }

    public void setViewer(MenuViewer viewer) {
        this.viewer = viewer;
    }

    public Menu getMenu() {
        return menu;
    }

    public boolean step(Gui gui) throws IOException {
        boolean exit = controller.handleInput(gui);
        viewer.draw(gui);
        return exit;
    }
}
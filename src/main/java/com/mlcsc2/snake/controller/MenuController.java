package com.mlcsc2.snake.controller;

import com.mlcsc2.snake.*;
import com.mlcsc2.snake.viewer.MenuViewer;

import java.io.IOException;

public class MenuController {

    private Menu menu;

    public MenuController(Menu menu) {
        this.menu = menu;
    }

    MenuViewer menuViewer = new MenuViewer(menu);

    public boolean handleInput(Gui gui) throws IOException {
        Action action = gui.getNextAction();
        switch (action) {
            case UP:
                SoundPlayer.playSound("/sounds/select.wav");
                menu.previousEntry();
                break;
            case DOWN:
                SoundPlayer.playSound("/sounds/select.wav");
                menu.nextEntry();
                break;
            case SELECT:
                if ("Sair".equals(menu.getCurrentEntry())) {
                    return true;
                }else if ("Jogar".equals(menu.getCurrentEntry())) {
                    return true;
                }else if ("Info".equals(menu.getCurrentEntry())) {
                    menuViewer.showInfo(gui); // Exibe a tela de informações
                    return false;
                }
                break;
            default:
                break;
        }
        return false;
    }
}
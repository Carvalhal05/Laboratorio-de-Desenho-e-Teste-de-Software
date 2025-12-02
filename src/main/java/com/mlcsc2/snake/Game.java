package com.mlcsc2.snake;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.mlcsc2.snake.controller.GameController;
import com.mlcsc2.snake.difficulties.Easy;
import com.mlcsc2.snake.states.MenuState;
import com.mlcsc2.snake.viewer.GameViewer;
import com.mlcsc2.snake.states.GameState;

import java.io.IOException;

public class Game {
    private static final int BOARD_WIDTH = 50;
    private static final int BOARD_HEIGHT = 20;
    Screen screen;

    public static int getBoardWidth() {
        return BOARD_WIDTH;
    }

    public static int getBoardHeight() {
        return BOARD_HEIGHT;
    }

    // comentário desnecessário
    public void start() throws IOException, InterruptedException {
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory().setInitialTerminalSize(new TerminalSize(BOARD_WIDTH, BOARD_HEIGHT));
        screen = terminalFactory.createScreen();
        screen.startScreen();
        screen.setCursorPosition(null);

        Gui gui = new Gui(screen);

        SoundPlayer.playSound("/sounds/menu.wav");

        MenuState menuState = new MenuState();
        boolean exit = false;

        while (!exit) {
            exit = menuState.step(gui);
            screen.clear();
            resetGame(gui);
        }

        String selectedOption = menuState.getMenu().getCurrentEntry();
        if ("Jogar".equals(selectedOption)) {
            SoundPlayer.stopAllSounds();
            startGame(gui);
        } else if ("Sair".equals(selectedOption)) {
            completeExit();
        }

    }

    private void startGame(Gui gui) throws IOException, InterruptedException {
        GameState state = new GameState();
        GameController controller = new GameController(state);
        GameViewer viewer = new GameViewer(state);

        state.setCurrentLevel(new Easy());
        state.displayMessage("INICIANDO NÍVEL FÁCIL",gui);

        // Loop do jogo
        while (state.isRunning()) {
            screen.clear();
            viewer.draw(gui);
            for (int i = 0; i < 5; i++) { // reconhece 5 inputs por frame
                KeyStroke keyStroke = screen.pollInput();
                if (keyStroke != null) {
                    controller.handleInput(keyStroke);

                }
            }
            state.step(this, gui);
            screen.refresh();

            try {
                Thread.sleep(state.getGameSpeed());  // Controle de velocidade do jogo
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        screen.clear();
        resetGame(gui);
    }

    public void resetGame(Gui gui) throws IOException, InterruptedException {
        MenuState menuState = new MenuState();
        boolean exit = false;
        SoundPlayer.stopAllSounds();
        SoundPlayer.playSound("/sounds/menu.wav");
        while (!exit) {
            exit = menuState.step(gui);
        }
        String selectedOption = menuState.getMenu().getCurrentEntry();
        if ("Jogar".equals(selectedOption)) {
            SoundPlayer.stopAllSounds();
            startGame(gui); // Reinicia o jogo
        } else if ("Sair".equals(selectedOption)) {
            completeExit();
        }
    }

    public void completeExit() {
        try {
            SoundPlayer.stopAllSounds();
            Thread.sleep(100);
            if (screen != null) {
                screen.stopScreen();
            }
            System.exit(0);

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            System.exit(1);
        }
    }
}
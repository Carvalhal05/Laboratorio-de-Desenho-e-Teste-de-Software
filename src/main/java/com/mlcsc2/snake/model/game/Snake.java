package com.mlcsc2.snake.model.game;

import com.mlcsc2.snake.Game;
import com.mlcsc2.snake.Gui;
import com.mlcsc2.snake.SoundPlayer;
import com.mlcsc2.snake.states.GameState;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Snake extends Element {

    private List<Position> body;
    private int dx;
    private int dy;

    public Snake(Position initialPos, int dx, int dy) {
        super(initialPos.getX(), initialPos.getY());
        this.body = new ArrayList<>();
        this.body.add(initialPos); // Inicializa com a cabeça
        this.dx = dx;
        this.dy = dy;
    }

    public Position getHead() {
        return body.get(0);
    }

    public int getDx() {
        return dx;
    }
    public void setDx(int dx) {
        this.dx = dx;
    }

    public int getDy() {
        return dy;
    }
    public void setDy(int dy) {
        this.dy = dy;
    }

    public  List<Position> getBody() {
        return body;
    }

    public void updatePos() {
        Position newHead = new Position(getHead().getX() + dx, getHead().getY() + dy);
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, body.get(i - 1));
        }
        body.set(0, newHead);
    }

    public void checkCollision(GameState gameState, Gui gui) throws IOException, InterruptedException {
        Position head = getHead();
        if (head.getX() < 0 || head.getX() >= Game.getBoardWidth() || head.getY() < 0 || head.getY() >= Game.getBoardHeight()) {
            try {
                gui.getScreen().refresh();
                Thread.sleep(50);

                System.out.println("COLISAO PAREDE");
                SoundPlayer.playSound("/sounds/GameOver.wav");
                gameState.setRunning(false);
                gameState.displayMessage("GAME OVER", gui);
                return;
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
            return;
        }
        if (body.size() > 3) {
            for (int i = 4; i < body.size(); i++) {
                if (head.equals(body.get(i))) {
                    try {
                        gui.getScreen().refresh();
                        Thread.sleep(50);

                        System.out.println("COLISAO CORPO");
                        SoundPlayer.playSound("/sounds/GameOver.wav");
                        gameState.setRunning(false);
                        gameState.displayMessage("GAME OVER", gui);
                        return;
                    } catch (IOException | InterruptedException e) {
                        e.printStackTrace();
                    }
                    return;
                }
            }
        }
    }

    public void changeDirection(int newDx, int newDy) {
        if (!((newDx != 0 && newDx == -this.dx) || (newDy != 0 && newDy == -this.dy))) {
            this.dx = newDx;
            this.dy = newDy;
        }
    }

    public void grow() {
        Position tail = body.get(body.size() - 1);
        body.add(new Position(tail.getX(), tail.getY()));
    }
    public void decrease(GameState gameState) {
        if (body.size() > 1) {
            body.remove(body.size() - 1); // Remove o segmento da cauda
        } else {
            gameState.setRunning(false);
        }
    }


}
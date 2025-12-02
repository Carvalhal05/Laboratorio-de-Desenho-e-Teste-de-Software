package com.mlcsc2.snake.states;

import com.mlcsc2.snake.*;
import com.mlcsc2.snake.controller.Controller;
import com.mlcsc2.snake.controller.GameController;
import com.mlcsc2.snake.model.coins.CoinManager;
import com.mlcsc2.snake.difficulties.Difficulty;
import com.mlcsc2.snake.difficulties.Easy;
import com.mlcsc2.snake.difficulties.Hard;
import com.mlcsc2.snake.difficulties.Medium;
import com.mlcsc2.snake.model.coins.*;
import com.mlcsc2.snake.model.game.Position;
import com.mlcsc2.snake.model.game.Score;
import com.mlcsc2.snake.model.game.Snake;
import com.mlcsc2.snake.viewer.GameViewer;
import com.mlcsc2.snake.viewer.MessageViewer;
import com.mlcsc2.snake.viewer.Viewer;

import java.io.IOException;
import java.util.List;

public class GameState implements State<GameState> {

    private Snake snake;
    private CoinManager coinManager;
    private final Score score;
    private Difficulty currentLevel;

    private int gameSpeed = 250;
    private boolean running = true;
    private boolean paused = false;

    public GameState() {
        this.snake = new Snake(new Position(Game.getBoardWidth() / 2, Game.getBoardHeight() / 2), 0, 0);
        this.coinManager = new CoinManager(Game.getBoardWidth(), Game.getBoardHeight(), snake);
        this.score = new Score(0);
    }

    public Snake getSnake() {
        return snake;
    }

    public List<Coin> getCoins() {
        return coinManager.getCoins();
    }

    public Score getScore() {
        return score;
    }

    public void setCurrentLevel(Difficulty level) {
        this.currentLevel = level;
        level.setup(this, coinManager); // Configura o novo nível
    }

    public int getGameSpeed() {
        return gameSpeed;
    }

    public void setGameSpeed(int speed) {
        this.gameSpeed = Math.max(50, speed);
    }

    public boolean isRunning() {
        return running;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    public void switchPause() {
        this.paused = !paused;
    }


    @Override
    public Controller<GameState> getController() {
        return new GameController(this);
    }

    @Override
    public Viewer<GameState> getViewer() {
        return new GameViewer(this);
    }

    @Override
    public GameState getModel() {
        return this;
    }

    @Override
    public void step(Game game, Gui gui) throws IOException, InterruptedException {
        if (!paused) {
            if (currentLevel == null) {
                setCurrentLevel(new Easy());
            } else {
                if (checkCoinCollisions(gui)) {
                    checkDifficultyLevels(gui);
                }
                snake.updatePos();
                snake.checkCollision(this, gui);
            }
        }
    }

    private boolean checkCoinCollisions(Gui gui) throws IOException, InterruptedException {
        Coin coin = coinManager.getCoin(snake.getHead());
        if (coin != null) {
            gui.getScreen().refresh();
            Thread.sleep(50);

            if (coin instanceof CoinPadrao) {
                SoundPlayer.playSound("/sounds/coin.wav");
                ((CoinPadrao) coin).padrao(snake, score);
            } else if (coin instanceof OrangeCoin) {
                SoundPlayer.playSound("/sounds/coin.wav");
                ((OrangeCoin) coin).dobro(snake, score);
            } else if (coin instanceof GreenCoin) {
                if (snake.getBody().size() == 1) {
                    SoundPlayer.playSound("/sounds/GameOver.wav");
                    ((GreenCoin) coin).diminui(snake, this);
                    displayMessage("GAME OVER", gui);
                } else {
                    SoundPlayer.playSound("/sounds/coin.wav");
                    ((GreenCoin) coin).diminui(snake, this);
                }
            } else if (coin instanceof BlueCoin) {
                SoundPlayer.playSound("/sounds/coin.wav");
                ((BlueCoin) coin).desacelera(this);
            } else if (coin instanceof PurpleCoin) {
                SoundPlayer.playSound("/sounds/coin.wav");
                ((PurpleCoin) coin).acelera(this);
            } else if (coin instanceof RedCoin) {
                ((RedCoin) coin).acaba(this);
                SoundPlayer.playSound("/sounds/GameOver.wav");
                displayMessage("GAME OVER", gui);
                running = false;
                return false;
            }

            coinManager.removeCoin(coin);
            coinManager.creatingCoins(1);
            return true;
        }
        return false;
    }

    public void displayMessage(String message, Gui gui) {
        try {
            gui.getScreen().refresh();
            Thread.sleep(100);

            System.out.println(message);
            MessageViewer messageViewer = new MessageViewer(message);
            messageViewer.draw(gui);
            Thread.sleep(1500);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void checkDifficultyLevels(Gui gui) {
        if (currentLevel instanceof Easy && score.getScore() == 10) {
            setCurrentLevel(new Medium());
            displayMessage("NÍVEL FÁCIL CONCLUÍDO", gui);
            displayMessage("INICIANDO NÍVEL MÉDIO", gui);
        } else if (currentLevel instanceof Medium && score.getScore() == 20) {
            setCurrentLevel(new Hard());
            displayMessage("NÍVEL MÉDIO CONCLUÍDO", gui);
            displayMessage("INICIANDO NÍVEL DIFÍCIL", gui);
        } else if (currentLevel instanceof Hard && score.getScore() == 35) {
            setRunning(false);
            SoundPlayer.playSound("/sounds/win.wav");
            displayMessage("WIN!", gui);
        }
    }
}
package com.mlcsc2.snake.model.coins;

import com.mlcsc2.snake.model.game.Position;
import com.mlcsc2.snake.model.game.Snake;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CoinManager {
    private final List<Coin> coins = new ArrayList<>();
    private final int boardWidth;
    private final int boardHeight;
    private Snake snake;

    public CoinManager(int boardWidth, int boardHeight,Snake snake) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        this.snake = snake;
    }

    public List<Coin> getCoins() {
        return coins;
    }

    public void creatingCoins(int number) {
        String[] colors = {"Padrao", "Purple", "Orange", "Green", "Blue"};
        Random random = new Random();
        for (int i = 0; i < number; i++) {
            String randomColor = colors[random.nextInt(colors.length)];
            Position posCoin;

            // Para evitar que a coin seja criada em cima da snake
            do {
                //System.out.println("POSICAO OCUPADA");
                posCoin = new Position(random.nextInt(boardWidth - 2) + 1, random.nextInt(boardHeight - 2) + 1);
            } while (isPositionOccupied(posCoin));

            switch (randomColor) {
                case "Padrao" -> coins.add(new CoinPadrao(posCoin));
                case "Purple" -> coins.add(new PurpleCoin(posCoin));
                case "Orange" -> coins.add(new OrangeCoin(posCoin));
                case "Green" -> coins.add(new GreenCoin(posCoin));
                case "Blue" -> coins.add(new BlueCoin(posCoin));
            }
        }
    }

    public void creatingRedCoins(int number) {
        Random random = new Random();
        for (int i = 0; i < number; i++) {

            Position posCoin;
            do {
                posCoin = new Position(random.nextInt(boardWidth - 2) + 1, random.nextInt(boardHeight - 2) + 1);
            } while (isPositionOccupied(posCoin));
            coins.add(new RedCoin(posCoin));
        }
    }

    public boolean isPositionOccupied(Position pos) {
        List<Position> snakeBody = snake.getBody();

        for (Coin coin : coins) {
            if (coin.getPosition().equals(pos)) {
                System.out.println("POSICAO OCUPADA"); //MOEDA
                return true;
            }
        }

        for (Position snakeSegment : snake.getBody()) {
            if (snakeSegment.equals(pos)) {
                System.out.println("POSICAO OCUPADA"); //COBRA
                return true;
            }
        }
        return false;

    }

    public Coin getCoin(Position pos) {
        for (Coin coin : coins) {
            if (coin.getPosition().equals(pos)) {
                return coin;
            }
        }
        return null;
    }

    public void removeCoin(Coin coin) {
        coins.remove(coin);
    }
}
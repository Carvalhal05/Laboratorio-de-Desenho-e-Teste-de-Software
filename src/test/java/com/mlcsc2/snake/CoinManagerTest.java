package com.mlcsc2.snake;

import com.mlcsc2.snake.model.coins.BlueCoin;
import com.mlcsc2.snake.model.coins.Coin;
import com.mlcsc2.snake.model.coins.CoinManager;
import com.mlcsc2.snake.model.game.Position;
import com.mlcsc2.snake.model.game.Snake;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CoinManagerTest {
    private Snake snake;
    private CoinManager coinManager;
    private List<Coin> coins;

    @Test
    public void AddCoins(){
        coinManager = mock(CoinManager.class);
        Coin coin1 = mock(Coin.class);
        Coin coin2 = mock(Coin.class);
        List<Coin> mockCL = List.of(coin1, coin2);
        when(coinManager.getCoins()).thenReturn(mockCL);
        List<Coin> actualCoins = coinManager.getCoins();
        assertEquals(mockCL, actualCoins);
        verify(coinManager, times(1)).getCoins();
    }

    @Test
    public void testCreatingCoins() {
        int numberOfCoins = 5;
        CoinManager coinM = mock(CoinManager.class);
        List<Coin> mockCoinsList = Mockito.mock(List.class);//lista de coins (mock)
        coinM.creatingCoins(numberOfCoins); //chama o metodo em game
        when(mockCoinsList.size()).thenReturn(numberOfCoins);
        when(coinM.getCoins()).thenReturn(mockCoinsList);
        assertEquals(numberOfCoins, coinM.getCoins().size());//numéro de moedas criadas
        verify(coinM).creatingCoins(numberOfCoins);
    }

    @Test
    public void testCreatingRedCoins() {
        Snake mockS = mock(Snake.class);
        when(mockS.getBody()).thenReturn(new ArrayList<>());
        CoinManager coinManager = new CoinManager(10, 10, mockS);
        int numberOfCoins = 7;
        coinManager.creatingRedCoins(numberOfCoins);
        assertEquals(numberOfCoins, coinManager.getCoins().size());
    }

    @Test
    public void TestCoinSnakeBody(){
        Coin mockC = mock(Coin.class);
        Snake mockS = mock(Snake.class);
        CoinManager coinManager = new CoinManager(25,25,mockS);
        Position coinposition = new Position(7,7);
        Position snakeposition = new Position(7,7);
        List<Coin> coins = new ArrayList<>();
        coins.add(mockC);
        List<Position> body = new ArrayList<>(); //snakebody
        body.add(snakeposition);
        when(mockC.getPosition()).thenReturn(coinposition); // Coin is at position (7, 7)
        when(mockS.getBody()).thenReturn(body);
        boolean result = coinManager.isPositionOccupied(snakeposition);
        assertTrue(result);
    }

    @Test
    public void TestGetCoins(){
        CoinManager coinManager = new CoinManager(30,30,snake);
        Position position = new Position(3,5);
        Coin coin = new BlueCoin(position);
        coinManager.getCoins().add(coin);
        assertEquals(coin, coinManager.getCoin(position));
    }

}

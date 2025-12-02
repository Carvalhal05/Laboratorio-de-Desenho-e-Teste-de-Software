package com.mlcsc2.snake;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import com.mlcsc2.snake.model.coins.*;
import com.mlcsc2.snake.model.game.Position;
import com.mlcsc2.snake.model.game.Score;
import com.mlcsc2.snake.model.game.Snake;
import com.mlcsc2.snake.states.GameState;
import com.mlcsc2.snake.viewer.CoinViewer;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.*;

public class CoinTest {

    @Test
    public void getSetColorTest(){
        Position position = new Position(5,5);
        Coin coin = new Coin(position,"#FFFFFF"){};
        assertEquals("#FFFFFF",coin.getColor()); //Branca
        coin.setColor("#00FF00");
        assertEquals("#00FF00",coin.getColor()); //Verde
    }

    @Test
    public void getSetColorPos() {
        Position position = new Position(7,7);
        Position newPosition = new Position(10, 10);
        Coin coin = new Coin(position,"#FF7F00"){};//laranja
        assertEquals(position, coin.getPos());//Posição
        coin.setPos(newPosition);
        assertEquals(newPosition, coin.getPos());//Nova Posição
    }

    @Test//AQUI
    public void drawTest() {
        TextGraphics screenMock = mock(TextGraphics.class);
        Gui mockGUI = mock(Gui.class);
        when(mockGUI.getTextGraphics()).thenReturn(screenMock);
        Position position = new Position(6, 9);
        Coin coin = new Coin(position, "#6B238E") {};//roxa
        CoinViewer coinViewer = new CoinViewer(coin);
        try {
            coinViewer.draw(mockGUI);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        verify(screenMock).setForegroundColor(TextColor.Factory.fromString("#6B238E"));
        verify(screenMock).setCharacter(6, 9, '●');
    }

    @Test
    public void BlueCoinColor(){
        Position position = new Position(7,7);
        BlueCoin blue = new BlueCoin(position);
        assertEquals("#0000FF", blue.getColor());//Verifica a cor
        assertEquals(position, blue.getPos());//Verifica a posição

    }

    @Test
    public void BlueDesacelera() {
        GameState mockGame = mock(GameState.class);
        when(mockGame.getGameSpeed()).thenReturn(250);
        BlueCoin blue = new BlueCoin(new Position(5, 5));
        blue.desacelera(mockGame);
        verify(mockGame).setGameSpeed(300);
    }

    @Test
    public void PadraoCoinColor(){
        Position position = new Position(6,9);
        CoinPadrao padrao = new CoinPadrao(position);
        assertEquals("#FFFF00", padrao.getColor());//Verifica a cor
        assertEquals(position, padrao.getPos());//Verifica a posição

    }

    @Test
    public void PadraoGrowScore(){
        Snake mockS = mock(Snake.class);
        Score mockSc = mock(Score.class);
        Position position = new Position(9,1);
        CoinPadrao padrao = new CoinPadrao(position);
        padrao.padrao(mockS,mockSc);
        verify(mockS,times(1)).grow(); //verifica se a cobra cresceu.
        verify(mockSc,times(1)).increment(1); //verifica se o score aumentou 1.
        //times(1) -> verifica se o respectivo métofo foi chamado uma só vez
    }

    @Test
    public void GreenCoinColor(){
        Position position = new Position(1,1);
        GreenCoin green = new GreenCoin(position);
        assertEquals("#00FF00", green.getColor());//Verifica a cor
        assertEquals(position, green.getPos());//Verifica a posição
    }

    @Test
    public void GreenDiminui(){
        Snake mockS = mock(Snake.class);
        GameState mockGS = mock(GameState.class);
        Position position = new Position(6,4);
        GreenCoin green = new GreenCoin(position);
        green.diminui(mockS,mockGS);
        verify(mockS,times(1)).decrease(mockGS); //verifica se a cobra decresceu.
    }

    @Test
    public void OrangeCoinColor(){
        Position position = new Position(1,2);
        OrangeCoin orange = new OrangeCoin(position);
        assertEquals("#FF7F00", orange.getColor());//Verifica a cor
        assertEquals(position, orange.getPos());//Verifica a posição
    }

    @Test
    public void OrangeDobro(){
        Snake mockS = mock(Snake.class);
        Score mockSc = mock(Score.class);
        Position position = new Position(9,1);
        OrangeCoin orange = new OrangeCoin(position);
        orange.dobro(mockS,mockSc);
        verify(mockS,times(2)).grow(); //verifica se a cobra cresceu.
        verify(mockSc,times(1)).increment(1); //verifica se o score aumentou 1.
    }

    @Test
    public void PurpleColor(){
        Position position = new Position(3,6);
        PurpleCoin purple = new PurpleCoin(position);
        assertEquals("#6B238E", purple.getColor());//Verifica a cor
        assertEquals(position, purple.getPos());//Verifica a posição
    }

    @Test
    public void PurpleAcelera(){
        GameState mockG = mock(GameState.class);
        when(mockG.getGameSpeed()).thenReturn(50);
        PurpleCoin purple = new PurpleCoin(new Position(4, 4));
        purple.acelera(mockG);
        verify(mockG).setGameSpeed(50);
        verify(mockG, times(1)).getGameSpeed();
    }

    @Test
    public void RedColor(){
        Position position = new Position(3,6);
        RedCoin red = new RedCoin(position);
        assertEquals("#FF0000", red.getColor());//Verifica a cor
        assertEquals(position, red.getPos());//Verifica a posição
    }

    @Test
    public void RedAcaba(){
        Position position = new Position(5,4);
        RedCoin red = new RedCoin(position);
        GameState gameState = new GameState();
        gameState.setRunning(true);
        red.acaba(gameState);
        assertFalse(gameState.isRunning());
    }

    @Test
    public void testCreatingCoins(){
        Snake mockS = mock(Snake.class);
        when(mockS.getBody()).thenReturn(new ArrayList<>());
        int numberOfCoins = 7;
        CoinManager coinManager = new CoinManager(50,20,mockS){
            public boolean isPositionOccupied(Position pos) {
                return false;
            }
        };
        coinManager.creatingCoins(numberOfCoins);
        assertEquals(numberOfCoins,coinManager.getCoins().size());
    }
}

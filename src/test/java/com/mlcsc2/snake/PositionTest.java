package com.mlcsc2.snake;

import com.mlcsc2.snake.model.game.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PositionTest {

    @Test
    public void PositionGetX(){
        Position position = new Position(1, 8){};
        assertEquals(1, position.getX());
    }

    @Test
    public void PositionSetX(){
        Position position = new Position(8, 8){};
        position.setX(3);
        assertEquals(3, position.getX());
    }

    @Test
    public void PositionGetY(){
        Position position = new Position(1, 96){};
        assertEquals(96, position.getY());
    }

    @Test
    public void PositionSetY(){
        Position position = new Position(8, 8){};
        position.setY(36);
        assertEquals(36, position.getY());
    }

    @Test
    public void Position() {
        Position position = new Position(7, 8){};
        assertEquals(7, position.getX());
        assertEquals(8, position.getY());
    }

    @Test
    public void Position2() {
        Position position = new Position(-4, 3){};
        assertEquals(-4, position.getX() );
        assertEquals(3, position.getY());
    }

    @Test
    public void Position3() {
        Position position = new Position(0, 0){};
        assertEquals(0, position.getX() );
        assertEquals(0, position.getY());
    }
}

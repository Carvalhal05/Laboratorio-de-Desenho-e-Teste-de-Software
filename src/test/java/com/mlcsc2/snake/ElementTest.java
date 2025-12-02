package com.mlcsc2.snake;

import com.mlcsc2.snake.model.game.Element;
import com.mlcsc2.snake.model.game.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ElementTest  {

    @Test
    public void Element() {
        Element element = new Element(2, 3){};
        assertEquals(2, element.getPosition().getX());
        assertEquals(3, element.getPosition().getY());
    }

    @Test
    public void Element2() {
        Element element = new Element(9, 584){};
        assertEquals(9, element.getPosition().getX());
        assertEquals(584, element.getPosition().getY());
    }

    @Test
    public void Element3() {
        Element element = new Element(-1, 0){};
        assertEquals(-1, element.getPosition().getX());
        assertEquals(0, element.getPosition().getY());
    }

    @Test
    public void ElementGet() {
        Element element = new Element(6, 4){};
        Position pos = element.getPosition();// Verifica se está na posição correta
        assertNotNull(pos);
        assertEquals(6, pos.getX());
        assertEquals(4, pos.getY());
    }

    @Test
    public void testSetPosition() {
        Element element = new Element(1, 2){};
        Position newPosition = new Position(6, 7);//Nova posição
        element.setPosition(newPosition);
        assertEquals(6, element.getPosition().getX());
        assertEquals(7, element.getPosition().getY());
        //Verifica se a posição mudou mesmo.
    }
}


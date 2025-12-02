package com.mlcsc2.snake;

import static org.mockito.Mockito.*;

import com.mlcsc2.snake.controller.MenuController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MenuControllerTest {

    private Menu menu;
    private Gui gui;
    private MenuController menuController;

    @BeforeEach
    void setUp() {
        menu = Mockito.mock(Menu.class);
        gui = Mockito.mock(Gui.class);
        menuController = new MenuController(menu);
    }

    @Test
    public void testHandleUpAction() throws IOException {
        when(menu.getCurrentEntry()).thenReturn("Jogar");

        when(gui.getNextAction()).thenReturn(Action.UP);

        boolean result = menuController.handleInput(gui);

        verify(menu).previousEntry();
        verify(gui, times(1)).getNextAction();
        assertFalse(result);
    }

    @Test
    public void testHandleDownAction() throws IOException {
        when(menu.getCurrentEntry()).thenReturn("Jogar");

        when(gui.getNextAction()).thenReturn(Action.DOWN);

        boolean result = menuController.handleInput(gui);

        verify(menu).nextEntry();
        verify(gui, times(1)).getNextAction();
        assertFalse(result);
    }

    @Test
    void testHandleInputSelectSair() throws IOException {
        when(menu.getCurrentEntry()).thenReturn("Sair");

        when(gui.getNextAction()).thenReturn(Action.SELECT);

        boolean result = menuController.handleInput(gui);

        assertTrue(result, "Resultado esperado deveria dar True");
    }
    @Test
    void testHandleInputSelectJogar() throws IOException {
        when(menu.getCurrentEntry()).thenReturn("Jogar");

        when(gui.getNextAction()).thenReturn(Action.SELECT);

        boolean result = menuController.handleInput(gui);

        assertTrue(result, "Resultado esperado deveria dar True");
    }




}

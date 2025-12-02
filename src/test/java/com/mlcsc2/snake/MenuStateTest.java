package com.mlcsc2.snake;

import com.mlcsc2.snake.controller.MenuController;
import com.mlcsc2.snake.states.MenuState;
import com.mlcsc2.snake.viewer.MenuViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.*;

public class MenuStateTest {

    private Menu menu;
    private MenuController controller;
    private MenuViewer viewer;
    private Gui gui;

    private MenuState menuState;

    @BeforeEach
    void setUp() {
        menu = Mockito.mock(Menu.class);
        controller = Mockito.mock(MenuController.class);
        viewer = Mockito.mock(MenuViewer.class);
        gui = Mockito.mock(Gui.class);

        menuState = new MenuState();
        menuState.setController(controller);
        menuState.setViewer(viewer);
    }

    @Test
    void testStepTrue() throws IOException {

        when(gui.getNextAction()).thenReturn(Action.DOWN);
        when(controller.handleInput(gui)).thenReturn(true);

        assertTrue(menuState.step(gui), "Resultado esperado deveria dar True");
        verify(controller).handleInput(gui);
        verify(viewer).draw(gui);
    }

    @Test
    void testStepFalse() throws IOException {

        when(gui.getNextAction()).thenReturn(Action.UP);
        when(controller.handleInput(gui)).thenReturn(false);

        assertFalse(menuState.step(gui), "Resultado esperado deveria dar False");
        verify(controller).handleInput(gui);
        verify(viewer).draw(gui);
    }

    @Test
    void testViewerDraw() throws IOException {

        when(controller.handleInput(gui)).thenReturn(false);
        menuState.step(gui);

        verify(viewer).draw(gui);

        when(controller.handleInput(gui)).thenReturn(true);
        menuState.step(gui);

        verify(viewer, times(2)).draw(gui);
    }
}

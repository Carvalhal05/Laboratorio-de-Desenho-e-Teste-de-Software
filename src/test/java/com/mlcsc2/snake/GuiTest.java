package com.mlcsc2.snake;

import com.googlecode.lanterna.graphics.TextGraphics;


import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class GuiTest {

    @Mock
    private Screen mockScreen;

    @Mock
    private KeyStroke mockKeyStroke;

    private Gui gui;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // Inicializa mocks
        gui = new Gui(mockScreen);
    }

    @Test
    @DisplayName("Testa a ação para a tecla ArrowUp")
    void testGetNextActionArrowUp() throws IOException {
        // Simula o pressionamento da tecla ArrowUp
        Mockito.when(mockScreen.pollInput()).thenReturn(mockKeyStroke);
        Mockito.when(mockKeyStroke.getKeyType()).thenReturn(KeyType.ArrowUp);

        Action action = gui.getNextAction();

        assertEquals(Action.UP, action, "Ação deveria ser 'UP' para a tecla ArrowUp.");
    }

    @Test
    @DisplayName("Testa a ação para a tecla ArrowDown")
    void testGetNextActionArrowDown() throws IOException {
        // Simula o pressionamento da tecla ArrowDown
        Mockito.when(mockScreen.pollInput()).thenReturn(mockKeyStroke);
        Mockito.when(mockKeyStroke.getKeyType()).thenReturn(KeyType.ArrowDown);

        Action action = gui.getNextAction();

        assertEquals(Action.DOWN, action, "Ação deveria ser 'DOWN' para a tecla ArrowDown.");
    }

    @Test
    @DisplayName("Testa a ação para a tecla Enter")
    void testGetNextActionEnter() throws IOException {
        // Simula o pressionamento da tecla Enter
        Mockito.when(mockScreen.pollInput()).thenReturn(mockKeyStroke);
        Mockito.when(mockKeyStroke.getKeyType()).thenReturn(KeyType.Enter);

        Action action = gui.getNextAction();

        assertEquals(Action.SELECT, action, "Ação deveria ser 'SELECT' para a tecla Enter.");
    }

    @Test
    @DisplayName("Testa a ação quando não há entrada de tecla")
    void testGetNextActionNone() throws IOException {
        // Simula a ausência de entrada (keyStroke == null)
        Mockito.when(mockScreen.pollInput()).thenReturn(null);

        Action action = gui.getNextAction();

        assertEquals(Action.NONE, action, "Ação deveria ser 'NONE' quando não há tecla pressionada.");
    }
    @Test
    @DisplayName("Testa o método getScreen()")
    void testGetScreen() {
        assertEquals(mockScreen, gui.getScreen(), "O método getScreen deve retornar o objeto screen correto.");
    }

    @Test
    @DisplayName("Testa o método close()")
    void testClose() throws IOException {
        gui.close();
        Mockito.verify(mockScreen).stopScreen();
    }

    @Test
    @DisplayName("Testa o método open()")
    void testOpen() throws IOException {
        gui.open();
        Mockito.verify(mockScreen).startScreen();
    }
    @Test
    @DisplayName("Testa o método getTextGraphics()")
    void testGetTextGraphics() {
        TextGraphics mockTextGraphics = Mockito.mock(TextGraphics.class);
        Mockito.when(mockScreen.newTextGraphics()).thenReturn(mockTextGraphics);

        assertNotNull(gui.getTextGraphics(), "getTextGraphics deveria retornar um TextGraphics.");
    }

}
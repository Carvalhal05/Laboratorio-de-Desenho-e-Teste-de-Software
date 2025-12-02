package com.mlcsc2.snake;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class MenuTest {

    private Menu menu;

    @BeforeEach
    public void setUp() {
        menu = new Menu();
    }

    @Test
    public void testNextEntry() {
        assertEquals("Jogar", menu.getCurrentEntry());

        // Move para a próxima entrada
        menu.nextEntry();
        assertEquals("Info", menu.getCurrentEntry());

        // Move para a próxima entrada novamente
        menu.nextEntry();
        assertEquals("Sair", menu.getCurrentEntry());

        // Move para a próxima entrada novamente (deve voltar para a primeira entrada)
        menu.nextEntry();
        assertEquals("Jogar", menu.getCurrentEntry());
    }

    @Test
    public void testPreviousEntry() {
        assertEquals("Jogar", menu.getCurrentEntry());

        // Move para a entrada anterior (deve voltar para a última entrada)
        menu.previousEntry();
        assertEquals("Sair", menu.getCurrentEntry());

        // Move para a entrada anterior novamente
        menu.previousEntry();
        assertEquals("Info", menu.getCurrentEntry());

        // Move para a entrada anterior novamente
        menu.previousEntry();
        assertEquals("Jogar", menu.getCurrentEntry());
    }

    @Test
    public void testGetCurrentEntry() {
        assertEquals("Jogar", menu.getCurrentEntry());

        // Muda a entrada atual e verifica o resultado
        menu.nextEntry();
        assertEquals("Info", menu.getCurrentEntry());

        menu.previousEntry();
        assertEquals("Jogar", menu.getCurrentEntry());
    }

    @Test
    public void testIsSelected() {
        assertTrue(menu.isSelected(0));  // "Jogar" deve estar selecionado
        assertFalse(menu.isSelected(1)); // "Info" não deve estar selecionado
        assertFalse(menu.isSelected(2)); // "Sair" não deve estar selecionado

        // Após chamar nextEntry, "Info" deve ser selecionado
        menu.nextEntry();
        assertFalse(menu.isSelected(0)); // "Jogar" não deve estar selecionado
        assertTrue(menu.isSelected(1));  // "Info" deve estar selecionado

        // Após chamar nextEntry, "Sair" deve ser selecionado
        menu.nextEntry();
        assertFalse(menu.isSelected(1)); // "Info" não deve estar selecionado
        assertTrue(menu.isSelected(2));  // "Sair" deve estar selecionado
    }

    @Test
    void testGetEntries() {
        List<String> expectedEntries = List.of("Jogar", "Info", "Sair");

        List<String> actualEntries = menu.getEntries();

        assertEquals(expectedEntries, actualEntries, "As entradas retornadas devem ser iguais as entradas esperadas");
    }
}

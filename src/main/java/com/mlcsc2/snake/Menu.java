package com.mlcsc2.snake;

import java.util.Arrays;
import java.util.List;

public class Menu {

    private final List<String> entries = Arrays.asList("Jogar", "Info", "Sair");
    private int currentEntry = 0;

    public Menu() {}

    public void nextEntry() {
        currentEntry = (currentEntry + 1) % entries.size();
    }

    public void previousEntry() {
        currentEntry = (currentEntry - 1 + entries.size()) % entries.size();
    }

    public String getCurrentEntry() {
        return entries.get(currentEntry);
    }

    public List<String> getEntries() {
        return entries;
    }

    public boolean isSelected(int index) {
        return currentEntry == index;
    }

}
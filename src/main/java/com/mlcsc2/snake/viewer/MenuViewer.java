package com.mlcsc2.snake.viewer;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.mlcsc2.snake.Gui;
import com.mlcsc2.snake.Menu;

import java.io.IOException;

public class MenuViewer implements Viewer {

    private final Menu menu;
    public MenuViewer(Menu menu) {
        this.menu = menu;
    }

    public void draw(Gui gui) throws IOException {
        TextGraphics graphics = gui.getScreen().newTextGraphics();
        int terminalWidth = gui.getScreen().getTerminalSize().getColumns();
        int startY = 3;  // Posição vertical para o título

        // Representação de "SNAKE" em ASCII art
        String[] asciiArt = {
                " ■■■■   ■     ■  ■■■■  ■     ■  ■■■■■■",
                "■       ■■    ■ ■    ■ ■    ■   ■",
                "■       ■ ■   ■ ■    ■ ■   ■    ■",
                " ■■■■   ■  ■  ■ ■■■■■■ ■■■■     ■■■■",
                "     ■  ■   ■ ■ ■    ■ ■   ■    ■",
                "     ■  ■    ■■ ■    ■ ■    ■   ■",
                " ■■■■   ■     ■ ■    ■ ■     ■  ■■■■■■"
        };

        // Centraliza a arte ASCII horizontalmente
        int artWidth = asciiArt[0].length();
        int startX = (terminalWidth - artWidth) / 2;

        // Desenha o ASCII art no terminal
        graphics.setForegroundColor(TextColor.ANSI.GREEN);
        graphics.enableModifiers(SGR.BOLD);
        for (int i = 0; i < asciiArt.length; i++) {
            graphics.putString(startX, startY + i, asciiArt[i]);
        }

        // Desenha as opções do menu
        startY += asciiArt.length + 2;  // Deixa um espaço após o título
        for (int i = 0; i < menu.getEntries().size(); i++) {
            String menuEntry = menu.getEntries().get(i);
            int entryX = Math.round((terminalWidth - menuEntry.length()) / 2.0f);; // Centraliza horizontalmente

            if (menu.isSelected(i)) {
                graphics.setForegroundColor(TextColor.ANSI.YELLOW);
            } else {
                graphics.setForegroundColor(TextColor.ANSI.WHITE);
            }
            graphics.putString(entryX, startY + i, menuEntry);
        }

        gui.getScreen().refresh();
    }

    public void showInfo(Gui gui) throws IOException {
        // Exibe as informações
        gui.getScreen().clear();
        TextGraphics graphics = gui.getScreen().newTextGraphics();

        TextColor[] colors = {
                TextColor.Factory.fromString("#FFFFFF"), TextColor.Factory.fromString("#FFFF00"), TextColor.Factory.fromString("#FF7F00"), TextColor.Factory.fromString("#00FF00"), // branco, amarelo, laranja, verde
                TextColor.Factory.fromString("#6B238E"), TextColor.Factory.fromString("#0000FF"), TextColor.Factory.fromString("#FF0000"), // roxo, azul, vermelho
                TextColor.Factory.fromString("#FFFFFF"), TextColor.Factory.fromString("#FFFFFF"), TextColor.Factory.fromString("#FFFFFF"), TextColor.Factory.fromString("#FFFFFF"),//branco, branco, branco, branco
                TextColor.Factory.fromString("#A8255F"), TextColor.Factory.fromString("#FF6EC7"), TextColor.Factory.fromString("#FF6EC7"), TextColor.Factory.fromString("#FF6EC7"),//magenta, rosa
                TextColor.Factory.fromString("#ADD8E6") // azul cinza
        };
        //ADD NÍVEIS
        String[] info = {
                "MOEDAS:", "Amarela: Ganha um ponto e aumenta um segmento", "Laranja: Ganha um ponto e aumenta dois segmentos",
                "Verde: Diminui um segmento", "Roxa: Acelera", "Azul: Desacelera", "Vermelha: \"Game Over\"",
                "CONTROLES:", "Setas direcionais: Movimentar", "Esc: Sair do jogo", "Tecla P: Pausa o jogo",
                "NÍVEIS:(pontos)", "Fácil: 0-10","Médio: 11-20","Difícil: 21-35",
                "Pressione qualquer tecla para voltar ao menu."
        };

        int y = 2; // Posição inicial para desenhar as informações
        for (int i = 0; i < info.length; i++) {
            graphics.setForegroundColor(colors[i]);
            graphics.setBackgroundColor(TextColor.ANSI.BLACK);
            graphics.enableModifiers(SGR.BOLD);
            graphics.putString(
                    (gui.getScreen().getTerminalSize().getColumns() - info[i].length()) / 2,
                    y++,
                    info[i]
            );
        }

        gui.getScreen().refresh();
        gui.getScreen().readInput(); // Aguarda o jogador pressionar uma tecla para voltar ao menu

        gui.getScreen().clear();  // Limpa a tela antes de voltar ao menu
        gui.getScreen().refresh(); // Atualiza a tela para garantir que ela esteja limpa
    }
}
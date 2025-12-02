package com.mlcsc2.snake;

import javax.sound.sampled.*;
import java.util.ArrayList;
import java.util.List;

public class SoundPlayer {

    private static List<Clip> activeClips = new ArrayList<>(); // Lista para armazenar os clips ativos

    // Método para tocar um som
    public static void playSound(String soundFilePath) {
        try {
            // Carrega o arquivo de som
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(SoundPlayer.class.getResource(soundFilePath));
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
            // Adiciona o clip à lista de clips ativos
            activeClips.add(clip);
            audioIn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Método para parar um som específico
    public static void stopSound(String soundFilePath) {
        try {
            for (Clip clip : activeClips) {
                // Verifica se o clip corresponde ao caminho do som e se está em execução
                if (clip.isRunning() && clip.getFramePosition() > 0) {
                    clip.stop(); // Para o clip
                    clip.close();
                    activeClips.remove(clip); // Remove da lista de clips ativos
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Método para parar todos os sons
    public static void stopAllSounds() {
        for (Clip clip : activeClips) {
            if (clip.isRunning()) {
                clip.stop(); // Para cada clip ativo
                clip.close();
            }
        }
        activeClips.clear(); // Limpa a lista de clips ativos
    }
}
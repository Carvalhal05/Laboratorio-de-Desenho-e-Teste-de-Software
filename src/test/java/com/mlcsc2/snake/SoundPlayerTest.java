package com.mlcsc2.snake;

import org.junit.jupiter.api.*;

import java.net.URL;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class SoundPlayerTest {

    private static final String TEST_SOUND_PATH = "/sounds/test-sound.wav";

    @BeforeEach
    void setUp() {

        SoundPlayer.stopAllSounds();
    }
    @Test
    @DisplayName("Testa se o arquivo de som existe antes de tocar")
    void testSoundFileExists() {
        URL soundUrl = SoundPlayer.class.getResource("/sounds/test-sound.wav");
        assertNotNull(soundUrl, "O arquivo de som deveria existir em /sounds/test-sound.wav");
    }


    @Test
    @DisplayName("Testa se um som pode ser tocado corretamente")
    void testPlaySound() {
        Assertions.assertDoesNotThrow(() -> SoundPlayer.playSound(TEST_SOUND_PATH),
                "O som deveria ser tocado");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Test
    @DisplayName("Testa se o método stopSound para um som específico")
    void testStopSound() {
        SoundPlayer.playSound(TEST_SOUND_PATH);

        // Para o som específico
        Assertions.assertDoesNotThrow(() -> SoundPlayer.stopSound(TEST_SOUND_PATH),
                "O som deveria ser parado.");
    }

    @Test
    @DisplayName("Testa se todos os sons podem ser parados")
    void testStopAllSounds() {
        SoundPlayer.playSound(TEST_SOUND_PATH);

        Assertions.assertDoesNotThrow(SoundPlayer::stopAllSounds,
                "Todos os sons deveriam ser parados.");
    }

    @AfterEach
    void tearDown() {
        // Após cada teste, para todos os sons
        SoundPlayer.stopAllSounds();
    }
}
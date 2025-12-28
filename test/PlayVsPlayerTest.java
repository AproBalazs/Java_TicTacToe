package me.aprobalazs.NHF_TicTacToe;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.*;

class PlayVsPlayerTest {
    @Test
    void testCheckWinHorizontal() {
        MainMenu menu = new MainMenu();
        PlayVsPlayer game = new PlayVsPlayer(menu);

        game.playField[0][0].setText("X");
        game.playField[0][1].setText("X");
        game.playField[0][2].setText("X");

        assertTrue(game.checkWin(), "CheckWin should return true for a horizontal win");
    }

    @Test
    void testResetGame() {
        MainMenu menu = new MainMenu();
        PlayVsPlayer game = new PlayVsPlayer(menu);

        game.playField[0][0].setText("X");
        game.moveCount = 5;
        game.isXTurn = false;

        game.resetGame();

        assertTrue(game.isXTurn, "isXTurn should reset to true");
        assertEquals(0, game.moveCount, "moveCount should reset to 0");
        assertTrue(game.playField[0][0].getText().isEmpty(), "Playfield should be cleared");
    }
    @Test
    void testSaveCreatesFile() {
        MainMenu mainMenu = new MainMenu();
        PlayVsPlayer game = new PlayVsPlayer(mainMenu);

        game.moveCount = 1;
        game.Save();

        String filePath = "D:/prog3laborok/labor8/src/main/java/me/aprobalazs/NHF_TicTacToe/MatchSteps/Step1";
        File file = new File(filePath);

        assertTrue(file.exists(), "Save should create a file");
    }

    @Test
    void testCleanDirectory() {
        String directoryPath = "D:/prog3laborok/labor8/src/main/java/me/aprobalazs/NHF_TicTacToe/TempSteps/";
        File directory = new File(directoryPath);

        if (!directory.exists()) {
            assertTrue(directory.mkdirs(), "Test directory should be created");
        }
        File tempFile = new File(directory, "temp.txt");
        try {
            assertTrue(tempFile.createNewFile(), "Temporary file should be created");
        } catch (Exception e) {
            fail("Could not create temporary file: " + e.getMessage());
        }

        PlayVsPlayer.cleanDirectory(directory);

        assertEquals(0, directory.listFiles().length, "Directory should be empty after cleaning");
    }
    @Test
    void testReturnToMainMenu() {
        MainMenu mainMenu = new MainMenu();
        PlayVsPlayer game = new PlayVsPlayer(mainMenu);

        game.returnToMainMenu(); // Explicit hívás a metódusra

        assertFalse(game.isVisible(), "The game window should be closed after returning to the main menu");
        assertTrue(mainMenu.isVisible(), "The main menu should be visible after returning to it");
    }
}

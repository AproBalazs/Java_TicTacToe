package me.aprobalazs.NHF_TicTacToe;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileOperationsTest {
    @Test
    void testCleanDirectory() throws IOException {
        String testDirPath = "D:/prog3laborok/labor8/src/main/java/me/aprobalazs/NHF_TicTacToe/TempSteps/";
        File testDir = new File(testDirPath);
        testDir.mkdirs();
        new File(testDir, "temp.txt").createNewFile();

        PlayVsPlayer.cleanDirectory(testDir);

        assertEquals(0, testDir.listFiles().length, "cleanDirectory should remove all files in the directory");
    }

    @Test
    void testSaveCreatesFile() {
        MainMenu menu = new MainMenu();
        PlayVsPlayer game = new PlayVsPlayer(menu);

        game.moveCount = 1;
        game.Save();

        String filePath = "D:/prog3laborok/labor8/src/main/java/me/aprobalazs/NHF_TicTacToe/MatchSteps/Step1";
        File file = new File(filePath);

        assertTrue(file.exists(), "Save should create a file for the current game state");
    }
}


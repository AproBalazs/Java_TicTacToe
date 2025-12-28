package me.aprobalazs.NHF_TicTacToe;
import org.junit.jupiter.api.Test;
import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class MatchHistoryTest {
    @Test
    void testPreviousButtonClick() {
        MatchHistory history = new MatchHistory();
        history.fileCount = 2;

        history.new PreviousButtonClickListener().actionPerformed(null);

        assertEquals(1, history.fileCount, "File count should decrease when Previous is clicked");
    }
    @Test
    void testLoadExistingFile() throws Exception {
        String directoryPath = "D:/prog3laborok/labor8/src/main/java/me/aprobalazs/NHF_TicTacToe/MatchSteps/";
        String filePath = directoryPath + "Step0";
        File file = new File(filePath);

        if (!file.exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }

        MatchHistory history = new MatchHistory();
        history.fileCount = 0;
        boolean result = history.Load();

        assertTrue(result, "Load should return true for an existing file");
    }
}

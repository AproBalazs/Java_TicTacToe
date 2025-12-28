package me.aprobalazs.NHF_TicTacToe;
import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

class PlayVsBotTest {
    @Test
    void testBotMakesMove() {
        MainMenu mainMenu = new MainMenu();
        PlayVsBot game = new PlayVsBot(mainMenu);

        game.isXTurn = false; // Bot turn
        int initialEmptyCount = countEmptyButtons(game.playField);

        game.new ButtonClickListenerVsBot(0, 0).botMove();

        int newEmptyCount = countEmptyButtons(game.playField);
        assertEquals(initialEmptyCount - 1, newEmptyCount, "The bot should occupy one empty spot");
    }

    private int countEmptyButtons(JButton[][] playField) {
        int count = 0;
        for (JButton[] row : playField) {
            for (JButton button : row) {
                if (button.getText().isEmpty()) {
                    count++;
                }
            }
        }
        return count;
    }
}

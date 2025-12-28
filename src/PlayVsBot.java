package me.aprobalazs.NHF_TicTacToe;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class PlayVsBot extends PlayVsPlayer {
    protected final Random botsChoice = new Random();
    public PlayVsBot(MainMenu mainMenu) {
        super(mainMenu);
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                playField[row][col].removeActionListener(playField[row][col].getActionListeners()[0]);
                playField[row][col].addActionListener(new ButtonClickListenerVsBot(row, col));
            }
        }
    }
    protected class ButtonClickListenerVsBot extends PlayVsPlayer.ButtonClickListenerVsPlayer {
        public ButtonClickListenerVsBot(int row, int col){
            super(row,col);
        }
        void botMove() {
            List<JButton> availableButtons = new ArrayList<>();
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    if (playField[row][col].getText().isEmpty()) {
                        availableButtons.add(playField[row][col]);
                    }
                }
            }
            if (!availableButtons.isEmpty()){
                JButton chosenButton = availableButtons.get(botsChoice.nextInt(availableButtons.size()));
                chosenButton.setText("O");
                moveCount++;
                System.out.println("The bot moved!");
                checkGameStatus();
                isXTurn = true;
            }
        }
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton button = playField[row][col];
            if (button.getText().isEmpty() && isXTurn) {
                button.setText("X");
                moveCount++;
                Save();
                checkGameStatus();
                isXTurn = false;
                if(moveCount < 9){
                    botMove();
                    Save();
                }
            }
        }
    }
}


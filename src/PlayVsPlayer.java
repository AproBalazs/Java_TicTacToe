package me.aprobalazs.NHF_TicTacToe;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class PlayVsPlayer extends JFrame{
    protected final JButton[][] playField = new JButton[3][3]; //The 3x3 playfield
    protected boolean isXTurn = true; // I use this to identify whose turn is it.
    protected int moveCount = 0; // It counts the amount of moves that happened.
    protected final MainMenu mainMenu; // Reference to the main menu so i can go back to it easily
    private boolean clearBoard = true;
    public PlayVsPlayer(MainMenu mainMenu) {
        this.mainMenu = mainMenu;
        setTitle("Tic-Tac-Toe");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 800);
        setLayout(new BorderLayout());

        // Create a panel for the grid
        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(3, 3));

        // Initialize playField and add them to the panel
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                playField[row][col] = new JButton("");
                playField[row][col].setFont(new Font("Arial", Font.BOLD, 40));
                playField[row][col].setFocusPainted(false);
                playField[row][col].addActionListener(new ButtonClickListenerVsPlayer(row, col));
                gridPanel.add(playField[row][col]);
            }
        }
        add(gridPanel, BorderLayout.CENTER);
        JMenuBar mb = new JMenuBar();
        JMenu x = new JMenu("Menu");
        JMenuItem m1 = new JMenuItem("Save");
        JMenuItem m2 = new JMenuItem("Exit!");
        m1.addActionListener(e -> Save());
        m2.addActionListener(e -> System.exit(0));
        x.add(m1);
        x.add(m2);
        mb.add(x);
        setJMenuBar(mb);
    }
    public void checkGameStatus() {
        if (checkWin()) {
            JOptionPane.showMessageDialog(this, (isXTurn ? "X" : "O") + " wins!");
            resetGame();
            returnToMainMenu();
        } else if (moveCount == 9) {
            JOptionPane.showMessageDialog(this, "It's a draw!");
            resetGame();
            returnToMainMenu();
        }
    }
    public static void cleanDirectory(File directory) {
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    cleanDirectory(file);
                }
                if (!file.delete()) {
                    System.out.println("Nem sikerült törölni: " + file.getAbsolutePath());
                }
            }
        }
    }
    protected void Save() {
        String directoryPath = "D:/prog3laborok/labor8/src/main/java/me/aprobalazs/NHF_TicTacToe/MatchSteps/";
        File directory = new File(directoryPath);
        if (directory.exists() && directory.isDirectory() && clearBoard) {
            cleanDirectory(directory);
            System.out.println("The directory has been deleted!");
            clearBoard = false;
        }

        try {
            String filePath = directoryPath + "Step" + moveCount;
            File file = new File(filePath);
            FileOutputStream f =
                    new FileOutputStream(file);
            ObjectOutputStream out =
                    new ObjectOutputStream(f);
            out.writeObject(playField);
            out.close();
            if(file.exists()){
                System.out.println(file.getAbsolutePath());
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }

    }
    boolean checkWin() {
        for (int i = 0; i < 3; i++) {
            if (playField[i][0].getText().equals(playField[i][1].getText()) &&
                    playField[i][1].getText().equals(playField[i][2].getText()) &&
                    !playField[i][0].getText().isEmpty()) {
                return true;
            }
            if (playField[0][i].getText().equals(playField[1][i].getText()) &&
                    playField[1][i].getText().equals(playField[2][i].getText()) &&
                    !playField[0][i].getText().isEmpty()) {
                return true;
            }
        }
        //Átlós győzelem utáni keresés
        if (playField[0][0].getText().equals(playField[1][1].getText()) &&
                playField[1][1].getText().equals(playField[2][2].getText()) &&
                !playField[0][0].getText().isEmpty()) {
            return true;
        }
        if (playField[0][2].getText().equals(playField[1][1].getText()) &&
                playField[1][1].getText().equals(playField[2][0].getText()) &&
                !playField[0][2].getText().isEmpty()) {
            return true;
        }
        return false;
    }
    void returnToMainMenu() {
        dispose();
        mainMenu.setVisible(true);
    }

    // Resets the game
    void resetGame() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                playField[row][col].setText("");
            }
        }
        isXTurn = true;
        moveCount = 0;
    }
    public void open() {
        setVisible(true);
    }
    // Inner class for button click events
    class ButtonClickListenerVsPlayer implements ActionListener {
        protected int row;
        protected int col;

        public ButtonClickListenerVsPlayer(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            JButton button = playField[row][col];
            if (button.getText().isEmpty()) {
                button.setText(isXTurn ? "X" : "O");
                moveCount++;
                Save();
                checkGameStatus();
                isXTurn = !isXTurn;
            }
        }
    }
}

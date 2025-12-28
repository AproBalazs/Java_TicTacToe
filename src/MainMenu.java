package me.aprobalazs.NHF_TicTacToe;

import javax.swing.*;

public class MainMenu extends JFrame {
    public MainMenu() {
        super("Tic-tac-toe");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        JButton playVsBot = new JButton("Play vs Bot");
        JButton playVsPlayer = new JButton("Play vs Player");
        JButton matchHistory = new JButton("Match History");
        JButton exitGame = new JButton("Exit Game");
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        playVsBot.setAlignmentX(CENTER_ALIGNMENT);
        playVsPlayer.setAlignmentX(CENTER_ALIGNMENT);
        matchHistory.setAlignmentX(CENTER_ALIGNMENT);
        exitGame.setAlignmentX(CENTER_ALIGNMENT);
        add(Box.createVerticalGlue());
        add(playVsBot);
        add(playVsPlayer);
        add(matchHistory);
        add(exitGame);
        add(Box.createVerticalGlue());
        playVsBot.addActionListener(e -> {
            new PlayVsBot(this).open();
            dispose();
        });
        playVsPlayer.addActionListener(e -> {
            new PlayVsPlayer(this).open();
            dispose();
        });
        matchHistory.addActionListener(e -> {
            new MatchHistory().open();
            dispose();
        });
        exitGame.addActionListener(e -> System.exit(0));
    }
    public void open() {
        setVisible(true);
    }
}


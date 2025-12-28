package me.aprobalazs.NHF_TicTacToe;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class MatchHistory extends JFrame {
    private JButton[][] playField = new JButton[3][3];
    int fileCount = 0;

    public MatchHistory() {
        setTitle("Match History");
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 600);
        JPanel TopPanel = new JPanel(new GridLayout(3, 3));
        JPanel BottomPanel = new JPanel(new BorderLayout());

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                playField[row][col] = new JButton("");
                playField[row][col].setFont(new Font("Arial", Font.BOLD, 40));
                playField[row][col].setSize(150, 150);
                playField[row][col].setFocusPainted(false);
                TopPanel.add(playField[row][col]);
            }
        }
        JButton previousStep = new JButton("Previous");
        JButton nextStep = new JButton("Next");
        previousStep.setSize(200, 200);
        nextStep.setSize(200, 200);
        BottomPanel.add(previousStep, BorderLayout.WEST);
        BottomPanel.add(nextStep, BorderLayout.EAST);
        add(TopPanel, BorderLayout.CENTER);
        add(BottomPanel, BorderLayout.SOUTH);
        previousStep.addActionListener(new PreviousButtonClickListener());
        nextStep.addActionListener(new NextButtonClickListener());
    }
    public boolean Load() {
        String directoryPath = "D:/prog3laborok/labor8/src/main/java/me/aprobalazs/NHF_TicTacToe/MatchSteps/";
        String fileName = directoryPath + "Step" +  fileCount;
        File file = new File(fileName);
        if(!file.exists())
        {
            return false;
        }
        try {
            System.out.println(file.getAbsolutePath());
            FileInputStream f = new FileInputStream(file);
            ObjectInputStream in = new ObjectInputStream(f);
            JButton[][] tempPlayField = new JButton[3][3];
            tempPlayField = (JButton[][]) in.readObject();
            for (int row = 0; row< 3; row++){
                for(int col = 0; col < 3; col++){
                    playField[row][col].setText(tempPlayField[row][col].getText());
                }
            }
            in.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
        }
        return true;

    }
    public void open() {
        setVisible(true);
    }
    class PreviousButtonClickListener implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            if((fileCount-1) <= 0){
                return;
            }
            else {
                fileCount--;
                Load();
            }
        }
    }
    class NextButtonClickListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            fileCount++;
            if(!Load())
            {
                fileCount--;
            }
        }
    }
}


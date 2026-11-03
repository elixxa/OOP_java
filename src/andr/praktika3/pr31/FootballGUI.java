package andr.praktika3.pr31;

import javax.swing.*;
import java.awt.*;

public class FootballGUI {

    private static int milanScore = 0;
    private static int madridScore = 0;

    private static JLabel resultLabel;
    private static JLabel lastScorerLabel;
    private static JLabel winnerLabel;

    public static void main(String[] args) {

        JFrame frame = new JFrame("Football Match");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        JPanel panel = new JPanel();

        JButton milanButton = new JButton("AC Milan");
        JButton madridButton = new JButton("Real Madrid");

        resultLabel = new JLabel("Result: 0 X 0");
        lastScorerLabel = new JLabel("Last Scorer: N/A");
        winnerLabel = new JLabel("Winner: DRAW");

        panel.add(milanButton);
        panel.add(madridButton);
        panel.add(resultLabel);
        panel.add(lastScorerLabel);
        panel.add(winnerLabel);

        frame.getContentPane().add(panel); //можно без getContentPane()

        milanButton.addActionListener(event -> {
            milanScore++;

            resultLabel.setText(
                    "Result: " + milanScore + " X " + madridScore
            );

            lastScorerLabel.setText("Last Scorer: AC Milan");

            updateWinner();
        });

        madridButton.addActionListener(event -> {
            madridScore++;

            resultLabel.setText(
                    "Result: " + milanScore + " X " + madridScore
            );

            lastScorerLabel.setText("Last Scorer: Real Madrid");

            updateWinner();
        });

        frame.setVisible(true);
    }

    private static void updateWinner() {

        if (milanScore > madridScore) {
            winnerLabel.setText("Winner: AC Milan");
        }
        else if (madridScore > milanScore) {
            winnerLabel.setText("Winner: Real Madrid");
        }
        else {
            winnerLabel.setText("Winner: DRAW");
        }
    }
}
package view;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class HighScoreView extends JFrame {
    private DefaultListModel<String> highScoreListModel;

    public HighScoreView(List<String> highScores) {
        setTitle("High Scores");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel titleLabel = new JLabel("High Scores", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        highScoreListModel = new DefaultListModel<>();
        for (String score : highScores) {
            highScoreListModel.addElement(score);
        }
        JList<String> highScoreList = new JList<>(highScoreListModel);
        JScrollPane scrollPane = new JScrollPane(highScoreList);

        mainPanel.add(scrollPane, BorderLayout.CENTER);


        JButton backButton = new JButton("Back to Main Menu");
        backButton.addActionListener(e -> dispose());
        mainPanel.add(backButton, BorderLayout.SOUTH);

        add(mainPanel);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            HighScoreView highScoreView = new HighScoreView(
                    List.of("John: 500", "Alice: 450", "Bob: 400", "Jane: 350")
            );
            highScoreView.setVisible(true);
        });
    }
}

package view;

import Animation.AnimationPanel;
import Animation.Transport;
import model.Country;
import model.GameState;
import model.Upgrade;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameView extends JFrame {
    private JLabel timerLabel;
    private JLabel pointsLabel;
    private JPanel mapPanel;
    private Map<String, JButton> countryButtons;
    private JButton mainMenuButton;
    private JButton highScoresButton;
    private JButton upgradeButton;
    private List<Country> countries;
    private AnimationPanel animationPanel;
    public GameView(List<Country> countries, Map<String, int[]> countryPositions) {
        setTitle("AntiPlague Game - Game View");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new GridLayout(1, 3));
        timerLabel = new JLabel("Timer: 0:00", SwingConstants.LEFT);
        pointsLabel = new JLabel("Points: 0", SwingConstants.CENTER);
        highScoresButton = new JButton("High Scores");
        statsPanel.add(timerLabel);
        statsPanel.add(pointsLabel);
        statsPanel.add(highScoresButton);
        add(statsPanel, BorderLayout.NORTH);


        mapPanel = new JPanel() {
            private Image mapImage;
            {
                try {
                    mapImage = new ImageIcon("C:\\Users\\cansa\\IdeaProjects\\PlagueGame\\src\\worldmap.gif").getImage();
                    if (mapImage == null) {
                        throw new Exception("Image loading failed.");
                    }
                } catch (Exception e) {
                    System.err.println("Failed to load image: " + e.getMessage());
                }
            }
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (mapImage != null) {
                    g.drawImage(mapImage, 0, 0, getWidth(), getHeight(), this);
                } else {
                    g.setColor(Color.LIGHT_GRAY);
                    g.fillRect(0, 0, getWidth(), getHeight());
                    g.setColor(Color.RED);
                    g.drawString("Failed to load map image", 10, 20);
                }
            }
        };
        mapPanel.setLayout(null);
        add(mapPanel, BorderLayout.CENTER);
        animationPanel = new AnimationPanel();
        animationPanel.setBounds(0, 0, getWidth(), getHeight());
        animationPanel.setOpaque(false);
        mapPanel.add(animationPanel);
        countryButtons = new HashMap<>();
        this.countries = countries;
        initializeCountries(countries, countryPositions);
        JPanel controlPanel = new JPanel();
        JButton pauseButton = new JButton("Pause");
        upgradeButton = new JButton("Upgrades");
        mainMenuButton = new JButton("Main Menu");
        controlPanel.add(pauseButton);
        controlPanel.add(upgradeButton);
        controlPanel.add(mainMenuButton);
        add(controlPanel, BorderLayout.SOUTH);
        pauseButton.addActionListener(e -> JOptionPane.showMessageDialog(null,"Game paused."));
        //ctrl+shift+q
        InputMap inputMap = mapPanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = mapPanel.getActionMap();
        inputMap.put(KeyStroke.getKeyStroke("ctrl shift Q"), "returnToMainMenu");
        actionMap.put("returnToMainMenu", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                JOptionPane.showMessageDialog(null, "Returning to Main Menu...");
                MainMenuView mainMenuView = new MainMenuView();
                mainMenuView.setVisible(true);
            }
        });

    }
    private void initializeCountries(List<Country> countries, Map<String, int[]> countryPositions) {
        for (Country country : countries) {
            String countryName = country.getName();
            int[] position = countryPositions.get(countryName);

            if (position == null) {
                System.err.println("No position found for country: " + countryName);
                continue;
            }
            JButton countryButton = new JButton(countryName);
            countryButton.setBounds(position[0], position[1], 80, 30);
            countryButton.addActionListener(e -> {
                String details = String.format(
                        "Country: %s\nPopulation: %d\nInfected: %d\nFully Infected: %s",
                        country.getName(),
                        country.getPopulation(),
                        country.getInfected(),
                        country.isFullyInfected() ? "Yes" : "No"
                );
                JOptionPane.showMessageDialog(this, details, "Country Details", JOptionPane.INFORMATION_MESSAGE);
            });

            mapPanel.add(countryButton);
            countryButtons.put(countryName, countryButton);
        }
    }
    public void updateCountries(List<Country> countries) {
        for (Country country : countries) {
            String countryName = country.getName();
            JButton countryButton = countryButtons.get(countryName);
            if (countryButton != null) {
                int infected = country.getInfected();
                int population = country.getPopulation();
                countryButton.setText(String.format("%s (%d/%d)", countryName, infected, population));
                if (infected == 0) {
                    countryButton.setBackground(Color.GREEN);
                } else if (infected < population / 2) {
                    countryButton.setBackground(Color.YELLOW);
                } else if (infected < population) {
                    countryButton.setBackground(Color.ORANGE);
                } else {
                    countryButton.setBackground(Color.RED);
                }
                countryButton.setOpaque(true);
                countryButton.setForeground(Color.BLACK);
            }
        }
        mapPanel.revalidate();
        mapPanel.repaint();
    }



    public void updateTimer(String time) {
        timerLabel.setText("Timer: " + time);
    }

    public void updatePoints(int points) {
        pointsLabel.setText("Points: " + points);
    }

    public JButton getMainMenuButton() {
        return mainMenuButton;
    }

    public JButton getHighScoresButton() {
        return highScoresButton;
    }

    public void showHighScores(List<String> highScores) {
        StringBuilder scores = new StringBuilder("High Scores:\n\n");
        for (String score : highScores) {
            scores.append(score).append("\n");
        }
        JOptionPane.showMessageDialog(this, scores.toString(), "High Scores", JOptionPane.INFORMATION_MESSAGE);
    }

    public void showUpgradesMenu(List<Upgrade> upgrades, GameState gameState) {
        Upgrade[] upgradeArray = upgrades.toArray(new Upgrade[0]);

        Upgrade selectedUpgrade = (Upgrade) JOptionPane.showInputDialog(
                this,
                "Select an upgrade:",
                "Upgrades Menu",
                JOptionPane.PLAIN_MESSAGE,
                null,
                upgradeArray,
                upgradeArray.length > 0 ? upgradeArray[0] : null
        );

        if (selectedUpgrade != null) {
            boolean success = gameState.purchaseUpgrade(selectedUpgrade);
            if (success) {
                JOptionPane.showMessageDialog(this,
                        selectedUpgrade.getName() + " purchased!",
                        "Upgrade Successful",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Not enough points to purchase this upgrade.",
                        "Upgrade Failed",
                        JOptionPane.WARNING_MESSAGE);
            }
        }
    }
    public JButton getUpgradeButton() {
        if (upgradeButton == null) {
            throw new IllegalStateException("Upgrade button has not been initialized.");
        }
        return upgradeButton;
    }
    public void animateTransport(String sourceCountry, String targetCountry, Transport.ShapeType shapeType) {
        JButton sourceButton = countryButtons.get(sourceCountry);
        JButton targetButton = countryButtons.get(targetCountry);

        if (sourceButton != null && targetButton != null) {
            Point sourcePoint = sourceButton.getLocation();
            Point targetPoint = targetButton.getLocation();

            sourcePoint.translate(sourceButton.getWidth() / 2, sourceButton.getHeight() / 2);
            targetPoint.translate(targetButton.getWidth() / 2, targetButton.getHeight() / 2);

            Transport transport = new Transport(sourcePoint.x, sourcePoint.y, targetPoint.x, targetPoint.y, Color.BLUE, shapeType);
            animationPanel.addTransport(transport);
        }
    }



}

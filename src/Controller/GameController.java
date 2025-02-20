package Controller;

import Animation.Transport;
import model.*;
import view.*;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class GameController {
    private GameState gameState;
    private MainMenuView mainMenuView;
    private GameView gameView;
    private HighScoreView highScoreView;

    private List<String> highScores;

    public GameController() {
        this.mainMenuView = new MainMenuView();
        this.gameState = new GameState();
        this.gameView = new GameView(gameState.getCountries(), gameState.getCountryPositions());
        this.highScores = new ArrayList<>();
        initializeViews();
    }

    private void initializeViews() {
        mainMenuView.getNewGameButton().addActionListener(e -> startNewGame());
        mainMenuView.getHighScoresButton().addActionListener(e -> showHighScores());
        mainMenuView.getExitButton().addActionListener(e -> System.exit(0));
        mainMenuView.setVisible(true);
    }

    private void startNewGame() {
        gameState = new GameState();
        gameState.setCountries();
        gameState.setPositions();
        Virus virus = new Virus("Corona", 0.2, 0.01, 1.001);
        gameState.setVirus(virus);
        gameState.getCountries().get(0).addInfected(1000);
        gameView = new GameView(gameState.getCountries(), gameState.getCountryPositions());
        gameView.setVisible(true);
        mainMenuView.setVisible(false);

        List<Upgrade> upgrades = List.of(
                new Upgrade("Increase Spread Rate", 100, "Boost spread rate by 5%", Upgrade.UpgradeType.INCREASE_SPREAD),
                new Upgrade("Increase Lethality", 200, "Boost lethality by 5%", Upgrade.UpgradeType.INCREASE_LETHALITY),
                new Upgrade("Increase Infection Rate", 150, "Boost infection rate by 5%", Upgrade.UpgradeType.INCREASE_INFECTION_RATE)
        );

        gameView.getUpgradeButton().addActionListener(e -> gameView.showUpgradesMenu(upgrades, gameState));
        gameView.getMainMenuButton().addActionListener(e -> {
            gameView.dispose();
            mainMenuView.setVisible(true);
        });

        Timer gameTimer = new Timer(1000, e -> {
            gameState.updateGame();
            gameView.updatePoints(gameState.getPoints());
            gameView.updateCountries(gameState.getCountries());

            for (Country country : gameState.getCountries()) {
                for (Country neighbor : country.getNeighbours()) {
                    if (neighbor.getInfected() > 0 && country.getInfected() == 0) {

                        gameView.animateTransport(neighbor.getName(), country.getName(), Transport.ShapeType.CIRCLE);
                        gameView.animateTransport(neighbor.getName(), country.getName(), Transport.ShapeType.SQUARE);
                        gameView.animateTransport(neighbor.getName(), country.getName(), Transport.ShapeType.TRIANGLE);
                    }
                }
            }

            String time = String.format("%02d:%02d", gameState.incrementTimer() / 60, gameState.incrementTimer() % 60);
            gameView.updateTimer(time);

            if (gameState.isGameOver()) {
                ((Timer) e.getSource()).stop();
                JOptionPane.showMessageDialog(gameView, "Game Over!");
                gameView.dispose();
                mainMenuView.setVisible(true);
            }

        });

        gameTimer.start();
    }

    private void showHighScores() {
        highScoreView = new HighScoreView(highScores);
        highScoreView.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameController::new);
    }
}

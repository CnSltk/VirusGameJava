package model;

import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GameState {
    private List<Country> countries;
    private Virus virus;
    private List<Upgrade> purchasedUpgrades;
    private int points;
    private boolean gameOver;
    private int elapsedTime = 0;
    private HashMap<String, int[]> countryPositions = new HashMap<>();


    public GameState() {
        this.countries = new ArrayList<>();
        this.purchasedUpgrades = new ArrayList<>();
        this.points = 0;
        this.gameOver = false;
    }

    public List<Country> getCountries() {
        return countries;
    }

    public HashMap<String, int[]> getCountryPositions() {
        return countryPositions;
    }


    public Virus getVirus() {
        return virus;
    }

    public void setVirus(Virus virus) {
        this.virus = virus;
    }

    public int getPoints() {
        return points;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean purchaseUpgrade(Upgrade upgrade) {
        if (points >= upgrade.getCost()) {
            points -= upgrade.getCost();
            purchasedUpgrades.add(upgrade);
            upgrade.apply(virus);
            return true;
        } else {
            System.out.println("Not enough points to purchase " + upgrade.getName());
            return false;
        }
    }


    public void updateGame() {
        for (Country country : countries) {
            if (country.getInfected() > 0 && !country.isFullyInfected()) {
                virus.spread(country);
                int deaths = virus.causeDeaths(country);
                points += (country.getInfected()/ 100);
            }
        }
        boolean allInfected = countries.stream().allMatch(Country::isFullyInfected);
        if (allInfected) {
            gameOver = true;
        }
    }


    public void setCountries() {

        Country canada = new Country("Canada", 38000000);          // Population: 38M
        Country usa = new Country("United States", 331000000);     // Population: 331M
        Country brazil = new Country("Brazil", 212000000);         // Population: 212M
        Country uk = new Country("United Kingdom", 67000000);      // Population: 67M
        Country france = new Country("France", 67000000);          // Population: 67M
        Country germany = new Country("Germany", 83000000);        // Population: 83M
        Country china = new Country("China", 1402000000);          // Population: 1.4B
        Country india = new Country("India", 1380000000);          // Population: 1.38B
        Country japan = new Country("Japan", 125800000);           // Population: 126M
        Country australia = new Country("Australia", 25000000);    // Population: 25M
        countries.add(canada);
        countries.add(usa);
        countries.add(brazil);
        countries.add(uk);
        countries.add(france);
        countries.add(germany);
        countries.add(china);
        countries.add(india);
        countries.add(japan);
        countries.add(australia);
        canada.addNeighbours(usa);
        usa.addNeighbours(canada);
        usa.addNeighbours(brazil);
        brazil.addNeighbours(usa);
        brazil.addNeighbours(france);
        uk.addNeighbours(france);
        france.addNeighbours(uk);
        france.addNeighbours(germany);
        germany.addNeighbours(france);
        china.addNeighbours(india);
        india.addNeighbours(china);
        india.addNeighbours(japan);
        japan.addNeighbours(india);
        australia.addNeighbours(china);
        china.addNeighbours(australia);
        germany.addNeighbours(japan);
        france.addNeighbours(china);
    }
    public void setPositions() {
        countryPositions.put("Canada", new int[]{100, 80});
        countryPositions.put("United States", new int[]{60, 200});
        countryPositions.put("Brazil", new int[]{200, 350});
        countryPositions.put("United Kingdom", new int[]{300, 160});
        countryPositions.put("France", new int[]{350, 180});
        countryPositions.put("Germany", new int[]{400, 165});
        countryPositions.put("China", new int[]{530, 225});
        countryPositions.put("India", new int[]{530, 270});
        countryPositions.put("Japan", new int[]{600, 200});
        countryPositions.put("Australia", new int[]{600, 400});
    }







    public int incrementTimer() {
        return ++elapsedTime;
    }
}

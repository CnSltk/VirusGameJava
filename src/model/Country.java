package model;

import java.util.ArrayList;
import java.util.List;

public class Country {
    private String name;
    private int population;
    private int infected;
    private List<Country> neighbours = new ArrayList<>();

    public Country(String name, int population) {
        this.name = name;
        this.population = population;
        this.infected = 0;
    }

    public String getName() {
        return name;
    }

    public int getPopulation() {
        return population;
    }

    public int getInfected() {
        return infected;
    }

    public void addInfected(int amount) {
        infected += amount;
        if (infected > population) {
            infected = population;
        }
    }

    public void removePopulation(int amount) {
        population -= amount;
        if (population < 0) {
            population = 0;
        }
        if (infected > population) {
            infected = population;
        }
    }

    public boolean isFullyInfected() {
        return infected >= population;
    }

    public List<Country> getNeighbours() {
        return neighbours;
    }

    public void addNeighbours(Country neighbour) {
            neighbours.add(neighbour);
    }
}

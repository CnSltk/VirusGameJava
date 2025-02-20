package model;

public class Virus {
    private String name;
    private double infectionRate;
    private double mortalityRate;
    private double spreadRate;
    private double lethality;

    public Virus(String name, double infectionRate, double mortalityRate, double spreadRate) {
        this.name = name;
        this.infectionRate = infectionRate;
        this.mortalityRate = mortalityRate;
        this.spreadRate = spreadRate;
    }

    public void spread(Country country) {
        int newInfections = (int) (country.getInfected() * spreadRate);
        country.addInfected(newInfections);
        for (Country neighbor : country.getNeighbours()) {
            if (neighbor.getInfected() == 0) {
                int initialInfections = (int) (country.getInfected() * 0.01);
                neighbor.addInfected(initialInfections);
            }
        }
    }


    public int causeDeaths(Country country) {
        int deaths = (int) (country.getInfected() * mortalityRate);
        country.removePopulation(deaths);
        return deaths;
    }

    public double getSpreadRate(){
        return spreadRate;
    }
    public void setSpreadRate(double spreadRate) {
        if (spreadRate < 0) {
            throw new IllegalArgumentException("Spread rate cannot be negative.");
        }
        this.spreadRate = spreadRate;
    }

    public double getLethality() {
        return lethality;
    }
    public void setInfectionRate(double infectionRate) {
        if (infectionRate < 0) {
            throw new IllegalArgumentException("Infection rate cannot be negative.");
        }
        this.infectionRate = infectionRate;
    }
    public double getInfectionRate(){
        return infectionRate;
    }

    public void setLethality(double lethality) {
        if (lethality < 0) {
            throw new IllegalArgumentException("Lethality cannot be negative.");
        }
        this.lethality = lethality;
    }
}

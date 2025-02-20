package model;

public class Upgrade {
    private String name;
    private int cost;
    private String description;
    private UpgradeType type;

    public enum UpgradeType {
        INCREASE_SPREAD, INCREASE_LETHALITY, INCREASE_INFECTION_RATE
    }

    public Upgrade(String name, int cost, String description, UpgradeType type) {
        this.name = name;
        this.cost = cost;
        this.description = description;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return cost;
    }

    public String getDescription() {
        return description;
    }

    public UpgradeType getType() {
        return type;
    }

    /**
     * Applies the upgrade to the virus.
     *
     * @param virus The virus being upgraded.
     */
    public void apply(Virus virus) {
        if (virus == null) {
            throw new IllegalArgumentException("Virus cannot be null when applying an upgrade.");
        }

        switch (type) {
            case INCREASE_SPREAD:
                virus.setSpreadRate(virus.getSpreadRate() + 0.05); // Increase spread rate by 5%
                break;
            case INCREASE_LETHALITY:
                virus.setLethality(virus.getLethality() + 0.05); // Increase lethality by 5%
                break;
            case INCREASE_INFECTION_RATE:
                virus.setInfectionRate(virus.getInfectionRate() + 0.05); // Increase infection rate by 5%
                break;
            default:
                throw new IllegalStateException("Unknown upgrade type: " + type);
        }
    }
    @Override
    public String toString() {
        return name + " - " + description + " (Cost: " + cost + " points)";
    }
}

package au.edu.unimelb.swen.oop.mokepon;

import java.util.List;

// // Stores the immutable base attributes, type, image, and skills of a Mokepon.
public final class Mokepon {

    private final String name;
    private final String imagePath;
    private final MokeponType type;

    private final int maxHp;
    private final int maxEnergy;
    private final int strength;
    private final int accuracy;
    private final int defence;
    private final int dodge;

    private final List<String> skills;

    public Mokepon(String name, String imagePath, MokeponType type,
        int maxHp, int maxEnergy, int strength, int accuracy, int defence,
            int dodge, List<String> skills) {

        if (name == null) {
            throw new IllegalArgumentException(
                "Mokepon name cannot be null."
            );
        }

        if (imagePath == null) {
            throw new IllegalArgumentException(
                "Mokepon image path cannot be null."
            );
        }

        if (type == null) {
            throw new IllegalArgumentException(
                "Mokepon type cannot be null."
            );
        }

        if (skills == null) {
            throw new IllegalArgumentException(
                "Mokepon skill list cannot be null."
            );
        }

        this.name = name;
        this.imagePath = imagePath;
        this.type = type;

        this.maxHp = maxHp;
        this.maxEnergy = maxEnergy;
        this.strength = strength;
        this.accuracy = accuracy;
        this.defence = defence;
        this.dodge = dodge;

        this.skills = List.copyOf(skills);

    }

    public String getName() {
        return name;
    }

    public String getImagePath() {
        return imagePath;
    }

    public MokeponType getType() {
        return type;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public int getStrength() {
        return strength;
    }

    public int getAccuracy() {
        return accuracy;
    }

    public int getDefence() {
        return defence;
    }

    public int getDodge() {
        return dodge;
    }

    public List<String> getSkills() {
        return skills;
    }

}

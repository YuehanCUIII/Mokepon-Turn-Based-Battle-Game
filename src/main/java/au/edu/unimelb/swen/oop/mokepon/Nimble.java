package au.edu.unimelb.swen.oop.mokepon;

import java.util.Random;

// Represents the Nimble skill, which increases the user's dodge.
public final class Nimble extends Skill {

    private static final int ENERGY_COST = 3;
    private static final int MAX_DODGE_INCREASE = 10;

    public Nimble() {
        super("Nimble", ENERGY_COST);
    }

    // Spend energy and increase the user's dodge by a random value.
    @Override
    public String skillEffect(Combatant user, Combatant target) {

        user.useEnergy(getEnergyCost());

        Random random = new Random();

        int randomIncrease = random.nextInt(MAX_DODGE_INCREASE) + 1;
        int actualIncrease = user.increaseDodge(randomIncrease);

        return "They raised their dodge by " + actualIncrease
            + " points!";

    }

}
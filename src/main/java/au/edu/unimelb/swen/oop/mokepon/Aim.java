package au.edu.unimelb.swen.oop.mokepon;

import java.util.Random;

// Represents the Aim skill, which increases the user's accuracy.
public final class Aim extends Skill {

    private static final int ENERGY_COST = 3;
    private static final int MAX_ACCURACY_INCREASE = 10;

    public Aim() {
        super("Aim", ENERGY_COST);
    }

    // Spend energy and increase the user's accuracy by a random amount.
    @Override
    public String skillEffect(Combatant user, Combatant target) {
        user.useEnergy(getEnergyCost());

        Random random = new Random();

        int randomIncrease = random.nextInt(MAX_ACCURACY_INCREASE) + 1;
        int actualIncrease = user.increaseAccuracy(randomIncrease);

        return "They raised their accuracy by " + actualIncrease + " points!";
    }
}

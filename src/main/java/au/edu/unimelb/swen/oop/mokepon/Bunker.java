package au.edu.unimelb.swen.oop.mokepon;

import java.util.Random;

// Represents the Bunker skill and its defence-increasing behavior.
public class Bunker extends Skill {
    private static final int ENERGY_COST = 3;
    private static final int MAX_DEFENCE_INCREASE = 10;

    public Bunker() {super("Bunker", ENERGY_COST);}

    // Uses energy and increases the user's defence by a random amount.
    @Override
    public String skillEffect(Combatant user, Combatant target) {
        user.useEnergy(getEnergyCost());

        Random random = new Random();
        int randomIncrease = random.nextInt(MAX_DEFENCE_INCREASE) + 1;
        int actualIncrease = user.increaseDefence(randomIncrease);

        return "They raised their defence by " + actualIncrease + " points!";
    }
}

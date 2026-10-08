package au.edu.unimelb.swen.oop.mokepon;
import java.util.Random;

// Represents the Swole skill, which increases the user's strength.
public class Swole extends Skill {

    private static final int ENERGY_COST = 3;
    private static final int MAX_STRENGTH_INCREASE = 10;

    public Swole() {
        super("Swole", ENERGY_COST);
    }

    // Spend energy and increase the user's strength by a random amount.
    @Override
    public String skillEffect(Combatant user, Combatant target) {

        user.useEnergy(getEnergyCost());

        Random random = new Random();

        int randomIncrease = random.nextInt(MAX_STRENGTH_INCREASE) + 1;

        int actualIncrease = user.increaseStrength(randomIncrease);

        return "They raised their strength by " + actualIncrease
            + " points!";

    }

}




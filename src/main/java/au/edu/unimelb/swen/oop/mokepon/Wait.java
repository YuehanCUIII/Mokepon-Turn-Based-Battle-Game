package au.edu.unimelb.swen.oop.mokepon;

import java.util.Random;

// Represents the Wait skill, which restores energy and returns a random message
public class Wait extends Skill {

    private static final int ENERGY_COST = -2;

    public Wait() {
        super("Wait", ENERGY_COST);
    }

    // Restores the user's energy and selects a random battle log message
    @Override
    public String skillEffect(Combatant user, Combatant target) {

        user.useEnergy(getEnergyCost());

        String[] messages = {
                "They get a little more bored.",
                "They wonder if this is a good strategy.",
                "They think about what they will have for dinner."
        };

        Random random = new Random();
        int messageIndex = random.nextInt(messages.length);
        String logOutput = messages[messageIndex];

        return logOutput;

    }

}

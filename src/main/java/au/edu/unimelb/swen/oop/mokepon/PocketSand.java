package au.edu.unimelb.swen.oop.mokepon;

// Represents the Pocket Sand skill, which blinds the target for three turns.
public final class PocketSand extends Skill {
    private static final int ENERGY_COST = 4;

    public PocketSand() {
        super("Pocket Sand", ENERGY_COST);
    }

    @Override
    public String skillEffect(Combatant user, Combatant target) {

        user.useEnergy(getEnergyCost());
        int accuracy = user.getCurrentAccuracy();
        int dodge = target.getCurrentDodge();

        double accuracySquared = (double) accuracy * accuracy;
        double dodgeSquared = (double) dodge * dodge;

        double hitProbability = accuracySquared / (accuracySquared + dodgeSquared);
        boolean normalMiss = Math.random() >= hitProbability;

        if (normalMiss) {return "But they missed.";}

        double additionalMissProbability = user.getAdditionalMissProbability();

        boolean blindedMiss = Math.random() < additionalMissProbability;

        if (blindedMiss) {return "But they missed.";}
        target.addStatusEffect(new BlindedEffect());

        return "Pocket sand blinded " + target.getMokepon().getName()
            + "!" + System.lineSeparator()
                + "\tTheir targeted skills may miss for 3 turns.";

    }

}

package au.edu.unimelb.swen.oop.mokepon;

// Represents the Stun skill, which halves the target's damage
// for three turns.
public final class Stun extends Skill {

    private static final int ENERGY_COST = 4;

    public Stun() {
        super("Stun", ENERGY_COST);
    }

    // Spend energy, perform the targeted hit calculation, and stun the target
    // when the skill succeeds.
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

        target.addStatusEffect(new StunnedEffect());

        return target.getMokepon().getName() + " was stunned! Their damage is "
            + "halved for 3 turns.";

    }

}
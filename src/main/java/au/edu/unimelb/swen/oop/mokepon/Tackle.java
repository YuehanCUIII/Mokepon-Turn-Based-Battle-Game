package au.edu.unimelb.swen.oop.mokepon;

// Represents the Tackle skill and its damage behavior
public class Tackle extends Skill {

    private static final int ENERGY_COST = 5;
    private static final int FORCE_MULTIPLIER = 2;
    private static final int DAMAGE_SCALE = 50;

    public Tackle() {super("Tackle", ENERGY_COST);}

    // Uses energy, checks whether the attack hits, and applies extra damage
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

        int strength = user.getCurrentStrength();
        int defence = target.getCurrentDefence();

        int damage =  FORCE_MULTIPLIER * strength * DAMAGE_SCALE / defence;
        damage = user.modifyDamageForStatus(damage);

        target.takeDamage(damage);

        return "Hit " + target.getMokepon().getName()
            + " for " + damage + " damage!";

    }

}

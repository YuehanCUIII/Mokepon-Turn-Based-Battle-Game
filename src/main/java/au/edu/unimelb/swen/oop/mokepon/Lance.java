package au.edu.unimelb.swen.oop.mokepon;

// Represents the Lance skill, which damages the target and causes bleeding.
public final class Lance extends Skill {

    private static final int ENERGY_COST = 4;
    private static final int DAMAGE_SCALE = 50;
    private static final double STRENGTH_MULTIPLIER = 0.5;

    public Lance() {
        super("Lance", ENERGY_COST);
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

        if (normalMiss) {
            return "But they missed.";
        }

        double additionalMissProbability = user.getAdditionalMissProbability();
        boolean blindedMiss = Math.random() < additionalMissProbability;

        if (blindedMiss) {
            return "But they missed.";
        }

        int strength = user.getCurrentStrength();
        int defence = target.getCurrentDefence();

        double calculatedDamage =
            strength * STRENGTH_MULTIPLIER * DAMAGE_SCALE / defence;

        int damage = (int) calculatedDamage;
        damage = user.modifyDamageForStatus(damage);

        target.takeDamage(damage);
        target.addStatusEffect(new BleedingEffect(user));

        return "Hit " + target.getMokepon().getName()
            + " for " + damage + " damage! They started bleeding!";
    }
}


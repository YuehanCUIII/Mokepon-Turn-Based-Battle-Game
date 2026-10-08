package au.edu.unimelb.swen.oop.mokepon;

// Represents a temporary bleeding effect
// that damages a target for two turns.
public final class BleedingEffect extends StatusEffect {
    private static final int DURATION = 2;
    private static final int DAMAGE_SCALE = 50;
    private static final double STRENGTH_MULTIPLIER = 0.5;

    private final Combatant source;

    public BleedingEffect(Combatant source) {
        super("Bleeding", DURATION);

        if (source == null) {
            throw new IllegalArgumentException(
                "Bleeding source cannot be null.");
        }

        this.source = source;
    }

    // Apply bleeding damage at the end of a turn
    // and return its log message.
    @Override
    protected String performEndOfTurn(Combatant target) {
        if (target.isFainted()) {return "";}

        int damage = calculateBleedingDamage(target);

        damage = source.modifyDamageForStatus(damage);

        target.takeDamage(damage);

        String message = target.getMokepon().getName()
            + " took " + damage + " bleeding damage.";

        if (getRemainingTurns() == 1) {
            message = message + System.lineSeparator() + "The bleeding stopped.";
        }

        return message;
    }

    private int calculateBleedingDamage(Combatant target) {
        double modifiedStrength = source.getCurrentStrength() * STRENGTH_MULTIPLIER;
        double damage = modifiedStrength * DAMAGE_SCALE / target.getCurrentDefence();

        return (int) damage;
    }

    public Combatant getSource() {
        return source;
    }
}
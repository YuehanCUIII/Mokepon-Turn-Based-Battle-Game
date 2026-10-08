package au.edu.unimelb.swen.oop.mokepon;

// Represents a temporary stunned effect that halves damage for three turns.
public final class StunnedEffect extends StatusEffect {

    private static final int DURATION = 3;

    public StunnedEffect() {
        super("Stunned", DURATION);
    }

    @Override
    public int modifyDamage(int damage) {
        return damage / 2;
    }
}
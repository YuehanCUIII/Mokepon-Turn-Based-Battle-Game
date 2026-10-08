package au.edu.unimelb.swen.oop.mokepon;

// Represents a temporary blinded effect that increase the chance to miss.
public final class BlindedEffect extends StatusEffect {
    private static final int DURATION = 3;
    private static final double ADDITIONAL_MISS_PROBABILITY = 0.5;

    public BlindedEffect() {
        super("Blinded", DURATION);
    }

    @Override
    public double getAdditionalMissProbability() {
        return ADDITIONAL_MISS_PROBABILITY;
    }
}

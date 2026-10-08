package au.edu.unimelb.swen.oop.mokepon;

// Defines the shared duration and optional behaviour of temporary
// combat status effects.
public abstract class StatusEffect {

    private final String statusEffectName;
    private int remainingTurns;

    protected StatusEffect(String statusEffectName, int duration) {
        if (statusEffectName == null || statusEffectName.isBlank()) {
            throw new IllegalArgumentException(
                "Effect name cannot be null or blank.");
        }

        if (duration <= 0) {
            throw new IllegalArgumentException(
                "Effect duration must be positive.");
        }

        this.statusEffectName = statusEffectName;
        this.remainingTurns = duration;

    }


    // Check whether the status effect has no remaining turns.
    public boolean isExpired() {
        return remainingTurns <= 0;
    }

    // Return damage unchanged unless a subclass applies a status-effect modifier.
    public int modifyDamage(int damage) {
        return damage;
    }

    // Apply the effect's end-of-turn behaviour, decrease its remaining
    // duration by one turn, and return the resulting battle log message.
    public String endOfTurnReaction(Combatant target) {

        if (target == null) {
            throw new IllegalArgumentException(
                "Target cannot be null.");
        }

        String message = performEndOfTurn(target);

        remainingTurns--;

        return message;

    }

    protected String performEndOfTurn(Combatant target) {

        return "";

    }

    // Return the default additional miss probability for a non-blinding effect.
    public double getAdditionalMissProbability() {
        return 0.0;
    }

    public String getStatusEffectName() {
        return statusEffectName;
    }

    public int getRemainingTurns() {
        return remainingTurns;
    }

}
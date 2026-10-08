package au.edu.unimelb.swen.oop.mokepon;

import java.util.ArrayList;
import java.util.List;

// Stores and manages a Mokepon's changing values during battle.
public final class Combatant {

    private static final int MAX_BATTLE_STATISTIC = 100;

    private static final TerrainEffectCalculator COMBATANT_TERRAIN_CALCULATOR
        = new CombatantTerrainEffectCalculator();

    private final Mokepon mokepon;
    private final List<StatusEffect> statusEffects;

    private final int battleMaxHp;
    private final int battleMaxEnergy;
    private final int battleStrength;
    private final int battleAccuracy;
    private final int battleDefence;
    private final int battleDodge;

    private int currentHp;
    private int currentEnergy;
    private int currentStrength;
    private int currentAccuracy;
    private int currentDefence;
    private int currentDodge;

    private boolean baseStateRestored;

    public Combatant(Mokepon mokepon) {
        this(mokepon, 1.0);
    }

    public Combatant(Mokepon mokepon, TerrainType terrainType) {

        this(mokepon, calculateTerrainMultiplier(mokepon, terrainType));

    }

    private Combatant(Mokepon mokepon, double terrainMultiplier) {

        if (mokepon == null) {
            throw new IllegalArgumentException("Mokepon cannot be null.");
        }

        this.mokepon = mokepon;

        statusEffects = new ArrayList<>();

        battleMaxHp = COMBATANT_TERRAIN_CALCULATOR.terrainBonusHp(
            mokepon.getMaxHp(), terrainMultiplier);

        battleMaxEnergy = COMBATANT_TERRAIN_CALCULATOR.terrainBonusEnergy(
            mokepon.getMaxEnergy(), terrainMultiplier);

        battleStrength = COMBATANT_TERRAIN_CALCULATOR.terrainBonusStatistic(
            mokepon.getStrength(), terrainMultiplier);

        battleAccuracy = COMBATANT_TERRAIN_CALCULATOR.terrainBonusStatistic(
            mokepon.getAccuracy(), terrainMultiplier);

        battleDefence = COMBATANT_TERRAIN_CALCULATOR.terrainBonusStatistic(
            mokepon.getDefence(), terrainMultiplier);

        battleDodge = COMBATANT_TERRAIN_CALCULATOR.terrainBonusStatistic(
            mokepon.getDodge(), terrainMultiplier);

        // Initialize the combatant with full Hp and energy and statistics
        // adjusted according to the terrain effects.
        reset();

    }

    private static double calculateTerrainMultiplier(Mokepon mokepon,
        TerrainType terrainType) {

        return COMBATANT_TERRAIN_CALCULATOR.calculateMultiplier(mokepon, terrainType);

    }

    public void reset() {

        baseStateRestored = false;

        currentHp = battleMaxHp;
        currentEnergy = battleMaxEnergy;

        currentStrength = battleStrength;
        currentAccuracy = battleAccuracy;
        currentDefence = battleDefence;
        currentDodge = battleDodge;

        statusEffects.clear();

    }

    public void restoreBaseState() {

        baseStateRestored = true;

        currentHp = mokepon.getMaxHp();
        currentEnergy = mokepon.getMaxEnergy();

        currentStrength = mokepon.getStrength();
        currentAccuracy = mokepon.getAccuracy();
        currentDefence = mokepon.getDefence();
        currentDodge = mokepon.getDodge();

        statusEffects.clear();

    }

    public void takeDamage(int damage) {

        if (damage < 0) {
            throw new IllegalArgumentException(
                "Damage cannot be negative.");
        }

        currentHp = Math.max(0, currentHp - damage);

    }

    // Check whether the combatant has enough energy
    // to use a skill.
    public boolean canAfford(int energyCost) {
        return currentEnergy >= energyCost;
    }

    public void useEnergy(int energyCost) {

        currentEnergy = currentEnergy - energyCost;

        if (currentEnergy < 0) {
            currentEnergy = 0;
        }

        int maximumEnergy = getActiveMaximumEnergy();

        if (currentEnergy > maximumEnergy) {
            currentEnergy = maximumEnergy;
        }

    }

    public void restoreHp(int amount) {

        if (amount < 0) {
            throw new IllegalArgumentException(
                "HP restoration cannot be negative.");
        }

        currentHp = Math.min(currentHp + amount, getActiveMaximumHp());

    }

    public void restoreEnergy(int amount) {

        if (amount < 0) {
            throw new IllegalArgumentException(
                "Energy restoration cannot be negative.");
        }

        currentEnergy = Math.min(currentEnergy + amount,
            getActiveMaximumEnergy());

    }

    // Return the base maximum HP after the battle state
    // is restored; otherwise, return the terrain-adjusted HP limit.
    private int getActiveMaximumHp() {

        if (baseStateRestored) {
            return mokepon.getMaxHp();
        }

        return battleMaxHp;

    }

    // Return the base maximum energy after the battle state
    // is restored; otherwise, return the terrain-adjusted energy limit.
    private int getActiveMaximumEnergy() {

        if (baseStateRestored) {
            return mokepon.getMaxEnergy();
        }

        return battleMaxEnergy;

    }

    public int increaseStrength(int amount) {

        int oldValue = currentStrength;

        currentStrength = increaseStatistic(currentStrength, amount);

        return currentStrength - oldValue;

    }

    public int increaseAccuracy(int amount) {

        int oldValue = currentAccuracy;

        currentAccuracy = increaseStatistic(currentAccuracy, amount);

        return currentAccuracy - oldValue;

    }

    public int increaseDefence(int amount) {

        int oldValue = currentDefence;

        currentDefence = increaseStatistic(currentDefence, amount);

        return currentDefence - oldValue;

    }

    public int increaseDodge(int amount) {

        int oldValue = currentDodge;

        currentDodge = increaseStatistic(currentDodge, amount);

        return currentDodge - oldValue;

    }

    private int increaseStatistic(int currentValue, int amount) {

        if (amount < 0) {
            throw new IllegalArgumentException(
                "Statistic increase cannot be negative.");
        }

        return Math.min(currentValue + amount, MAX_BATTLE_STATISTIC);

    }

    // Replace an existing effect of the same type
    // before adding the new effect.
    public void addStatusEffect(StatusEffect statusEffect) {

        if (statusEffect == null) {
            throw new IllegalArgumentException(
                "Status effect cannot be null.");
        }

        statusEffects.removeIf(existingEffect -> existingEffect.getClass()
            == statusEffect.getClass()
        );

        statusEffects.add(statusEffect);

    }

    public int modifyDamageForStatus(int damage) {

        int modifiedDamage = damage;

        for (StatusEffect statusEffect : statusEffects) {
            modifiedDamage = statusEffect.modifyDamage(
                            modifiedDamage);
        }

        return modifiedDamage;

    }

    public double getAdditionalMissProbability() {

        double probability = 0.0;

        for (StatusEffect statusEffect : statusEffects) {
            probability =
                Math.max(probability, statusEffect.getAdditionalMissProbability());
        }

        return probability;

    }

    // Apply lingering bleeding effects
    // and collect their battle log messages.
    public List<String> processEndOfTurnEffects() {

        List<String> messages = new ArrayList<>();

        for (StatusEffect effect : statusEffects) {
            if (effect instanceof BleedingEffect) {
                String message = effect.endOfTurnReaction(this);

                if (!message.isBlank()) {
                    messages.add(message);
                }
            }
        }

        // Remove expired effects, but keep an expired stun until lingering
        // damage has finished, so it can still modify that damage.
        statusEffects.removeIf(effect -> effect.isExpired()
            && !(effect instanceof StunnedEffect));

        return messages;

    }

    // Update the duration of temporary status effects
    // after this combatant's action.
    public void finishAction() {

        for (StatusEffect effect : statusEffects) {
            if (effect instanceof StunnedEffect || effect instanceof BlindedEffect) {
                effect.endOfTurnReaction(this);
            }
        }

        statusEffects.removeIf(effect -> effect.isExpired()
            && !(effect instanceof StunnedEffect));

    }

    public void removeExpiredEffects() {
        statusEffects.removeIf(StatusEffect::isExpired);
    }

    public boolean isFainted() {
        return currentHp == 0;
    }

    // Return the base maximum HP after the battle state is restored;
    // otherwise, return the terrain-adjusted maximum.
    public int getDisplayMaxHp() {

        if (baseStateRestored) {
            return mokepon.getMaxHp();
        }

        return battleMaxHp;

    }

    // Return the base maximum energy after the battle state is restored;
    // otherwise, return the terrain-adjusted maximum.
    public int getDisplayMaxEnergy() {

        if (baseStateRestored) {
            return mokepon.getMaxEnergy();
        }

        return battleMaxEnergy;

    }

    public Mokepon getMokepon() {
        return mokepon;
    }

    public int getBattleMaxHp() {
        return battleMaxHp;
    }

    public int getBattleMaxEnergy() {
        return battleMaxEnergy;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public int getCurrentEnergy() {
        return currentEnergy;
    }

    public int getCurrentStrength() {
        return currentStrength;
    }

    public int getCurrentAccuracy() {
        return currentAccuracy;
    }

    public int getCurrentDefence() {
        return currentDefence;
    }

    public int getCurrentDodge() {
        return currentDodge;
    }

    public List<StatusEffect> getStatusEffects() {
        return List.copyOf(statusEffects);
    }
}
package au.edu.unimelb.swen.oop.mokepon;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Manages battle turns, skills, items, status effects, logs and outcomes.
public final class Battle {
    private final PlayerGameState playerGameState;

    private final Combatant player;
    private final Combatant enemy;

    private final List<Skill> playerSkills;
    private final List<Skill> enemySkills;

    private final Random random;
    private final StringBuilder battleLog;

    private BattleResult result;

    private final List<BattleObserver> observers;

    // Creates a battle with the selected player Mokepon
    // and the supplied enemy on the encounter terrain.
    public Battle(PlayerGameState playerGameState, Mokepon enemyMokepon,
        TerrainType encounterTerrain) {

        if (playerGameState == null) {
            throw new IllegalArgumentException("Player game state cannot be null.");
        }

        if (enemyMokepon == null) {
            throw new IllegalArgumentException("Enemy Mokepon cannot be null.");
        }

        if (encounterTerrain == null) {
            throw new IllegalArgumentException("Encounter terrain cannot be null.");
        }

        this.playerGameState = playerGameState;

        player = new Combatant(playerGameState.getSelectedMokepon(), encounterTerrain);
        enemy = new Combatant(enemyMokepon, encounterTerrain);

        playerSkills = SkillFactory.createSkills(player.getMokepon().getSkills());
        enemySkills = SkillFactory.createSkills(enemy.getMokepon().getSkills());

        random = new Random();
        battleLog = new StringBuilder();
        observers = new ArrayList<>();

        initializeBattleState();
    }

    private void initializeBattleState() {
        result = BattleResult.IN_PROGRESS;

        battleLog.setLength(0);

        battleLog.append("Player chose %s. Began a fight against enemy %s!".formatted(
            player.getMokepon().getName(), enemy.getMokepon().getName()));
    }

    public void usePlayerSkill(int skillIndex) {
        if (result != BattleResult.IN_PROGRESS) {
            return;
        }

        if (skillIndex < 0 || skillIndex >= playerSkills.size()) {
            return;
        }

        Skill playerSkill = playerSkills.get(skillIndex);

        if (!playerSkill.canUseEffect(player)) {
            return;
        }

        battleLog.append("\n\nPlayer's %s used %s!\n".formatted(
            player.getMokepon().getName(), playerSkill.getName()));

        String playerMessage = playerSkill.skillEffect(player, enemy);

       // End the player's action
       // and update the duration of temporary effects.
        player.finishAction();

        battleLog.append("\t").append(playerMessage);

        if (enemy.isFainted()) {
            declarePlayerWin();

            // Notify the screen about the completed battle.
            notifyObservers();
            return;
        }

        useEnemySkill();

        // End the battle immediately if the enemy's skill
        // defeats the player.
        if (player.isFainted()) {
            declarePlayerLoss();
            notifyObservers();
            return;
        }

        resolveLingeringEffects();

        player.removeExpiredEffects();
        enemy.removeExpiredEffects();

        // Notify the screen after the complete battle turn.
        notifyObservers();
    }

    private void useEnemySkill() {

        List<Skill> affordableSkills = new ArrayList<>();

        for (Skill skill : enemySkills) {
            if (skill.canUseEffect(enemy)) {
                affordableSkills.add(skill);
            }
        }

        int skillIndex = random.nextInt(affordableSkills.size());

        Skill enemySkill = affordableSkills.get(skillIndex);

        battleLog.append("\nEnemy %s used %s!\n".formatted(
            enemy.getMokepon().getName(), enemySkill.getName()));

        String enemyMessage = enemySkill.skillEffect(enemy, player);

        // End the enemy's action
        // and update the duration of temporary effects.
        enemy.finishAction();

        battleLog.append("\t").append(enemyMessage);
    }

    private void resolveLingeringEffects() {
        appendEffectMessages(enemy.processEndOfTurnEffects());

        if (enemy.isFainted()) {
            declarePlayerWin();
            return;
        }

        appendEffectMessages(player.processEndOfTurnEffects());

        if (player.isFainted()) {
            declarePlayerLoss();
        }
    }

    private void appendEffectMessages(List<String> messages) {
        for (String message : messages) {
            battleLog.append("\n").append(message);
        }
    }

    public boolean useItem(ItemType itemType) {
        if (result != BattleResult.IN_PROGRESS) {
            return false;
        }

        if (itemType == null) {
            throw new IllegalArgumentException("Item type cannot be null.");
        }

        Inventory inventory = playerGameState.getInventory();

        if (!inventory.use(itemType)) {
            return false;
        }

        switch (itemType) {
            case HEALTH:
                applyHealthTonic();
                break;

            case COFFEE:
                applyCoffee();
                break;

            case POISON:
                applyPoison();
                break;

            default: throw new IllegalArgumentException(
                "Unknown item type: " + itemType);
        }

        // Notify the screen after the inventory and battle state change.
        notifyObservers();

        return true;
    }

    private void applyHealthTonic() {
        player.restoreHp(player.getBattleMaxHp());

        battleLog.append("\n\nYou used your Health Tonic on ");

        battleLog.append(player.getMokepon().getName());

        battleLog.append(". It healed you to max hp!");
    }

    private void applyCoffee() {
        player.restoreEnergy(player.getBattleMaxEnergy());

        battleLog.append("\n\nYou used your Coffee on ");

        battleLog.append(player.getMokepon().getName());

        battleLog.append(". It restored all your energy!");
    }

    private void applyPoison() {
        int damage = enemy.getCurrentHp() - 1;

        enemy.takeDamage(damage);

        battleLog.append("\n\nYou used your Poison on ");

        battleLog.append(enemy.getMokepon().getName());

        battleLog.append(". It devastated them!");
    }

    private void declarePlayerWin() {
        result = BattleResult.PLAYER_WIN;

        playerGameState.recordWin();

        battleLog.append("\n\n\nEnemy's %s fainted!".formatted(
            enemy.getMokepon().getName()));

        battleLog.append("\nYou win\n");
    }

    private void declarePlayerLoss() {
        result = BattleResult.PLAYER_LOSE;

        battleLog.append("\n\n\nPlayer's %s fainted!".formatted(
            player.getMokepon().getName()));

        battleLog.append("\nYou lose\n");
    }

    // Register an observer that responds to battle-state changes.
    public void addObserver(BattleObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException(
                    "Battle observer cannot be null."
            );
        }

        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    // Stop sending battle-state notifications to an observer.
    public void removeObserver(BattleObserver observer) {
        observers.remove(observer);
    }

    // Notify all observers that the battle interface should be refreshed.
    private void notifyObservers() {
        for (BattleObserver observer : List.copyOf(observers)) {
            observer.onBattleStateChanged();
        }
    }

    public void restorePlayerAfterBattle() {
        player.restoreBaseState();
    }

    public Combatant getPlayer() {
        return player;
    }

    public Combatant getEnemy() {
        return enemy;
    }

    public List<Skill> getPlayerSkills() {
        return List.copyOf(playerSkills);
    }

    public String getBattleLog() {
        return battleLog.toString();
    }

    public Inventory getInventory() {
        return playerGameState.getInventory();
    }

    public BattleResult getResult() {
        return result;
    }
}
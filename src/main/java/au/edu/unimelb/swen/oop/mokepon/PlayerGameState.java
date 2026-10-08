package au.edu.unimelb.swen.oop.mokepon;

// Stores the player's current game state, which includes
// selected Mokepon, inventory, and number of won fights.
public final class PlayerGameState {

    private final Mokepon selectedMokepon;
    private final Inventory inventory;
    private int fightCount;

    public PlayerGameState(Mokepon selectedMokepon) {

        if (selectedMokepon == null) {
            throw new IllegalArgumentException(
                "Selected Mokepon cannot be null.");
        }

        this.selectedMokepon = selectedMokepon;
        inventory = new Inventory();
        fightCount = 0;

    }

    public void recordWin() {
        fightCount++;
    }

    public Mokepon getSelectedMokepon() {
        return selectedMokepon;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public int getFightCount() {
        return fightCount;
    }

}
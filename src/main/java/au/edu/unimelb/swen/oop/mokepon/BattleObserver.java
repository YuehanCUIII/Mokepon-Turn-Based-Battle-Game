package au.edu.unimelb.swen.oop.mokepon;

// Receives notifications when the battle state changes.
public interface BattleObserver {

    void onBattleStateChanged();

}
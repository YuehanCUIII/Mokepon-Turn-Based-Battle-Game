package au.edu.unimelb.swen.oop.mokepon;

// Defines how terrain changes a Mokepon's battle statistics.
public interface TerrainEffectCalculator {

    double calculateMultiplier(Mokepon mokepon, TerrainType terrainType);

    int terrainBonusHp(int baseValue, double multiplier);

    int terrainBonusEnergy(int baseValue, double multiplier);

    int terrainBonusStatistic(int baseValue, double multiplier);
}
package au.edu.unimelb.swen.oop.mokepon;


// Defines how terrain effects adjust a combatant's battle statistics.
public final class CombatantTerrainEffectCalculator implements TerrainEffectCalculator {

        private static final double ADVANTAGE_MULTIPLIER = 1.5;
        private static final double DISADVANTAGE_MULTIPLIER = 0.5;

        private static final int MAX_HP = 1000;
        private static final int MAX_ENERGY = 100;
        private static final int MAX_STATISTIC = 100;

        @Override
        public double calculateMultiplier(Mokepon mokepon, TerrainType terrainType) {

            if (mokepon == null) {
                throw new IllegalArgumentException(
                    "Mokepon cannot be null.");
            }

            if (terrainType == null) {
                throw new IllegalArgumentException(
                    "Terrain type cannot be null."
                );
            }

            MokeponType type = mokepon.getType();

            if (hasTerrainAdvantage(type, terrainType)) {
                return ADVANTAGE_MULTIPLIER;
            }

            if (hasTerrainDisadvantage(type, terrainType)) {
                return DISADVANTAGE_MULTIPLIER;
            }

            return 1.0;

        }

        @Override
        public int terrainBonusHp(int baseValue, double multiplier) {

            int adjustedValue = (int) Math.round(baseValue * multiplier);

            return Math.clamp(adjustedValue, 1, MAX_HP);

        }

        @Override
        public int terrainBonusEnergy(int baseValue, double multiplier) {

            int adjustedValue = (int) Math.round(baseValue * multiplier);

            return Math.clamp(adjustedValue, 1, MAX_ENERGY);

        }

        @Override
        public int terrainBonusStatistic(int baseValue, double multiplier) {

            int adjustedValue = (int) Math.round(baseValue * multiplier);

            return Math.clamp(adjustedValue, 1, MAX_STATISTIC);

        }

        private boolean hasTerrainAdvantage(MokeponType type,
            TerrainType terrainType) {

            if (type == MokeponType.LIGHTNING) {
                return terrainType == TerrainType.GRASS;
            }

            if (type == MokeponType.WATER) {
                return terrainType == TerrainType.WATER;
            }

            if (type == MokeponType.FIRE) {
                return terrainType == TerrainType.FOREST;
            }

            if (type == MokeponType.ICE) {
                return terrainType == TerrainType.ROCKS;
            }

            return false;

        }

        private boolean hasTerrainDisadvantage(MokeponType type,
            TerrainType terrainType) {

            if (type == MokeponType.LIGHTNING) {
                return terrainType == TerrainType.FOREST;
            }

            if (type == MokeponType.WATER) {
                return terrainType == TerrainType.ROCKS;
            }

            if (type == MokeponType.FIRE) {
                return terrainType == TerrainType.WATER;
            }

            if (type == MokeponType.ICE) {
                return terrainType == TerrainType.GRASS;
            }

            return false;

        }

}


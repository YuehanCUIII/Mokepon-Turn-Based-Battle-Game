package au.edu.unimelb.swen.oop.mokepon;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Selects an enemy based on the marker type
// and encounter terrain.
public final class EnemySelector {

    private final List<Mokepon> mokepons;
    private final Random random;

    public EnemySelector(List<Mokepon> mokepons) {

        if (mokepons == null || mokepons.isEmpty()) {
            throw new IllegalArgumentException(
                "Mokepon list cannot be null or empty.");
        }

        this.mokepons = List.copyOf(mokepons);
        this.random = new Random();

    }

    public Mokepon selectEnemy(MarkerType markerType, TerrainType terrainType) {

        List<Mokepon> candidates
            = findTerrainCandidates(markerType, terrainType);

        if (candidates.isEmpty()) {
            throw new IllegalStateException(
                "No suitable enemy Mokepon is available.");
        }

        int selectedIndex = random.nextInt(candidates.size());

        return candidates.get(selectedIndex);

    }

    // Find all Mokepon that are suitable for the marker and terrain.
    private List<Mokepon> findTerrainCandidates(MarkerType markerType,
        TerrainType terrainType) {

        List<Mokepon> candidates = new ArrayList<>();

        for (Mokepon mokepon : mokepons) {
            if (isSuitableForMarker(mokepon, markerType, terrainType)) {
                candidates.add(mokepon);
            }
        }

        return candidates;

    }

    private boolean isSuitableForMarker(Mokepon mokepon,
        MarkerType markerType, TerrainType terrainType) {

        if (markerType == MarkerType.RANDOM) {
            return true;
        }

        if (markerType == MarkerType.STRONG) {
            return hasTerrainAdvantage(
                mokepon.getType(), terrainType);
        }

        return hasTerrainDisadvantage(mokepon.getType(),
            terrainType);

    }

    private boolean hasTerrainAdvantage(MokeponType mokeponType, TerrainType terrainType) {

        if (mokeponType == MokeponType.LIGHTNING) {
            return terrainType == TerrainType.GRASS;
        }

        if (mokeponType == MokeponType.WATER) {
            return terrainType == TerrainType.WATER;
        }

        if (mokeponType == MokeponType.FIRE) {
            return terrainType == TerrainType.FOREST;
        }

        if (mokeponType == MokeponType.ICE) {
            return terrainType == TerrainType.ROCKS;
        }

        return false;

    }

    private boolean hasTerrainDisadvantage(MokeponType mokeponType, TerrainType terrainType) {

        if (mokeponType == MokeponType.LIGHTNING) {
            return terrainType == TerrainType.FOREST;
        }

        if (mokeponType == MokeponType.WATER) {
            return terrainType == TerrainType.ROCKS;
        }

        if (mokeponType == MokeponType.FIRE) {
            return terrainType == TerrainType.WATER;
        }

        if (mokeponType == MokeponType.ICE) {
            return terrainType == TerrainType.GRASS;
        }

        return false;

    }

}
package au.edu.unimelb.swen.oop.mokepon;

import java.util.List;

// Stores the single shared collection of Mokepon, map,
// and asset-path data loaded for the game.
public final class GameData {

    private static GameData instance;

    private final List<Mokepon> mokepons;
    private final MapData mapData;
    private final PathCollection pathCollection;



    private GameData(List<Mokepon> mokepons,
        MapData mapData, PathCollection pathCollection) {

        if (mokepons == null) {
            throw new IllegalArgumentException(
                "Mokepon list cannot be null.");
        }

        if (mokepons.isEmpty()) {
            throw new IllegalArgumentException(
                "Mokepon list cannot be empty.");
        }

        if (mapData == null) {
            throw new IllegalArgumentException(
                "Map data cannot be null.");
        }

        if (pathCollection == null) {
            throw new IllegalArgumentException(
                "Path collection cannot be null.");
        }

        this.mokepons = List.copyOf(mokepons);
        this.mapData = mapData;
        this.pathCollection = pathCollection;

    }

    // Creates and returns the single shared GameData instance.
    public static GameData initialize(List<Mokepon> mokepons,
        MapData mapData, PathCollection pathCollection) {

        if (instance != null) {
            throw new IllegalStateException(
                    "Game data has already been initialized."
            );
        }

        instance = new GameData(mokepons, mapData, pathCollection);

        return instance;

    }

    // Returns the single shared GameData instance.
    public static GameData getInstance() {
        if (instance == null) {
            throw new IllegalStateException(
                    "Game data has not been initialized."
            );
        }

        return instance;
    }

    public List<Mokepon> getMokepons() {
        return mokepons;
    }

    public MapData getMapData() {
        return mapData;
    }

    public PathCollection getPathCollection() {
        return pathCollection;
    }

}
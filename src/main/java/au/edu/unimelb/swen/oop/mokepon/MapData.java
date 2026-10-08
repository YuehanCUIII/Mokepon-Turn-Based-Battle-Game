package au.edu.unimelb.swen.oop.mokepon;

import java.util.List;

// Stores the terrain grid, player start, exit, markers, and mystery boxes.
public final class MapData {

    public static final int MAP_SIZE = 20;
    private final TerrainType[][] terrains;

    private final Position playerStartingPosition;
    private final Position exitPosition;

    private final List<MapObject<MarkerType>> markers;
    private final List<MapObject<ItemType>> mysteryBoxes;

    public MapData(TerrainType[][] terrains, Position playerStartingPosition,
        Position exitPosition, List<MapObject<MarkerType>> markers,
            List<MapObject<ItemType>> mysteryBoxes) {

        if (playerStartingPosition == null) {
            throw new IllegalArgumentException(
                "Player starting position cannot be null.");
        }

        if (exitPosition == null) {
            throw new IllegalArgumentException(
                "Exit position cannot be null.");
        }

        this.terrains = copyTerrains(terrains);
        this.playerStartingPosition = playerStartingPosition;
        this.exitPosition = exitPosition;
        this.markers = List.copyOf(markers);
        this.mysteryBoxes = List.copyOf(mysteryBoxes);

    }

    // Check whether a position is within the map boundaries.
    public boolean isInside(Position position) {

        if (position == null) {
            return false;
        }

        return position.getX() >= 0 && position.getX() < MAP_SIZE
            && position.getY() >= 0 && position.getY() < MAP_SIZE;

    }

    public TerrainType getTerrainAt(Position position) {

        if (!isInside(position)) {
            throw new IllegalArgumentException(
                "Position is outside the map: " + position);
        }

        return terrains[position.getY()][position.getX()];

    }

    private TerrainType[][] copyTerrains(TerrainType[][] sourceTerrains) {

        if (sourceTerrains == null || sourceTerrains.length != MAP_SIZE) {
            throw new IllegalArgumentException(
                "The map must contain 20 rows.");
        }

        TerrainType[][] copiedTerrains = new TerrainType[MAP_SIZE][MAP_SIZE];

        for (int row = 0; row < MAP_SIZE; row++) {
            if (sourceTerrains[row] == null
                || sourceTerrains[row].length != MAP_SIZE) {
                    throw new IllegalArgumentException(
                        "Each map row must contain 20 columns.");
            }

            for (int column = 0; column < MAP_SIZE; column++) {
                TerrainType terrain = sourceTerrains[row][column];
                if (terrain == null) {
                    throw new IllegalArgumentException(
                        "Terrain cannot be null.");
                }
                copiedTerrains[row][column] = terrain;
            }
        }

        return copiedTerrains;

    }

    public Position getPlayerStartingPosition() {
        return playerStartingPosition;
    }

    public Position getExitPosition() {
        return exitPosition;
    }

    public List<MapObject<MarkerType>> getMarkers() {
        return markers;
    }

    public List<MapObject<ItemType>> getMysteryBoxes() {
        return mysteryBoxes;
    }

}

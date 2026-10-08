package au.edu.unimelb.swen.oop.mokepon;

import java.util.Map;

// Stores the image paths and colours required to display game elements.
public final class PathCollection {

    private final Map<MokeponType, String> typeImagePaths;
    private final Map<TerrainType, String> terrainImagePaths;
    private final Map<Direction, String> movementButtonImagePaths;
    private final Map<MarkerType, String> markerImagePaths;
    private final Map<MarkerType, String> markerColours;
    private final Map<ItemType, String> itemImagePaths;

    private final String playerImagePath;
    private final String mysteryBoxImagePath;
    private final String exitImagePath;
    private final String exitColour;

    public PathCollection(
            Map<MokeponType, String> typeImagePaths,
            Map<TerrainType, String> terrainImagePaths,
            Map<Direction, String> movementButtonImagePaths,
            Map<MarkerType, String> markerImagePaths,
            Map<MarkerType, String> markerColours,
            Map<ItemType, String> itemImagePaths,
            String playerImagePath,
            String mysteryBoxImagePath,
            String exitImagePath,
            String exitColour) {

        this.typeImagePaths = Map.copyOf(typeImagePaths);
        this.terrainImagePaths = Map.copyOf(terrainImagePaths);
        this.movementButtonImagePaths = Map.copyOf(movementButtonImagePaths);
        this.markerImagePaths = Map.copyOf(markerImagePaths);
        this.markerColours = Map.copyOf(markerColours);
        this.itemImagePaths = Map.copyOf(itemImagePaths);
        this.playerImagePath = playerImagePath;
        this.mysteryBoxImagePath = mysteryBoxImagePath;
        this.exitImagePath = exitImagePath;
        this.exitColour = exitColour;

    }

    public String getTypeImagePath(MokeponType mokeponType) {

        return typeImagePaths.get(mokeponType);

    }

    public String getTerrainImagePath(TerrainType terrainType) {

        return terrainImagePaths.get(terrainType);

    }

    public String getMovementButtonImagePath(Direction direction) {

        return movementButtonImagePaths.get(direction);

    }

    public String getMarkerImagePath(MarkerType markerType) {

        return markerImagePaths.get(markerType);

    }

    public String getMarkerColour(MarkerType markerType) {

        return markerColours.get(markerType);

    }

    public String getItemImagePath(ItemType itemType) {

        return itemImagePaths.get(itemType);

    }

    public String getPlayerImagePath() {

        return playerImagePath;

    }

    public String getMysteryBoxImagePath() {

        return mysteryBoxImagePath;

    }

    public String getExitImagePath() {

        return exitImagePath;

    }

    public String getExitColour() {

        return exitColour;

    }

}



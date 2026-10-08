package au.edu.unimelb.swen.oop.mokepon;

// Defines each terrain's map character and whether it is walkable.
public enum TerrainType {

    BARRIER('B', false),
    FOREST('F', true),
    GRASS('G', true),
    OCEAN('O', false),
    PATH('P', true),
    ROCKS('R', true),
    WATER('W', true);

    private final char mapCharacter;
    private final boolean walkable;

    TerrainType(char mapCharacter, boolean walkable) {

        this.mapCharacter = mapCharacter;
        this.walkable = walkable;

    }

    public boolean isWalkable() {
        return walkable;
    }

    // Maps each supported terrain character to a terrain type and records
    // whether the player may move onto that terrain.
    public static TerrainType fromMapCharacter(char mapCharacter) {

        for (TerrainType terrainType : values()) {
            if (terrainType.mapCharacter == mapCharacter) {
                return terrainType;
            }
        }

        throw new IllegalArgumentException(
            "Unknown terrain character: " + mapCharacter);

    }

    public char getMapCharacter() {
        return mapCharacter;
    }

}

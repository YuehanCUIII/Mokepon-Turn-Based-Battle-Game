package au.edu.unimelb.swen.oop.mokepon;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

// Loads the Mokepon, map, and asset-path data from game properties.
public final class GameDataLoader {

    private GameDataLoader() {}

    public static GameData load(Properties properties) {

        if (properties == null) {
            throw new IllegalArgumentException("Properties cannot be null.");
        }

        List<Mokepon> mokepons = MokeponLoader.load(properties);

        MapData mapData = MapDataLoader.load(properties);

        PathCollection pathCollection = loadPathCollection(properties);

        return GameData.initialize(mokepons, mapData, pathCollection);

    }

    private static PathCollection
        loadPathCollection(Properties properties) {

        Map<MokeponType, String> typeImagePaths
            = loadTypeImagePaths(properties);

        Map<TerrainType, String> terrainImagePaths
            = loadTerrainImagePaths(properties);

        Map<Direction, String> movementButtonImagePaths
             = loadMovementButtonImagePaths(properties);

        Map<MarkerType, String> markerImagePaths
            = loadMarkerImagePaths(properties);

        Map<MarkerType, String> markerColours
            = loadMarkerColours(properties);

        Map<ItemType, String> itemImagePaths
            = loadItemImagePaths(properties);

        String playerImagePath
            = properties.getProperty("map.player.image");

        String mysteryBoxImagePath
            = properties.getProperty("map.items.image");

        String exitImagePath
            = properties.getProperty("map.exit.image");

        String exitColour
            = properties.getProperty("map.exit.colour");

        return new PathCollection(typeImagePaths, terrainImagePaths,
            movementButtonImagePaths, markerImagePaths, markerColours,
            itemImagePaths, playerImagePath, mysteryBoxImagePath,
            exitImagePath, exitColour);

    }

    private static Map<MokeponType, String>
        loadTypeImagePaths(Properties properties) {

        Map<MokeponType, String> paths = new EnumMap<>(MokeponType.class);

        paths.put(MokeponType.FIRE,
            properties.getProperty("mokepon.type.fire"));

        paths.put(MokeponType.ICE,
            properties.getProperty("mokepon.type.ice"));

        paths.put(MokeponType.WATER,
            properties.getProperty("mokepon.type.water"));

        paths.put(MokeponType.LIGHTNING,
            properties.getProperty("mokepon.type.lightning"));

        return paths;

    }

    private static Map<TerrainType, String>
        loadTerrainImagePaths(Properties properties) {

        Map<TerrainType, String> paths = new EnumMap<>(TerrainType.class);

        paths.put(TerrainType.BARRIER,
            properties.getProperty("map.tiles.images.barrier"));

        paths.put(TerrainType.FOREST,
            properties.getProperty("map.tiles.images.forest"));

        paths.put(TerrainType.GRASS,
            properties.getProperty("map.tiles.images.grass"));

        paths.put(TerrainType.OCEAN,
            properties.getProperty("map.tiles.images.ocean"));

        paths.put(TerrainType.PATH,
            properties.getProperty("map.tiles.images.path"));

        paths.put(TerrainType.ROCKS,
            properties.getProperty("map.tiles.images.rocks"));

        paths.put(TerrainType.WATER,
            properties.getProperty("map.tiles.images.water"));

        return paths;

    }

    private static Map<Direction, String>
        loadMovementButtonImagePaths(Properties properties) {

        Map<Direction, String> paths = new EnumMap<>(Direction.class);

        paths.put(Direction.UP,
            properties.getProperty("map.buttons.up"));

        paths.put(Direction.DOWN,
            properties.getProperty("map.buttons.down"));

        paths.put(Direction.LEFT,
            properties.getProperty("map.buttons.left"));

        paths.put(Direction.RIGHT,
            properties.getProperty("map.buttons.right"));

        return paths;

    }

    private static Map<MarkerType, String>
        loadMarkerImagePaths(Properties properties) {

        Map<MarkerType, String> paths = new EnumMap<>(MarkerType.class);

        paths.put(MarkerType.RANDOM,
            properties.getProperty("map.mokeponRandom.image"));

        paths.put(MarkerType.STRONG,
            properties.getProperty("map.mokeponStrong.image"));

        paths.put(MarkerType.WEAK,
            properties.getProperty("map.mokeponWeak.image"));

        return paths;

    }

    private static Map<MarkerType, String>
        loadMarkerColours(Properties properties) {

        Map<MarkerType, String> colours = new EnumMap<>(MarkerType.class);

        colours.put(MarkerType.RANDOM,
            properties.getProperty("map.mokeponRandom.colour"));

        colours.put(MarkerType.STRONG,
            properties.getProperty("map.mokeponStrong.colour"));

        colours.put(MarkerType.WEAK,
            properties.getProperty("map.mokeponWeak.colour"));

        return colours;

    }

    private static Map<ItemType, String>
        loadItemImagePaths(Properties properties) {

        Map<ItemType, String> paths = new EnumMap<>(ItemType.class);

        paths.put(ItemType.HEALTH,
            properties.getProperty("items.heal"));

        paths.put(ItemType.COFFEE,
            properties.getProperty("items.coffee"));

        paths.put(ItemType.POISON,
            properties.getProperty("items.poison"));

        return paths;

    }

}
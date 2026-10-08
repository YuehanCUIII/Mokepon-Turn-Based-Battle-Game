package au.edu.unimelb.swen.oop.mokepon;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

// Loads terrain, positions, markers, and mystery boxes from game properties.
public final class MapDataLoader {

    private MapDataLoader() {}

    public static MapData load(Properties properties) {

        TerrainType[][] terrains = loadTerrains(properties);

        Position playerStartingPosition = parsePosition(properties.getProperty(
            "map.player.startingPos"));
        Position exitPosition = parsePosition(properties.getProperty(
            "map.exit.location"));

        List<MapObject<MarkerType>> markers = loadMarkers(properties);
        List<MapObject<ItemType>> mysteryBoxes = loadMysteryBoxes(properties);

        return new MapData(terrains, playerStartingPosition, exitPosition,
            markers, mysteryBoxes);

    }

    private static TerrainType[][] loadTerrains(Properties properties) {

        TerrainType[][] terrains = new TerrainType[MapData.MAP_SIZE][MapData.MAP_SIZE];

        for (int row = 0; row < MapData.MAP_SIZE; row++) {
            String rowText = properties.getProperty("map.tiles." + row);

            for (int column = 0; column < MapData.MAP_SIZE; column++) {
                char mapCharacter = rowText.charAt(column);
                terrains[row][column] = TerrainType.fromMapCharacter(mapCharacter);
            }
        }

        return terrains;

    }

    private static List<MapObject<MarkerType>> loadMarkers(Properties properties) {

        List<MapObject<MarkerType>> markers = new ArrayList<>();

        markers.addAll(loadMarkerGroup(properties,
            "map.mokeponRandom.", MarkerType.RANDOM));

        markers.addAll(loadMarkerGroup(properties,
            "map.mokeponStrong.", MarkerType.STRONG));

        markers.addAll(loadMarkerGroup(properties,
            "map.mokeponWeak.", MarkerType.WEAK));

        return markers;

    }

    private static List<MapObject<MarkerType>> loadMarkerGroup(Properties properties,
        String prefix, MarkerType markerType) {

        List<MapObject<MarkerType>> markers = new ArrayList<>();

        for (int index = 0; ; index++) {
            String locationText = properties.getProperty(prefix + index);

            if (locationText == null) {
                break;
            }

            Position position = parsePosition(locationText);
            markers.add(new MapObject<>(position, markerType));
        }

        return markers;

    }

    private static List<MapObject<ItemType>> loadMysteryBoxes(Properties properties) {

        List<MapObject<ItemType>> mysteryBoxes = new ArrayList<>();

        for (int index = 0; ; index++) {
            String prefix = "map.items." + index + ".";
            String typeText = properties.getProperty(prefix + "type");

            if (typeText == null) {
                break;
            }

            ItemType itemType = ItemType.valueOf(typeText);
            Position position = parsePosition(properties.getProperty(prefix + "location"));

            mysteryBoxes.add(new MapObject<>(position, itemType));

        }
        return mysteryBoxes;
    }

    private static Position parsePosition(String positionText) {

        String[] coordinates = positionText.split(",");
        int x = Integer.parseInt(coordinates[0]);
        int y = Integer.parseInt(coordinates[1]);

        return new Position(x, y);

    }

}
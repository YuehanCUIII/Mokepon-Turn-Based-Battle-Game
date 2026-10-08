package au.edu.unimelb.swen.oop.mokepon;

import java.util.ArrayList;
import java.util.List;

// Manages player movement, encounters, mystery boxes, and the exit
// in the overworld.
public final class Overworld {

    private final MapData mapData;
    private final PlayerGameState playerGameState;
    private final EnemySelector enemySelector;

    private final List<MapObject<MarkerType>> markers;
    private final List<MapObject<ItemType>> mysteryBoxes;

    private Position playerPosition;
    private Position positionBeforeEncounter;

    private MapObject<MarkerType> currentMarker;
    private Mokepon currentEnemy;
    private TerrainType encounterTerrain;

    private ItemType lastCollectedItem;

    public Overworld(MapData mapData, PlayerGameState playerGameState,
        EnemySelector enemySelector) {

        if (mapData == null) {
            throw new IllegalArgumentException(
                "Map data cannot be null.");
        }

        if (playerGameState == null) {
            throw new IllegalArgumentException(
                "Player game state cannot be null.");
        }

        if (enemySelector == null) {
            throw new IllegalArgumentException(
                "Enemy selector cannot be null.");
        }

        this.mapData = mapData;
        this.playerGameState = playerGameState;
        this.enemySelector = enemySelector;

        playerPosition = mapData.getPlayerStartingPosition();

        markers = new ArrayList<>(mapData.getMarkers());

        mysteryBoxes = new ArrayList<>(mapData.getMysteryBoxes());

    }

    // Move the player one tile and report any resulting map interaction.
    public MoveResult movePlayer(Direction direction) {

        if (direction == null) {
            throw new IllegalArgumentException(
                "Direction cannot be null.");
        }

        Position destination = playerPosition.moveTo(direction);

        if (!canMoveTo(destination)) {
            return MoveResult.BLOCKED;
        }

        Position previousPosition = playerPosition;

        playerPosition = destination;

        MapObject<ItemType> mysteryBox =
            findMysteryBoxAt(playerPosition);

        if (mysteryBox != null) {
            collectMysteryBox(mysteryBox);
            return MoveResult.ITEM_COLLECTED;
        }

        MapObject<MarkerType> marker = findMarkerAt(playerPosition);

        if (marker != null) {
            beginEncounter(marker, previousPosition);
            return MoveResult.ENCOUNTERED;
        }

        if (playerPosition.equals(mapData.getExitPosition())) {
            return MoveResult.EXIT_REACHED;
        }

        return MoveResult.MOVED;
    }

    // Check whether the player can move one tile in the given direction.
    public boolean canMove(Direction direction) {
        if (direction == null) {
            return false;
        }

        Position destination = playerPosition.moveTo(direction);

        return canMoveTo(destination);

    }

    // Check whether a map position is inside the map and walkable.
    private boolean canMoveTo(Position position) {

        if (!mapData.isInside(position)) {
            return false;
        }

        TerrainType terrain = mapData.getTerrainAt(position);

        return terrain.isWalkable();

    }

    // Record the encounter and select an enemy for the marker and terrain.
    private void beginEncounter(MapObject<MarkerType> marker, Position previousPosition) {

        currentMarker = marker;

        positionBeforeEncounter = previousPosition;

        encounterTerrain = mapData.getTerrainAt(marker.getPosition());

        currentEnemy = enemySelector.selectEnemy(marker.getType(), encounterTerrain);

    }

    public void runAwayFromEncounter() {

        if (positionBeforeEncounter != null) {
            playerPosition = positionBeforeEncounter;
        }

        clearCurrentEncounter();

    }

    public void completeEncounterVictory() {

        if (currentMarker != null) {
            markers.remove(currentMarker);
        }

        currentMarker = null;
        positionBeforeEncounter = null;
        encounterTerrain = null;

    }

    // Clear all temporary data associated with the current encounter.
    private void clearCurrentEncounter() {

        currentMarker = null;
        currentEnemy = null;
        encounterTerrain = null;
        positionBeforeEncounter = null;

    }

    private MapObject<MarkerType> findMarkerAt(Position position) {

        for (MapObject<MarkerType> marker : markers) {
            if (marker.getPosition().equals(position)) {
                return marker;
            }
        }

        return null;

    }

    private MapObject<ItemType> findMysteryBoxAt(Position position) {

        for (MapObject<ItemType> mysteryBox : mysteryBoxes) {
            if (mysteryBox.getPosition().equals(position)) {
                return mysteryBox;
            }
        }

        return null;

    }

    // Add the box's item to the inventory and remove the collected box.
    private void collectMysteryBox(MapObject<ItemType> mysteryBox) {

        lastCollectedItem = mysteryBox.getType();

        playerGameState.getInventory().add(lastCollectedItem);

        mysteryBoxes.remove(mysteryBox);

    }

    public Position getPlayerPosition() {
        return playerPosition;
    }

    public Mokepon getCurrentEnemy() {
        return currentEnemy;
    }

    public TerrainType getEncounterTerrain() {
        return encounterTerrain;
    }

    public ItemType getLastCollectedItem() {
        return lastCollectedItem;
    }

    public List<MapObject<MarkerType>> getMarkers() {
        return List.copyOf(markers);
    }

    public List<MapObject<ItemType>> getMysteryBoxes() {
        return List.copyOf(mysteryBoxes);
    }

}
package au.edu.unimelb.swen.oop.mokepon;

import java.util.Objects;

// Represents an immutable x-y coordinate on the overworld map.
public final class Position {

    private final int x;
    private final int y;

    public Position(int x, int y) {

        this.x = x;
        this.y = y;

    }

    // Return the player's new position after moving one tile
    // in the specified direction.
    public Position moveTo(Direction direction) {

        return new Position(x + direction.getChangeX(),
            y + direction.getChangeY());

    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    // Allows the map system to compare coordinates and
    // determine whether the player has reached the exit,
    // a Mokepon marker, or a mystery box.
    @Override
    public boolean equals(Object otherObject) {

        if (this == otherObject) {
            return true;
        }

        if (!(otherObject instanceof Position)) {
            return false;
        }

        Position otherPosition = (Position) otherObject;

        return x == otherPosition.x && y == otherPosition.y;
    }

    // Generate the same hash code for positions with equal coordinates,
    // allowing them to work correctly in hash-based collections.
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return x + "," + y;
    }
}
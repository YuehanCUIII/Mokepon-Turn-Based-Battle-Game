package au.edu.unimelb.swen.oop.mokepon;

// Represents a positioned map object whose generic type identifies
// whether it is a Mokepon marker or an inventory item.
public final class MapObject<T> {

    private final Position position;
    private final T type;

    public MapObject(Position position, T type) {

        if (position == null) {
            throw new IllegalArgumentException(
                "Position cannot be null.");
        }

        if (type == null) {
            throw new IllegalArgumentException(
                "Map object type cannot be null.");
        }

        this.position = position;
        this.type = type;

    }

    public Position getPosition() {
        return position;
    }

    public T getType() {
        return type;
    }

}
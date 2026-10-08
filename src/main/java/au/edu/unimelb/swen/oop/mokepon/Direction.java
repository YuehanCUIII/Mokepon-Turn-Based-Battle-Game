package au.edu.unimelb.swen.oop.mokepon;

// Defines the coordinate changes for each possible movement direction.
public enum Direction {

    UP(0, -1),
    DOWN(0, 1),
    LEFT(-1, 0),
    RIGHT(1, 0);

    private final int changeX;
    private final int changeY;

    Direction(int changeX, int changeY) {

        this.changeX = changeX;
        this.changeY = changeY;

    }

    public int getChangeX() {
        return changeX;
    }

    public int getChangeY() {
        return changeY;
    }

}

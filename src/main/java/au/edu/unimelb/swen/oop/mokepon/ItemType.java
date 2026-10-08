package au.edu.unimelb.swen.oop.mokepon;

// Defines the available item types and their display names.
public enum ItemType {

    HEALTH("Health Tonic"),
    POISON("Poison"),
    COFFEE("Coffee");

    private final String itemName;

    ItemType(String itemName) {this.itemName = itemName;}

    public String getItemName() {
        return itemName;
    }

}
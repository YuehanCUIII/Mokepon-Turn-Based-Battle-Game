package au.edu.unimelb.swen.oop.mokepon;

import java.util.EnumMap;
import java.util.Map;

// Stores and updates the quantity of each item owned by the player.
public final class Inventory {

    private final Map<ItemType, Integer> quantities;

    public Inventory() {

        quantities = new EnumMap<>(ItemType.class);

        for (ItemType itemType : ItemType.values()) {
            quantities.put(itemType, 0);
        }

    }

    public void add(ItemType itemType) {

        validateItemType(itemType);

        int currentQuantity = getQuantity(itemType);

        quantities.put(itemType, currentQuantity + 1);

    }

    public boolean use(ItemType itemType) {

        validateItemType(itemType);

        int currentQuantity = getQuantity(itemType);

        if (currentQuantity <= 0) {
            return false;
        }

        quantities.put(itemType, currentQuantity - 1);

        return true;

    }

    public int getQuantity(ItemType itemType) {

        validateItemType(itemType);

        return quantities.get(itemType);

    }

    private void validateItemType(ItemType itemType) {

        if (itemType == null) {
            throw new IllegalArgumentException("Item type cannot be null.");
        }
    }

}
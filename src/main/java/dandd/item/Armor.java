package dandd.item;

public class Armor {
    private final ArmorType type;
    private int durability;

    public Armor(ArmorType type) {
        this(type, type.getMaxDurability());
    }

    public Armor(ArmorType type, int durability) {
        if (durability <= 0 || durability > type.getMaxDurability()) {
            throw new IllegalArgumentException("durability must be between 1 and " + type.getMaxDurability());
        }
        this.type = type;
        this.durability = durability;
    }

    public ArmorType getType() { return type; }
    public int getDurability() { return durability; }

    public boolean isBroken() {
        return durability == 0;
    }

    public int absorb(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("damage must not be negative");
        }
        if (damage <= durability) {
            durability -= damage;
            return 0;
        }
        int rest = damage - durability;
        durability = 0;
        return rest;
    }
}

package dandd.item;
import dandd.i18n.Message;

public enum Equipment {
    RUSTY_DAGGER(Slot.WEAPON, 3, 40),
    IRON_SWORD(Slot.WEAPON, 7, 120),
    STEEL_AXE(Slot.WEAPON, 12, 300),
    HERO_SWORD(Slot.WEAPON, 20, 700);

    public enum Slot { WEAPON, ARMOR }

    private final Slot slot;
    private final int bonus;
    private final int price;

    Equipment(Slot slot, int bonus, int price) {
        this.slot = slot;
        this.bonus = bonus;
        this.price = price;
    }

    public Message title() {
        return Message.of("equipment." + name());
    }

    public Slot getSlot() { return slot; }
    public int getBonus() { return bonus; }
    public int getPrice() { return price; }
}

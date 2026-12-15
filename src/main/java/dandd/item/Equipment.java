package dandd.item;

public enum Equipment {
    RUSTY_DAGGER("Ржавый кинжал", Slot.WEAPON, 3, 40),
    IRON_SWORD("Железный меч", Slot.WEAPON, 7, 120),
    STEEL_AXE("Стальной топор", Slot.WEAPON, 12, 300),
    HERO_SWORD("Меч героя", Slot.WEAPON, 20, 700);

    public enum Slot { WEAPON, ARMOR }

    private final String title;
    private final Slot slot;
    private final int bonus;
    private final int price;

    Equipment(String title, Slot slot, int bonus, int price) {
        this.title = title;
        this.slot = slot;
        this.bonus = bonus;
        this.price = price;
    }

    public String getTitle() { return title; }
    public Slot getSlot() { return slot; }
    public int getBonus() { return bonus; }
    public int getPrice() { return price; }
}

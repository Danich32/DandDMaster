package dandd.item;

import dandd.buff.Buff;



public enum TavernItem {
    BREAD("Хлеб", 5, 10, null),
    STEW("Похлёбка", 15, 30, null),
    ROAST("Жаркое", 35, 70, null),
    ALE("Крепкий эль", 20, 5, new Buff("Эль", 5, 0, 3)),
    HERBAL_TEA("Травяной настой", 25, 10, new Buff("Настой", 0, 3, 3)),
    RAGE_POTION("Зелье ярости", 45, 0, new Buff("Ярость", 10, 0, 3)),
    STONE_POTION("Зелье стойкости", 45, 0, new Buff("Стойкость", 0, 6, 3)),
    HERO_FEAST("Пир героя", 80, 100, new Buff("Пир", 8, 5, 5));

    private final String title;
    private final int price;
    private final int healAmount;
    private final Buff buff;

    TavernItem(String title, int price, int healAmount, Buff buff) {
        this.title = title;
        this.price = price;
        this.healAmount = healAmount;
        this.buff = buff;
    }

    public String getTitle() { return title; }
    public int getPrice() { return price; }
    public int getHealAmount() { return healAmount; }
    public Buff getBuff() { return buff; }
    public boolean hasBuff() { return buff != null; }
}
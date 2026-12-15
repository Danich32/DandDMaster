package dandd.item;

public enum ArmorType {
    LEATHER("Кожаная броня", 1, 100, 50),
    CHAINMAIL("Кольчуга", 2, 250, 100),
    BRONZE("Бронзовая броня", 3, 500, 150),
    IRON("Железная броня", 4, 900, 220),
    STEEL("Стальная броня", 5, 1500, 300),
    MITHRIL("Мифриловая броня", 6, 2500, 450);

    private final String title;
    private final int level;
    private final int price;
    private final int maxDurability;

    ArmorType(String title, int level, int price, int maxDurability) {
        this.title = title;
        this.level = level;
        this.price = price;
        this.maxDurability = maxDurability;
    }

    public String getTitle() { return  title; }
    public int getLevel() { return level; }
    public int getPrice() { return price; }
    public int getMaxDurability() { return maxDurability; }
}
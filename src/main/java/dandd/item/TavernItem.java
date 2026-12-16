package dandd.item;

import dandd.buff.ArmorBuff;
import dandd.buff.Buff;
import dandd.buff.DamageBuff;
import dandd.buff.RegenBuff;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public enum TavernItem {
    BREAD("Хлеб", 5, 10, null),
    STEW("Похлёбка", 15, 30, null),
    ROAST("Жаркое", 35, 70, null),
    ALE("Крепкий эль", 20, 5, () -> new DamageBuff("ale", 5, 3)),
    HERBAL_TEA("Травяной настой", 25, 10, () -> new DamageBuff("rage", 3, 3)),
    RAGE_POTION("Зелье ярости", 45, 0, () -> new DamageBuff("rage", 10, 3)),
    STONE_POTION("Зелье стойкости", 45, 0, () -> new ArmorBuff("stone", 6, 3)),
    REGEN_POTION("Зелье регенерации", 35, 0, () -> new RegenBuff("regen", 8, 4)),
    HERO_FEAST("Пир героя", 80, 100,
                       () -> new DamageBuff("feast_damage", 8, 5),
                        () -> new ArmorBuff("feast_armor", 5, 5));

    private final String title;
    private final int price;
    private final int healAmount;
    private final List<Supplier<Buff>> buffFactories;

    TavernItem(String title, int price, int healAmount, Supplier<Buff>... buffFactories) {
        this.title = title;
        this.price = price;
        this.healAmount = healAmount;
        this.buffFactories = List.of(buffFactories);
    }

    public String getTitle() { return title; }
    public int getPrice() { return price; }
    public int getHealAmount() { return healAmount; }

    public boolean hasBuffs() {
        return !buffFactories.isEmpty();
    }

    public List<Buff> createBuffs() {
        List<Buff> buffs = new ArrayList<>();
        for (Supplier<Buff> factory : buffFactories) {
            buffs.add(factory.get());
        }
        return buffs;
    }
}

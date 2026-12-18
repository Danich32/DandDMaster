package dandd.item;

import dandd.buff.ArmorBuff;
import dandd.buff.Buff;
import dandd.buff.DamageBuff;
import dandd.buff.RegenBuff;
import dandd.i18n.Message;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public enum TavernItem {
    BREAD(5, 10),
    STEW(15, 30),
    ROAST(35, 70),
    ALE(20, 5, () -> new DamageBuff("ale", 5, 3)),
    HERBAL_TEA(25, 10, () -> new DamageBuff("herbal_tea", 3, 3)),
    RAGE_POTION(45, 0, () -> new DamageBuff("rage", 10, 3)),
    STONE_POTION(45, 0, () -> new ArmorBuff("stone", 6, 3)),
    REGEN_POTION(35, 0, () -> new RegenBuff("regen", 8, 4)),
    HERO_FEAST(80, 100,
                       () -> new DamageBuff("feast_damage", 8, 5),
                        () -> new ArmorBuff("feast_armor", 5, 5));

    private final int price;
    private final int healAmount;
    private final List<Supplier<Buff>> buffFactories;

    @SafeVarargs
    TavernItem(int price, int healAmount, Supplier<Buff>... buffFactories) {
        this.price = price;
        this.healAmount = healAmount;
        this.buffFactories = List.of(buffFactories);
    }

    public Message title() {
        return Message.of("item." + name());
    }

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

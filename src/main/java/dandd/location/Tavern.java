package dandd.location;

import dandd.buff.ArmorBuff;
import dandd.buff.Buff;
import dandd.buff.DamageBuff;
import dandd.buff.RegenBuff;
import dandd.entity.Hero;
import dandd.item.TavernItem;

import java.util.ArrayList;
import java.util.List;

public class Tavern implements Location {

    // Бесплатный отдых лечит только до этой доли от максимума здоровья (в процентах)
    private static final int REST_PERCENT = 30;

    @Override
    public String getName() {
        return "Харчевня Жирный Гоблин";
    }

    @Override
    public String getDescription() {
        return "Уютно, пахнет жареным мясом и потом.\n\n" +
               "🍞 Хлеб (+10 HP)\n" +
               "🍲 Похлёбка (+30 HP)\n" +
               "🍖 Жаркое (+70 HP)\n" +
               "🍺 Эль (+5 HP, +5 урон на 3 тика)\n" +
               "🍵 Настой (+10 HP, +3 броня на 3 тика)\n" +
               "🧪 Зелье ярости (+10 урон на 3 тика)\n" +
               "🛡️ Зелье стойкости (+6 броня на 3 тика)\n" +
               "👑 Пир героя (+100 HP, +8 урон, +5 броня на 5 тиков)\n" +
               "🛋️ Отдых на лавке (лечит до 30% HP)";
    }

    @Override
    public List<Action> getActions(Hero hero) {
        List<Action> actions = new ArrayList<>();
        for (TavernItem item : TavernItem.values()) {
            String title = item.getTitle() + " (" + item.getPrice() + " з.)";
            actions.add(new SimpleAction(title, h -> buy(h, item)));
        }
        actions.add(new SimpleAction("Отдохнуть на лавке", this::rest));
        return actions;
    }

    private ActionResult buy(Hero hero, TavernItem item) {
        if (!item.hasBuffs() && hero.getHealth() >= hero.getMaxHealth()) {
            return ActionResult.fail("Ты и так полон сил, еда тебе не нужна");
        }
        if (!hero.spendMoney(item.getPrice())) {
            return ActionResult.fail("Не хватает золота: нужно " + item.getPrice());
        }

        int healed = hero.heal(item.getHealAmount());
        List<Buff> buffs = item.createBuffs();
        for (Buff buff : buffs) {
            hero.addBuff(buff);
        }

        String message = "Ты купил: " + item.getTitle();
        if (item.getHealAmount() > 0) {
            message += " Восстановлено " + healed + " HP";
        }
        if (item.hasBuffs()) {
            message += " Эффект: " + effectText(buffs);
        }
        return ActionResult.ok(message);
    }

    private ActionResult rest(Hero hero) {
        int limit = hero.getMaxHealth() * REST_PERCENT / 100;
        if (hero.getHealth() >= limit) {
            return ActionResult.fail("Тебе и так хватает сил, уйди с лавки");
        }
        int healed = hero.heal(limit - hero.getHealth());
        return ActionResult.ok("Ты отдохнул на лавке. Восстановлено " + healed + " HP");
    }

    private static String describe(TavernItem item) {
        List<String> parts = new ArrayList<>();
        if (item.getHealAmount() > 0) {
            parts.add("+" + item.getHealAmount() + " HP");
        }
        if (item.hasBuffs()) {
            List<Buff> buffs = item.createBuffs();
            int ticks = 0;
            for (Buff buff : buffs) {
                ticks = Math.max(ticks, buff.remainingTicks());
            }
            parts.add(effectText(buffs) + ", срок " + ticks + " (вылазки/бои)");
        }
        return String.join("; ", parts);
    }

    private static String effectText(List<Buff> buffs) {
        List<String> parts = new ArrayList<>();
        for (Buff buff : buffs) {
            parts.add(describeBuff(buff));
        }
        return String.join(", ", parts);
    }

    private static String describeBuff(Buff buff) {
        if (buff instanceof DamageBuff damage) {
            return "+" + damage.getBonus() + " к урону";
        }
        if (buff instanceof ArmorBuff armor) {
            return "защита " + armor.getReduction();
        }
        if (buff instanceof RegenBuff regen) {
            return "+" + regen.getHealPerTick() + " HP за тик";
        }
        return buff.key();
    }
}

package dandd.location;

import dandd.entity.Hero;
import dandd.item.Armor;
import dandd.item.ArmorType;
import dandd.item.Equipment;

import java.util.ArrayList;
import java.util.List;

public class Forge implements Location {

    @Override
    public String getName() {
        return "Кузня";
    }

    @Override
    public String getDescription() {
        return "Жарко, звенит металл. Здесь продают броню и оружие.\n\n" +
                "🛡️ Броня (дает прочность):\n" +
                "🧥 Кожаная (+50)\n" +
                "⛓️ Кольчуга (+100)\n" +
                "🥉 Бронзовая (+150)\n" +
                "🛡️ Железная (+220)\n" +
                "⚔️ Стальная (+300)\n" +
                "✨ Мифриловая (+450)\n\n" +
                "🗡️ Оружие (добавляет урон):\n" +
                "🔪 Ржавый кинжал (+3)\n" +
                "⚔️ Железный меч (+7)\n" +
                "🪓 Стальной топор (+12)\n" +
                "👑 Меч героя (+20)";
    }

    @Override
    public List<Action> getActions(Hero hero) {
        List<Action> actions = new ArrayList<>();

        for (ArmorType type : ArmorType.values()) {
            String title = type.getTitle() + " (" + type.getPrice() + " з.)";
            actions.add(new SimpleAction(title, h -> buyArmor(h, type)));
        }

        for (Equipment item : Equipment.values()) {
            if (item.getSlot() != Equipment.Slot.WEAPON) {
                continue;
            }
            String title = item.getTitle() + " (" + item.getPrice() + " з.)";
            actions.add(new SimpleAction(title, h -> buyWeapon(h, item)));
        }
        return actions;
    }

    private ActionResult buyArmor(Hero hero, ArmorType type) {
        if (!hero.spendMoney(type.getPrice())) {
            return ActionResult.fail("Не хватает золота: нужно " + type.getPrice());
        }
        boolean replaced = hero.getArmor() != null;
        hero.equipArmor(new Armor(type));

        String message = "Ты купил и надел: " + type.getTitle();
        if (replaced) {
            message += " Старая броня заменена";
        }
        return ActionResult.ok(message);
    }

    private ActionResult buyWeapon(Hero hero, Equipment item) {
        Equipment current = hero.getWeapon();
        if (current != null && item.getBonus() <= current.getBonus()) {
            return ActionResult.fail("У тебя уже есть оружие не хуже");
        }
        if (!hero.spendMoney(item.getPrice())) {
            return ActionResult.fail("Не хватает золота: нужно " + item.getPrice());
        }
        hero.equipWeapon(item);
        return ActionResult.ok("Ты купил и взял в руки: " + item.getTitle());
    }
}

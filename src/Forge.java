import java.util.ArrayList;
import java.util.List;

class Forge implements Location {

    @Override
    public String getName() {
        return "Кузня";
    }

    @Override
    public String getDescription() {
        return "Жарко, звенит металл. Здесь продают оружие и броню.";
    }

    @Override
    public List<Action> getActions(Hero hero) {
        List<Action> actions = new ArrayList<>();

        for (ArmorType type : ArmorType.values()) {
            String title = type.getTitle() + " — " + type.getPrice() + " золота (прочность " + type.getMaxDurability() + ")";
            actions.add(new SimpleAction(title, h -> buyArmor(h, type)));
        }

        for (Equipment item : Equipment.values()) {
            if (item.getSlot() != Equipment.Slot.WEAPON) {
                continue;
            }
            String title = item.getTitle() + " — " + item.getPrice() + " золота (+" + item.getBonus() + " к урону)";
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

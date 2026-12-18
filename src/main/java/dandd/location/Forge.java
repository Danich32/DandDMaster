package dandd.location;

import dandd.entity.Hero;
import dandd.i18n.Message;
import dandd.item.Armor;
import dandd.item.ArmorType;
import dandd.item.Equipment;

import java.util.ArrayList;
import java.util.List;

public class Forge implements Location {

    @Override
    public Message getName() {
        return Message.of("location.forge.name");
    }

    @Override
    public Message getDescription() {
        return Message.of("location.forge.description");
    }

    @Override
    public List<Action> getActions(Hero hero) {
        List<Action> actions = new ArrayList<>();

        for (ArmorType type : ArmorType.values()) {
            Message title = Message.of("forge.armor.title", type.title(), type.getPrice(), type.getMaxDurability());
            actions.add(new SimpleAction(title, h -> buyArmor(h, type)));
        }

        for (Equipment item : Equipment.values()) {
            if (item.getSlot() != Equipment.Slot.WEAPON) {
                continue;
            }
            Message title = Message.of("forge.weapon.title", item.title(), item.getPrice(), item.getBonus());
            actions.add(new SimpleAction(title, h -> buyWeapon(h, item)));
        }
        return actions;
    }

    private ActionResult buyArmor(Hero hero, ArmorType type) {
        if (!hero.spendMoney(type.getPrice())) {
            return ActionResult.fail(Message.of("common.notEnoughGold", type.getPrice()));
        }
        boolean replaced = hero.getArmor() != null;
        hero.equipArmor(new Armor(type));

        List<Message> lines = new ArrayList<>();
        lines.add(Message.of("forge.boughtArmor", type.title()));
        if (replaced) {
            lines.add(Message.of("forge.armorReplaced"));
        }
        return ActionResult.ok(lines);
    }


    private ActionResult buyWeapon(Hero hero, Equipment item) {
        Equipment current = hero.getWeapon();
        if (current != null && item.getBonus() <= current.getBonus()) {
            return ActionResult.fail(Message.of("forge.weaponNotBetter"));
        }
        if (!hero.spendMoney(item.getPrice())) {
            return ActionResult.fail(Message.of("common.notEnoughGold", item.getPrice()));
        }
        hero.equipWeapon(item);
        return ActionResult.ok(Message.of("forge.boughtWeapon", item.title()));
    }
}
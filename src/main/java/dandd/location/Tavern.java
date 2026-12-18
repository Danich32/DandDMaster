package dandd.location;

import dandd.buff.Buff;
import dandd.entity.Hero;
import dandd.i18n.Message;
import dandd.item.TavernItem;

import java.util.ArrayList;
import java.util.List;

public class Tavern implements Location {

    // Бесплатный отдых лечит только до этой доли от максимума здоровья (в процентах)
    private static final int REST_PERCENT = 30;

    @Override
    public Message getName() {
        return Message.of("location.tavern.name");
    }

    @Override
    public Message getDescription() {
        return Message.of("location.tavern.description");
    }

    @Override
    public List<Action> getActions(Hero hero) {
        List<Action> actions = new ArrayList<>();
        for (TavernItem item : TavernItem.values()) {
            Message title = Message.of("tavern.item.title", item.title(), item.getPrice(), describe(item));
            actions.add(new SimpleAction(title, h -> buy(h, item)));
        }
        actions.add(new SimpleAction(Message.of("tavern.rest.title", REST_PERCENT), this::rest));
        return actions;
    }

    private ActionResult buy(Hero hero, TavernItem item) {
        if (!item.hasBuffs() && hero.getHealth() >= hero.getMaxHealth()) {
            return ActionResult.fail(Message.of("tavern.full"));
        }
        if (!hero.spendMoney(item.getPrice())) {
            return ActionResult.fail(Message.of("common.notEnoughGold", item.getPrice()));
        }

        int healed = hero.heal(item.getHealAmount());
        List<Buff> buffs = item.createBuffs();
        for (Buff buff : buffs) {
            hero.addBuff(buff);
        }

        List<Message> lines = new ArrayList<>();
        lines.add(Message.of("tavern.bought", item.title()));
        if (item.getHealAmount() > 0) {
            lines.add(Message.of("tavern.healed", healed));
        }
        if (!buffs.isEmpty()) {
            lines.add(Message.of("tavern.effect", describeAll(buffs)));
        }
        return ActionResult.ok(lines);

    }

    private ActionResult rest(Hero hero) {
        int limit = hero.getMaxHealth() * REST_PERCENT / 100;
        if (hero.getHealth() >= limit) {
            return ActionResult.fail(Message.of("tavern.rest.fail"));
        }
        int healed = hero.heal(limit - hero.getHealth());
        return ActionResult.ok(Message.of("tavern.rest.ok", healed));
    }

    private static Message describe(TavernItem item) {
        if (!item.hasBuffs()) {
            return Message.of("tavern.desc.heal", item.getHealAmount());
        }
        List<Buff> buffs = item.createBuffs();
        int ticks = 0;
        for (Buff buff : buffs) {
            ticks = Math.max(ticks, buff.remainingTicks());
        }
        if (item.getHealAmount() > 0) {
            return Message.of("tavern.desc.healAndBuffs", item.getHealAmount(), describeAll(buffs), ticks);
        }
        return Message.of("tavern.desc.buffs", describeAll(buffs), ticks);
    }

    private static List<Message> describeAll(List<Buff> buffs) {
        List<Message> descriptions = new ArrayList<>();
        for (Buff buff : buffs) {
            descriptions.add(buff.describe());
        }
        return descriptions;
    }
}
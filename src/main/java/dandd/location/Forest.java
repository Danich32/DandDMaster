package dandd.location;

import dandd.entity.DamageResult;
import dandd.entity.Hero;
import dandd.i18n.Message;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Forest implements Location {

    private static final int MIN_MONEY = 5;
    private static final int MAX_MONEY = 12;
    private static final int MIN_EXP = 5;
    private static final int MAX_EXP = 10;
    private static final int MIN_DAMAGE = 15;
    private static final int MAX_DAMAGE = 25;

    private final Random random;

    public Forest() {
        this(new Random());
    }

    public Forest(Random random) {
        this.random = random;
    }

    @Override
    public Message getName() {
        return Message.of("location.forest.name");
    }

    @Override
    public Message getDescription() {
        return Message.of("location.forest.description");
    }

    @Override
    public List<Action> getActions(Hero hero) {
        Action expedition = new SimpleAction(Message.of("forest.title", MIN_DAMAGE, MAX_DAMAGE), this::expedition);
        return List.of(expedition);
    }

    private ActionResult expedition(Hero hero) {
        //пока здоровья больше максимального урона, лес не может убить героя
        if (hero.getHealth() <= MAX_DAMAGE) {
            return ActionResult.fail(Message.of("forest.weak"));
        }

        int money = randomBetween(MIN_MONEY, MAX_MONEY);
        int exp = randomBetween(MIN_EXP, MAX_EXP);
        int damage = randomBetween(MIN_DAMAGE, MAX_DAMAGE);

        DamageResult hit = hero.takeDamage(damage);
        hero.earnMoney(money);
        int levels = hero.addExp(exp);
        hero.tickBuffs();

        List<Message> lines = new ArrayList<>();
        lines.add(Message.of("forest.back"));
        lines.add(Message.of("forest.found", money, exp));
        if (hit.absorbed() > 0) {
            lines.add(Message.of("forest.lost.absorbed", hit.healthLost(), hit.absorbed()));
        } else {
            lines.add(Message.of("forest.lost", hit.healthLost()));
        }
        if (hit.armorBroken()) {
            lines.add(Message.of("forest.armorBroken"));
        }
        if (levels > 0) {
            lines.add(Message.of("common.levelUp", hero.getLevel()));
        }
        return ActionResult.ok(lines);
    }

    private int randomBetween(int min, int max) {
        return min + random.nextInt(max - min + 1);
    }
}

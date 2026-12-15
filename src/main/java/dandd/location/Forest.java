package dandd.location;

import dandd.entity.DamageResult;
import dandd.entity.Hero;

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
    public String getName() {
        return "Тёмный лес";
    }

    @Override
    public String getDescription() {
         return "Густые деревья, под ногами шуршит листва.\n\n" +
               "🌲 Ты можешь отправиться на вылазку.\n" +
               "💰 Награда: 5–12 золота и 5–10 опыта.\n" +
               "🩸 Риск: ты потеряешь 15–25 здоровья (броня смягчит удар).";
    }

    @Override
    public List<Action> getActions(Hero hero) {
        Action expedition = new SimpleAction("Отправиться на вылазку", this::expedition);
        return List.of(expedition);
    }

    private ActionResult expedition(Hero hero) {
        //пока здоровья больше максимального урона, лес не может убить героя
        if (hero.getHealth() <= MAX_DAMAGE) {
            return ActionResult.fail("Ты слишком слаб для вылазки, подлечись в харчевне.");
        }

        int money = randomBetween(MIN_MONEY, MAX_MONEY);
        int exp = randomBetween(MIN_EXP, MAX_EXP);
        int damage = randomBetween(MIN_DAMAGE, MAX_DAMAGE);

        DamageResult hit = hero.takeDamage(damage);
        hero.earnMoney(money);
        int levels = hero.addExp(exp);
        hero.tickBuffs();

        StringBuilder sb = new StringBuilder("Ты вернулся из леса.");
        sb.append("\nНайдено: +").append(money).append(" золота, +").append(exp).append(" опыта.");
        sb.append("\nПотеряно здоровья: ").append(hit.healthLost());
        if (hit.absorbed() > 0) {
            sb.append(" (броня поглотила ").append(hit.absorbed()).append(")");
        }
        sb.append(".");
        if (hit.armorBroken()) {
            sb.append("\nТвоя броня сломалась!");
        }
        if (levels > 0) {
            sb.append("\nНовый уровень: ").append(hero.getLevel()).append("!");
        }
        return ActionResult.ok(sb.toString());
    }

    private int randomBetween(int min, int max) {
        return min + random.nextInt(max - min + 1);
    }
}

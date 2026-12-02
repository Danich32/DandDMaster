import java.util.ArrayList;
import java.util.List;

class Tavern implements Location {

    // Бесплатный отдых лечит только до этой доли от максимума здоровья (в процентах)
    private static final int REST_PERCENT = 30;

    @Override
    public String getName() {
        return "Харчевня Жирный Гоблин»";
    }

    @Override
    public String getDescription() {
        return "Уютно, пахнет жареным мясом и потом.";
    }

    @Override
    public List<Action> getActions(Hero hero) {
        List<Action> actions = new ArrayList<>();
        for (TavernItem item : TavernItem.values()) {
            String title = item.getTitle() + " — " + item.getPrice() + " золота (" + describe(item) + ")";
            actions.add(new SimpleAction(title, h -> buy(h, item)));
        }
        actions.add(new SimpleAction("Отдохнуть на лавке (бесплатно, лечит до " + REST_PERCENT + "% здоровья)", this::rest));
        return actions;
    }

    private ActionResult buy(Hero hero, TavernItem item) {
        if (!item.hasBuff() && hero.getHealth() >= hero.getMaxHealth()) {
            return ActionResult.fail("Ты и так полон сил, еда тебе не нужна");
        }
        if (!hero.spendMoney(item.getPrice())) {
            return ActionResult.fail("Не хватает золота: нужно " + item.getPrice());
        }

        int healed = hero.heal(item.getHealAmount());
        if (item.hasBuff()) {
            //копия: бафф в TavernItem общий для всех, а tick() его изменяет
            hero.addBuff(item.getBuff().copy());
        }

        String message = "Ты купил: " + item.getTitle();
        if (item.getHealAmount() > 0) {
            message += " Восстановлено " + healed + " HP";
        }
        if (item.hasBuff()) {
            message += " Эффект: " + item.getBuff().describe();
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

    // Краткое описание товара для меню
    private static String describe(TavernItem item) {
        List<String> parts = new ArrayList<>();
        if (item.getHealAmount() > 0) {
            parts.add("+" + item.getHealAmount() + " HP");
        }
        if (item.hasBuff()) {
            Buff buff = item.getBuff();
            parts.add(buff.describe() + ", срок " + buff.getRemainingTicks() + " (вылазки/бои)");
        }
        return String.join("; ", parts);
    }
}

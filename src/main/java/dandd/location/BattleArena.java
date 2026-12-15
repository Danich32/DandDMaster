package dandd.location;

import dandd.entity.DamageResult;
import dandd.entity.EnemyType;
import dandd.entity.Hero;

import java.util.ArrayList;
import java.util.List;

public class BattleArena implements Location {

    @Override
    public String getName() {
        return "Арена";
    }

    @Override
    public String getDescription() {
         return "На арене тебя ждут враги. Победа даёт награду, поражение стоит тебе брони.\n\n" +
                 "🐀 Крыса — 15 золота, 15 опыта\n" +
                 "👺 Гоблин — 50 золота, 30 опыта\n" +
                 "👹 Орк — 120 золота, 70 опыта\n" +
                 "🧟 Тролль — 300 золота, 150 опыта";
    }

    @Override
    public List<Action> getActions(Hero hero) {
        List<Action> actions = new ArrayList<>();
        for (EnemyType type : EnemyType.values()) {
            String title = type.getTitle() + " (HP " + type.getMaxHealth() + ", урон " + type.getDamage() + ")";
            actions.add(new SimpleAction(title, h -> fight(h, type)));
        }
        return actions;
    }

    private ActionResult fight(Hero hero, EnemyType type) {
        Hero enemy = type.createEnemy();
        StringBuilder log = new StringBuilder();
        log.append("Бой: ").append(hero.getName()).append(" против ").append(enemy.getName()).append("\n");

        int round = 1;
        while (true) {
            DamageResult hit = hero.attack(enemy);
            log.append("Раунд ").append(round).append(": ты наносишь ").append(hit.healthLost()).append(" урона");
            if (hit.died()) {
                log.append(" и побеждаешь!\n");
                return victory(hero, type, log);
            }
            log.append(", у противника осталось ").append(enemy.getHealth()).append(" HP\n");

            DamageResult back = enemy.attack(hero);
            log.append("         противник бьёт: ");
            if (back.absorbed() > 0) {
                log.append("броня поглотила ").append(back.absorbed()).append(", ");
            }
            log.append("потеряно ").append(back.healthLost()).append(" HP");
            if (back.armorBroken()) {
                log.append(", броня сломалась");
            }
            if (back.died()) {
                log.append(". Ты погиб!\n");
                return defeat(log);
            }
            log.append(" (у тебя осталось ").append(hero.getHealth()).append(" HP)\n");

            round++;
        }
    }

    private ActionResult victory(Hero hero, EnemyType type, StringBuilder log) {
        hero.earnMoney(type.getMoneyReward());
        int levels = hero.addExp(type.getExpReward());
        hero.tickBuffs();

        log.append("Награда: +").append(type.getMoneyReward()).append(" золота, +")
                .append(type.getExpReward()).append(" опыта.");
        if (levels > 0) {
            log.append("\nНовый уровень: ").append(hero.getLevel()).append("!");
        }
        return ActionResult.ok(log.toString());
    }

    private ActionResult defeat(StringBuilder log) {
        log.append("Ты воскрес: здоровье восстановлено, броня потеряна, награды нет.");
        return ActionResult.fail(log.toString());
    }
}

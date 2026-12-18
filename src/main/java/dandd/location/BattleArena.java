package dandd.location;

import dandd.entity.DamageResult;
import dandd.entity.EnemyType;
import dandd.entity.Hero;
import dandd.i18n.Message;

import java.util.ArrayList;
import java.util.List;

public class BattleArena implements Location {

    @Override
    public Message getName() {
        return Message.of("location.arena.name");
    }

    @Override
    public Message getDescription() {
        return Message.of("location.arena.description");
    }

    @Override
    public List<Action> getActions(Hero hero) {
        List<Action> actions = new ArrayList<>();
        for (EnemyType type : EnemyType.values()) {
            Message title = Message.of("arena.enemy.title", type.title(), type.getMaxHealth(), type.getDamage(),
                    type.getMoneyReward(), type.getExpReward());
            actions.add(new SimpleAction(title, h -> fight(h, type)));
        }
        return actions;
    }

    private ActionResult fight(Hero hero, EnemyType type) {
        Hero enemy = type.createEnemy();
        List<Message> log = new ArrayList<>();
        log.add(Message.of("arena.start", hero.getName(), type.title()));

        int round = 1;
        while (true) {
            DamageResult hit = hero.attack(enemy);
            if (hit.died()) {
                log.add(Message.of("arena.round.win", round, hit.healthLost()));
                return victory(hero, type, log);
            }
            log.add(Message.of("arena.round", round, hit.healthLost(), enemy.getHealth()));

            DamageResult back = enemy.attack(hero);
            if (back.died()) {
                log.add(Message.of("arena.enemy.fatal", back.healthLost()));
                return defeat(log);
            }
            if (back.absorbed() > 0) {
                log.add(Message.of("arena.enemy.hit.absorbed", back.absorbed(), back.healthLost(), hero.getHealth()));
            } else {
                log.add(Message.of("arena.enemy.hit", back.healthLost(), hero.getHealth()));
            }
            if (back.armorBroken()) {
                log.add(Message.of("arena.armorBroken"));
            }
            round++;
        }
    }

    private ActionResult victory(Hero hero, EnemyType type, List<Message> log) {
        hero.earnMoney(type.getMoneyReward());
        int levels = hero.addExp(type.getExpReward());
        hero.tickBuffs();

        log.add(Message.of("arena.reward", type.getMoneyReward(), type.getExpReward()));
        if (levels > 0) {
            log.add(Message.of("common.levelUp", hero.getLevel()));
        }
        return ActionResult.ok(log);
    }

    private ActionResult defeat(List<Message> log) {
        // Герой уже воскрес: здоровье полное, броня потеряна. Награды нет
        log.add(Message.of("arena.defeat"));
        return ActionResult.fail(log);
    }
}
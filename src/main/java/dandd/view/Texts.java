package dandd.view;

import dandd.item.Armor;
import dandd.buff.ArmorBuff;
import dandd.buff.Buff;
import dandd.buff.DamageBuff;
import dandd.buff.RegenBuff;
import dandd.item.Equipment;
import dandd.entity.Hero;
import dandd.location.Location;

// ВРЕМЕННАЯ ЗАГЛУШКА: тексты для игрока без привязки к консоли (ЗАМЕНИТЬ ВЕРСИЕЙ МАХ'а)
public class Texts {
    public static String status(Hero hero) {
        return "[" + hero.getName() + " | ур. " + hero.getLevel()
                + " | HP " + hero.getHealth() + "/" + hero.getMaxHealth()
                + " | золото " + hero.getMoney() + "]";
    }

    public static String locationHeader(Location location, Hero hero) {
        return "📍 " + location.getName() + "\n" + location.getDescription() + "\n" + status(hero);
    }

    public static String profile(Hero hero) {
        StringBuilder sb = new StringBuilder();
        sb.append("👤 ").append(hero.getName()).append("\n");
        sb.append("Уровень: ").append(hero.getLevel())
                .append(" (опыт ").append(hero.getExp()).append("/").append(hero.expToNextLevel()).append(")\n");
        sb.append("Здоровье: ").append(hero.getHealth()).append("/").append(hero.getMaxHealth()).append("\n");
        sb.append("Золото: ").append(hero.getMoney()).append("\n");

        int bonus = hero.getDamage() - hero.getBaseDamage();
        sb.append("Урон: ").append(hero.getDamage());
        if (bonus > 0) {
            sb.append(" (+").append(bonus).append(")");
        }
        sb.append("\n");

        Armor armor = hero.getArmor();
        if (armor == null) {
            sb.append("Броня: нет\n");
        } else {
            sb.append("Броня: ").append(armor.getType().getTitle())
                    .append(", прочность ").append(armor.getDurability())
                    .append("/").append(armor.getType().getMaxDurability()).append("\n");
        }

        Equipment weapon = hero.getWeapon();
        sb.append("Оружие: ").append(weapon == null ? "нет"
                : weapon.getTitle() + " (+" + weapon.getBonus() + " к урону)").append("\n");

        if (hero.getBuffs().isEmpty()) {
            sb.append("Эффекты: нет");
        } else {
            sb.append("Эффекты:");
            for (Buff buff : hero.getBuffs()) {
                sb.append("\n  - ").append(buffName(buff)).append(": ").append(buffDescription(buff))
                        .append(" (осталось вылазок/боёв: ").append(buff.remainingTicks()).append(")");
            }
        }
        return sb.toString();
    }

    private static String buffName(Buff buff) {
        return switch (buff.key()) {
            case "ale" -> "Крепкий эль";
            case "herbal_tea" -> "Травяной настой";
            case "rage" -> "Зелье ярости";
            case "stone" -> "Зелье стойкости";
            case "regen" -> "Зелье регенерации";
            case "feast_damage", "feast_armor" -> "Пир героя";
            default -> buff.key();
        };
    }

    private static String buffDescription(Buff buff) {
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

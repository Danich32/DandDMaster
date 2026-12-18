package dandd.view;

import dandd.buff.Buff;
import dandd.entity.Hero;
import dandd.i18n.Localizer;
import dandd.i18n.Message;
import dandd.item.Armor;
import dandd.item.Equipment;
import dandd.location.Action;
import dandd.location.ActionResult;
import dandd.location.Location;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Texts {
    private final Localizer localizer;

    private Texts(Localizer localizer) {
        this.localizer = localizer;
    }

    public static Texts forLanguage(String code) {
        return new Texts(Localizer.forLanguage(code));
    }

    public String language() {
        return localizer.language();
    }

    public String text(String key, Object... args) {
        return localizer.text(key, args);
    }

    public String text(Message message) {
        return localizer.text(message);
    }

    public String locationName(Location location) {
        return text(location.getName());
    }

    public String actionTitle(Action action) {
        return text(action.getTitle());
    }

    public String result(ActionResult result) {
        return result.messages().stream().map(this::text).collect(Collectors.joining("\n"));
    }

    public String status(Hero hero) {
        return text("status", hero.getName(), hero.getLevel(), hero.getHealth(), hero.getMaxHealth(), hero.getMoney());
    }

    public String locationHeader(Location location, Hero hero) {
        return text("location.header", location.getName(), location.getDescription(), status(hero));
    }

    public String profile(Hero hero) {
        List<String> lines = new ArrayList<>();
        lines.add(text("profile.title", hero.getName()));
        lines.add(text("profile.level", hero.getLevel(), hero.getExp(), hero.expToNextLevel()));
        lines.add(text("profile.health", hero.getHealth(), hero.getMaxHealth()));
        lines.add(text("profile.gold", hero.getMoney()));

        int bonus = hero.getDamage() - hero.getBaseDamage();
        lines.add(bonus > 0 ? text("profile.damage.bonus", hero.getDamage(), bonus)
                : text("profile.damage", hero.getDamage()));

        Armor armor = hero.getArmor();
        lines.add(armor == null
                ? text("profile.armor.none")
                : text("profile.armor", armor.getType().title(), armor.getDurability(), armor.getType().getMaxDurability()));

        Equipment weapon = hero.getWeapon();
        lines.add(weapon == null
                ? text("profile.weapon.none")
                : text("profile.weapon", weapon.title(), weapon.getBonus()));

        if (hero.getBuffs().isEmpty()) {
            lines.add(text("profile.buffs.none"));
        } else {
            lines.add(text("profile.buffs.title"));
            for (Buff buff : hero.getBuffs()) {
                lines.add(text("profile.buffs.line", buff.name(), buff.describe(), buff.remainingTicks()));
            }
        }
        return String.join("\n", lines);
    }
}

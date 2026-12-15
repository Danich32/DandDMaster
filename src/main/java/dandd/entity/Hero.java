package dandd.entity;
import dandd.item.Armor;
import dandd.buff.Buff;
import dandd.item.Equipment;

import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Iterator;

public class Hero {
    public static final int START_HEALTH = 100;
    public static final int START_DAMAGE = 10;
    private static final int EXP_PER_LEVEL = 50;
    private static final int LEVEL_UP_HEALTH = 10;
    private static final int LEVEL_UP_DAMAGE = 1;

    private final String name;
    private int maxHealth;
    private int health;//базовый урон без бафов и орудия
    private int damage;
    private int exp;
    private int level;
    private int money;
    private Armor armor;// null, если брони нет
    private Equipment weapon;
    private final List<Buff> buffs = new ArrayList<>();

    //герой со стартовыми характерисиками
    public Hero(String name) {
        this(name, START_HEALTH, START_DAMAGE);

    }

    //герой с заданными характеристиками (так создаются враги)
    public Hero(String name, int maxHealth, int damage) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("имя героя не может быть пустым");
        }
        if (maxHealth <= 0) {
            throw new IllegalArgumentException("максимальное здоровье должно быть больше 0");
        }
        if (damage <= 0) {
            throw new IllegalArgumentException("урон должен быть больше 0");
        }
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.damage = damage;
        this.level = 1;
        this.exp = 0;
        this.money = 0;
        this.armor = null;
    }

    public String getName() { return name;}
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getLevel() { return level; }
    public int getExp() {return exp; }
    public int getMoney() { return money; }
    public Armor getArmor() { return armor; }
    public Equipment getWeapon() { return weapon; }
    public int getBaseDamage() { return damage; }

    public int getDamage() {
        int total = damage;
        if (weapon != null) {
            total += getWeapon().getBonus();
        }
        for (Buff buff : buffs) {
            total += buff.getDamageBonus();
        }
        return total;
    }

    public List<Buff> getBuffs() {
        return Collections.unmodifiableList(buffs);   //геттер для списка баффов
    }


    /*
получить урон - сначала удар на броню, остаток в здоровье
сломанная броня исчезает
если здоровье закончилось - игрок умирает, здоровье 100, деньги и уровень остаются
 */

    public DamageResult takeDamage(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("урон не может быть отрицательным");
        }

        int rest = amount;

        int reduction = getBuffArmor();
        if (rest > 0 && reduction > 0) {
            rest = Math.max(1, rest - reduction);
        }

        int absorbed = 0;
        boolean armorBroken = false;

        if (armor != null) {
            int passed = armor.absorb(rest);   // делегируем броне
            absorbed = rest - passed;
            rest = passed;
            if (armor.isBroken()) {
                armor = null;
                armorBroken = true;
            }
        }

        if (health <= rest) {
            int healthLost = health;
            die();
            return new DamageResult(absorbed, healthLost, armorBroken, true);
        }

        health -= rest;
        return new DamageResult(absorbed, rest, armorBroken, false);


    }

    public DamageResult attack(Hero target) {
        Objects.requireNonNull(target, "цель атаки не может быть null");
        return target.takeDamage(getDamage());
    }


    public int heal(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("лечение не может быть отрицательным");
        }
        int healed = Math.min(amount, maxHealth - health);
        health += healed;
        return healed;
    }

    public void earnMoney(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма не может быть отрицательной");
        }
        money += amount;
    }

    public boolean spendMoney(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма не может быть отрицательной");
        }
        if (money < amount) {
            return false;
        }
        money -= amount;
        return true;
    }

    public void equipArmor(Armor newArmor) {
        this.armor = Objects.requireNonNull(newArmor, "броня не может быть null");
    }

    public void equipWeapon(Equipment newWeapon) {
        Objects.requireNonNull(newWeapon, "оружие не может быть null");
        if (newWeapon.getSlot() != Equipment.Slot.WEAPON) {
            throw new IllegalArgumentException("это не оружие: " + newWeapon.getTitle());
        }
        this.weapon = newWeapon;
    }

    public int expToNextLevel() {
        return EXP_PER_LEVEL * level;
    }


    public int addExp(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("опыт не может быть отрицательным");
        }
        exp += amount;
        int levelsGained = 0;
        while (exp >= expToNextLevel()) {
            exp -= expToNextLevel();
            level++;
            levelsGained++;
            maxHealth += LEVEL_UP_HEALTH;
            health = Math.min(maxHealth, health + LEVEL_UP_HEALTH);
            damage += LEVEL_UP_DAMAGE;
        }
        return levelsGained;
    }


    public void addBuff(Buff buff) {
        if (buff == null) return;
        for (int i = 0; i < buffs.size(); i++) {
            if (buffs.get(i).getName().equals(buff.getName())) {
                buffs.set(i, buff);               //обновление старого баффа
                return;
            }
        }
        buffs.add(buff);   //добавление нового баффа
    }

    public void tickBuffs() {
        Iterator<Buff> it = buffs.iterator();
        while (it.hasNext()) {
            Buff buff = it.next();
            buff.tick();
            if (buff.isExpired()) {
                it.remove();
            }
        }
    }

    // Суммарная защита от эффектов
    private int getBuffArmor() {
        int total = 0;
        for (Buff buff : buffs) {
            total += buff.getArmorBonus();
        }
        return total;
    }

    private void die() {
        health = maxHealth;
        armor = null;
    }
}
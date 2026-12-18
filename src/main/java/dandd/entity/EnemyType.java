package dandd.entity;
import dandd.i18n.Message;

public enum EnemyType {
    RAT(30, 6, 15, 15),
    GOBLIN( 50, 10, 50, 30),
    ORC(90, 16, 120, 70),
    TROLL(160, 24, 300, 150);

    private final int maxHealth;
    private final int damage;
    private final int moneyReward;
    private final int expReward;

    EnemyType(int maxHealth, int damage, int moneyReward, int expReward) {
        this.maxHealth = maxHealth;
        this.damage = damage;
        this.moneyReward = moneyReward;
        this.expReward = expReward;
    }

    public Message title() {
        return Message.of("enemy." + name());
    }

    public int getMaxHealth() { return maxHealth; }
    public int getDamage() { return damage; }
    public int getMoneyReward() { return moneyReward; }
    public int getExpReward() { return expReward; }

    public Hero createEnemy() {
        return new Hero(name(), maxHealth, damage);
    }
}
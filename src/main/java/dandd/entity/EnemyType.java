package dandd.entity;

public enum EnemyType {
    RAT("Крыса", 30, 6, 15, 15),
    GOBLIN("Гоблин", 50, 10, 50, 30),
    ORC("Орк", 90, 16, 120, 70),
    TROLL("Троль", 160, 24, 300, 150);

    private final String title;
    private final int maxHealth;
    private final int damage;
    private final int moneyReward;
    private final int expReward;

    EnemyType(String title, int maxHealth, int damage, int moneyReward, int expReward) {
        this.title = title;
        this.maxHealth = maxHealth;
        this.damage = damage;
        this.moneyReward = moneyReward;
        this.expReward = expReward;
    }
    
    public String getTitle() { return title; }
    public int getMaxHealth() { return maxHealth; }
    public int getDamage() { return damage; }
    public int getMoneyReward() { return moneyReward; }
    public int getExpReward() { return expReward; }

    public Hero createEnemy() {
        return new Hero(title, maxHealth, damage);
    }
}
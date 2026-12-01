public class Buff {
    private final String name;
    private final int damageBonus;
    private final int armorBonus;
    private int remainingTicks;

    public Buff(String name, int damageBonus, int armorBonus, int remainingTicks) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя баффа отсутствует");
        }
        this.name = name;
        this.damageBonus = damageBonus;
        this.armorBonus = armorBonus;
        this.remainingTicks = remainingTicks;
    }
    
    //геттеры
    public String getName() { return name; }
    public int getDamageBonus() { return damageBonus; }
    public int getArmorBonus() { return armorBonus; }
    public int getRemainingTicks() { return remainingTicks; }

    public void tick() {
        remainingTicks--; //тик зелья
    }

    public boolean isExpired() {
        return remainingTicks <= 0;
    }
    
    @Override
    public String toString() {
        return name + " (осталось тиков: " + remainingTicks + ")";
    }
}
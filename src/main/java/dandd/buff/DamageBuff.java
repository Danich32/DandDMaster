package dandd.buff;
import dandd.i18n.Message;

public class DamageBuff extends AbstractBaff implements Modifier<Attack>{
    private final int bonus;
    public DamageBuff(String key, int bonus, int ticks) {
        super(key, ticks);
        if (bonus <= 0) {
            throw new IllegalArgumentException("damage bonus must be positive, got: " + bonus);
        }
        this.bonus = bonus;
    }

    public int getBonus() {
        return bonus;
    }

    @Override
    public Class<Attack> targetType() {
        return Attack.class;
    }

    @Override
    public Attack modify(Attack attack) {
        return new Attack(attack.damage() + bonus);
    }

    @Override
    public Message describe() {
        return Message.of("buff.damage", bonus);
    }
}

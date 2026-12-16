package dandd.buff;

public class RegenBuff extends AbstractBaff implements TickEffect<Healable> {
    private final int healPerTick;
    public RegenBuff(String key, int healPerTick, int ticks) {
        super(key, ticks);
        if (healPerTick <= 0) {
            throw new IllegalArgumentException("heal per tick must be positive, got: " + healPerTick);
        }
        this.healPerTick = healPerTick;
    }

    public int getHealPerTick() {
        return healPerTick;
    }

    @Override
    public Class<Healable> targetType() {
        return Healable.class;
    }

    @Override
    public void onTick(Healable target) {
        target.heal(healPerTick);
    }
}
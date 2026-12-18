package dandd.buff;

public abstract class AbstractBaff implements Buff {
    private final String key;
    private int remainingTicks;

    protected AbstractBaff(String key, int ticks) {
        if (key == null || key.isEmpty()) {
            throw new IllegalArgumentException("buff key must not be blank");
        }
        if (ticks <= 0) {
            throw new IllegalArgumentException("buff duration must be positive, got: " + ticks);
        }
        this.key = key;
        this.remainingTicks = ticks;

    }

    @Override
    public String key() {
        return key;
    }

    @Override
    public int remainingTicks() {
        return remainingTicks;
    }

    @Override
    public void tick() {
        if (remainingTicks > 0) {
            remainingTicks--;
        }
    }

    @Override
    public boolean isExpired() {
        return remainingTicks <= 0;
    }
}

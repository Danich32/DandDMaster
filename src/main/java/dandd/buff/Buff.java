package dandd.buff;

public interface Buff {
    String key();
    int remainingTicks();
    void tick();
    boolean isExpired();

}
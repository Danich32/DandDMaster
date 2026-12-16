package dandd.buff;

public interface TickEffect<T> extends Buff {
    Class<T> targetType();
    void onTick(T target);
}

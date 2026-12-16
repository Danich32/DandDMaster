package dandd.buff;

public interface Modifier<T> extends Buff {
    Class<T> targetType();
    T modify(T value);
}

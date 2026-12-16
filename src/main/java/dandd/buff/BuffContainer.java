package dandd.buff;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class BuffContainer {
    private final List<Buff> buffs = new ArrayList<>();

    public void add(Buff buff) {
        if (buff == null) {
            return;
        }
        for (int i = 0; i < buffs.size(); i++) {
            if (buffs.get(i).key().equals(buff.key())) {
                buffs.set(i, buff);
                return;
            }
        }
        buffs.add(buff);
    }

    public List<Buff> all() {
        return Collections.unmodifiableList(buffs);
    }

    public boolean isEmpty() {
        return buffs.isEmpty();
    }

    public <T> T modify(Class<T> type, T value) {
        T result = value;
        for (Buff buff : buffs) {
            if (buff instanceof Modifier<?> modifier && modifier.targetType() == type) {
                result = asModifier(modifier, type).modify(result);
            }
        }
        return result;
    }

    public void tick(Object target) {
        for (Buff buff : buffs) {
            if (buff instanceof TickEffect<?> effect && effect.targetType().isInstance(target)) {
                applyTick(effect, target);
            }
        }
        Iterator<Buff> it = buffs.iterator();
        while (it.hasNext()) {
            Buff buff = it.next();
            buff.tick();
            if (buff.isExpired()) {
                it.remove();
            }
        }
    }

    @SuppressWarnings("unchecked")
    private static <T> Modifier<T> asModifier(Modifier<?> modifier, Class<T> type) {
        return (Modifier<T>) modifier;
    }

    private static <T> void applyTick(TickEffect<T> effect, Object target) {
        effect.onTick(effect.targetType().cast(target));
    }

}

package dandd.i18n;
import java.util.Arrays;

public record Message(String key, Object... args) {

    public Message {
        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException("message key must not be blank");
        }
        if (args == null) {
            args = new Object[0];
        }
    }

    public static Message of(String key, Object... args) {
        return new Message(key, args);
    }
    @Override
    public boolean equals(Object other) {
        return other instanceof Message m && key.equals(m.key) && Arrays.deepEquals(args, m.args);
    }

    @Override
    public int hashCode() {
        return 31 * key.hashCode() + Arrays.deepHashCode(args);
    }

    @Override
    public String toString() {
        return key + Arrays.deepToString(args);
    }
}
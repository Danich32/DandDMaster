package dandd.buff;
import dandd.i18n.Message;

public interface Buff {
    String key();
    int remainingTicks();
    void tick();
    boolean isExpired();

    default Message name() {
        return Message.of("buff." + key() + ".name");
    }

    Message describe();
}
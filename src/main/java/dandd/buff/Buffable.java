package dandd.buff;
import java.util.List;

public interface Buffable {
    void addBuff(Buff buff);
    List<Buff> getBuffs();
    void tickBuffs();
}

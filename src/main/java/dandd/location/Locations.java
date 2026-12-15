package dandd.location;

import java.util.List;

// ВРЕМЕННАЯ ЗАГЛУШКА: список локаций в одном месте (ЗАМЕНИТЬ ВЕРСИЕЙ МАХ'а)
public class Locations {
    public static List<Location> all() {
        return List.of(new Tavern(), new Forge(), new Forest(), new BattleArena());
    }
}

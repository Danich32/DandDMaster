import java.util.List;

// ВРЕМЕННАЯ ЗАГЛУШКА: список локаций в одном месте (ЗАМЕНИТЬ ВЕРСИЕЙ МАХ'а)
class Locations {
    static List<Location> all() {
        return List.of(new Tavern(), new Forge(), new Forest(), new BattleArena());
    }
}

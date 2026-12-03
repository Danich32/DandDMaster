import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// ВРЕМЕННАЯ ЗАГЛУШКА: герои по userId Telegram, в памяти (ЗАМЕНИТЬ ВЕРСИЕЙ МАХ'а)

class SessionStore {
    private final Map<Long, GameSession> sessions = new ConcurrentHashMap<>();

    GameSession getOrCreate(long userId, String heroName) {
        return sessions.computeIfAbsent(userId, id -> new GameSession(new Hero(heroName)));
    }

    GameSession find(long userId) {
        return sessions.get(userId);
    }
}

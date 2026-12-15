package dandd.session;

import dandd.entity.Hero;

// ВРЕМЕННАЯ ЗАГЛУШКА: сессия игрока (ЗАМЕНИТЬ ВЕРСИЕЙ МАХ'а)
public class GameSession {
    private final Hero hero;

    public GameSession(Hero hero) {
        this.hero = hero;
    }

    public Hero getHero() {
        return hero;
    }
}

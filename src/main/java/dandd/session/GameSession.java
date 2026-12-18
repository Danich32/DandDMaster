package dandd.session;

import dandd.entity.Hero;

// ВРЕМЕННАЯ ЗАГЛУШКА: сессия игрока (ЗАМЕНИТЬ ВЕРСИЕЙ МАХ'а)
public class GameSession {
    private final Hero hero;
    private String language;

    public GameSession(Hero hero) {
        this.hero = hero;
    }

    public Hero getHero() {
        return hero;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

}

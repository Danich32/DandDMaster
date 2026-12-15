package dandd.location;

import dandd.entity.Hero;

import java.util.function.Function;

public class SimpleAction implements Action {
    private final String title;
    private final Function<Hero, ActionResult> effect;

    public SimpleAction(String title, Function<Hero, ActionResult> effect) {
        this.title = title;
        this.effect = effect;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public ActionResult execute(Hero hero) {
        return effect.apply(hero);
    }
}
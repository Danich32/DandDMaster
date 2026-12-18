package dandd.location;

import dandd.entity.Hero;
import dandd.i18n.Message;

import java.util.function.Function;

public class SimpleAction implements Action {
    private final Message title;
    private final Function<Hero, ActionResult> effect;

    public SimpleAction(Message title, Function<Hero, ActionResult> effect) {
        this.title = title;
        this.effect = effect;
    }

    @Override
    public Message getTitle() {
        return title;
    }

    @Override
    public ActionResult execute(Hero hero) {
        return effect.apply(hero);
    }
}
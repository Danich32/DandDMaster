package dandd.location;

import dandd.entity.Hero;
import dandd.i18n.Message;
import java.util.List;

public interface Location {
    Message getName(); //название локи

    Message getDescription();// описание локации

    List<Action> getActions(Hero hero);//список действий для герыча
}

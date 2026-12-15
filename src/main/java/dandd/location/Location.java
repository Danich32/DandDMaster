package dandd.location;

import dandd.entity.Hero;

import java.util.List;

public interface Location {
    String getName(); //название локи

    String getDescription();// описание локации

    List<Action> getActions(Hero hero);//список действий для герыча
}

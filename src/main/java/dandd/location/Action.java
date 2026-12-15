package dandd.location;

import dandd.entity.Hero;

public interface Action {
    
    String getTitle();//название пункта


    ActionResult execute(Hero hero);//выполнение действия (успешно или нет)
}
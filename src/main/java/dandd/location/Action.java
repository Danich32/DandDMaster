package dandd.location;

import dandd.entity.Hero;
import dandd.i18n.Message;

public interface Action {
    
    Message getTitle();//название пункта


    ActionResult execute(Hero hero);//выполнение действия (успешно или нет)
}
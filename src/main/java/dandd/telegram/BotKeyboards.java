package dandd.telegram;

import dandd.location.Action;
import dandd.location.Location;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.ArrayList;
import java.util.List;

public class BotKeyboards {

    static final String MENU = "menu";
    static final String PROFILE = "profile";

    static InlineKeyboardMarkup mainMenu(List<Location> locations) {
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        for (int i = 0; i < locations.size(); i++) {
            rows.add(List.of(button("➡️ " + locations.get(i).getName(), "loc:" + i)));
        }
        rows.add(List.of(button("👤 Профиль", PROFILE)));
        return markup(rows);
    }

    static InlineKeyboardMarkup location(int locationIndex, List<Action> actions) {
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        for (int i = 0; i < actions.size(); i++) {
            rows.add(List.of(button(actions.get(i).getTitle(), "act:" + locationIndex + ":" + i)));
        }
        rows.add(List.of(button("⬅️ В меню", MENU)));
        return markup(rows);
    }

    static InlineKeyboardMarkup backToMenu() {
        return markup(List.of(List.of(button("⬅️ В меню", MENU))));
    }

    private static InlineKeyboardButton button(String text, String callbackData) {
        return InlineKeyboardButton.builder().text(text).callbackData(callbackData).build();
    }

    private static InlineKeyboardMarkup markup(List<List<InlineKeyboardButton>> rows) {
        return InlineKeyboardMarkup.builder().keyboard(rows).build();
    }
}

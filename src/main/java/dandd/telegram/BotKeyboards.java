package dandd.telegram;
import dandd.i18n.Localizer;
import dandd.location.Action;
import dandd.location.Location;
import dandd.view.Texts;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.ArrayList;
import java.util.List;

class BotKeyboards {

    static final String MENU = "menu";
    static final String PROFILE = "profile";

    static InlineKeyboardMarkup mainMenu(List<Location> locations, Texts texts) {
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        for (int i = 0; i < locations.size(); i++) {
            rows.add(List.of(button(texts.text("bot.button.location", locations.get(i).getName()), "loc:" + i)));
        }
        rows.add(List.of(button(texts.text("bot.button.profile"), PROFILE)));
        return markup(rows);
    }

    static InlineKeyboardMarkup location(int locationIndex, List<Action> actions, Texts texts) {
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        for (int i = 0; i < actions.size(); i++) {
            rows.add(List.of(button(texts.actionTitle(actions.get(i)), "act:" + locationIndex + ":" + i)));
        }
        rows.add(List.of(button(texts.text("bot.button.back"), MENU)));
        return markup(rows);
    }

    static InlineKeyboardMarkup backToMenu(Texts texts) {
        return markup(List.of(List.of(button(texts.text("bot.button.back"), MENU))));
    }

    static InlineKeyboardMarkup languageChoice(Texts texts) {
        List<InlineKeyboardButton> row = new ArrayList<>();
        for (String language : Localizer.supportedLanguages()) {
            row.add(button(texts.text("language." + language), "lang:" + language));
        }
        return markup(List.of(row));
    }

    private static InlineKeyboardButton button(String text, String callbackData) {
        return InlineKeyboardButton.builder().text(text).callbackData(callbackData).build();
    }

    private static InlineKeyboardMarkup markup(List<List<InlineKeyboardButton>> rows) {
        return InlineKeyboardMarkup.builder().keyboard(rows).build();
    }
}

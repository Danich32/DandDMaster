package dandd.telegram;

import dandd.entity.Hero;
import dandd.location.Action;
import dandd.location.ActionResult;
import dandd.location.Location;
import dandd.location.Locations;
import dandd.session.GameSession;
import dandd.session.SessionStore;
import dandd.view.Texts;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.AnswerCallbackQuery;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.User;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.List;
public class GameBot extends TelegramLongPollingBot {

    private static final int MAX_TEXT = 4000;
    private static final int MAX_TOAST = 200;

    private final String username;
    private final SessionStore sessions = new SessionStore();
    private final List<Location> locations = Locations.all();

    public GameBot(String token, String username) {
        super(token);
        this.username = username;
    }

    @Override
    public String getBotUsername() {
        return username;
    }

    @Override
    public void onUpdateReceived(Update update) {
        try {
            if (update.hasCallbackQuery()) {
                handleCallback(update.getCallbackQuery());
            } else if (update.hasMessage() && update.getMessage().hasText()) {
                handleMessage(update);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void handleMessage(Update update) {
        long chatId = update.getMessage().getChatId();
        User from = update.getMessage().getFrom();
        String text = update.getMessage().getText().trim();
        String command = text.split("\\s+")[0].split("@")[0];

        switch (command) {
            case "/start" -> handleStart(chatId, from);
            case "/menu" -> handleMenu(chatId, from.getId());
            case "/profile" -> handleProfile(chatId, from.getId());
            default -> send(chatId, "Не понимаю. Команды: /start, /menu, /profile", null);
        }
    }

    private void handleStart(long chatId, User from) {
        GameSession existing = sessions.find(from.getId());
        if (existing != null) {
            send(chatId, "У тебя уже есть герой.\n\n" + Texts.profile(existing.getHero()),
                    BotKeyboards.mainMenu(locations));
            return;
        }

        GameSession session = sessions.getOrCreate(from.getId(), heroName(from));
        Hero hero = session.getHero();
        send(chatId, "Привет, " + hero.getName() + "! Твой герой создан.\n\n"
                + Texts.profile(hero) + "\n\nВыбери, куда пойти:", BotKeyboards.mainMenu(locations));
    }

    private void handleMenu(long chatId, long userId) {
        GameSession session = sessions.find(userId);
        if (session == null) {
            send(chatId, "Сначала создай героя командой /start", null);
            return;
        }
        send(chatId, "Главное меню\n" + Texts.status(session.getHero()), BotKeyboards.mainMenu(locations));
    }

    private void handleProfile(long chatId, long userId) {
        GameSession session = sessions.find(userId);
        if (session == null) {
            send(chatId, "Сначала создай героя командой /start", null);
            return;
        }
        send(chatId, Texts.profile(session.getHero()), BotKeyboards.mainMenu(locations));
    }

    private void handleCallback(CallbackQuery query) {
        long userId = query.getFrom().getId();
        long chatId = query.getMessage().getChatId();
        int messageId = query.getMessage().getMessageId();
        String data = query.getData() == null ? "" : query.getData();

        GameSession session = sessions.find(userId);
        if (session == null) {
            answer(query.getId(), "Сначала напиши /start", true);
            return;
        }
        Hero hero = session.getHero();

        String text;
        InlineKeyboardMarkup keyboard;
        String toast = null;

        synchronized (session) {
            if (data.equals(BotKeyboards.MENU)) {
                text = "Главное меню\n" + Texts.status(hero);
                keyboard = BotKeyboards.mainMenu(locations);

            } else if (data.equals(BotKeyboards.PROFILE)) {
                text = Texts.profile(hero);
                keyboard = BotKeyboards.backToMenu();

            } else if (data.startsWith("loc:")) {
                Integer locIndex = parseIndex(data.substring(4), locations.size());
                if (locIndex == null) {
                    answer(query.getId(), "Неизвестная локация", true);
                    return;
                }
                Location location = locations.get(locIndex);
                text = Texts.locationHeader(location, hero);
                keyboard = BotKeyboards.location(locIndex, location.getActions(hero));

            } else if (data.startsWith("act:")) {
                String[] parts = data.split(":");
                Integer locIndex = parts.length == 3 ? parseIndex(parts[1], locations.size()) : null;
                if (locIndex == null) {
                    answer(query.getId(), "Неизвестное действие", true);
                    return;
                }
                Location location = locations.get(locIndex);
                List<Action> actions = location.getActions(hero);
                Integer actIndex = parseIndex(parts[2], actions.size());
                if (actIndex == null) {
                    answer(query.getId(), "Неизвестное действие", true);
                    return;
                }

                ActionResult result = actions.get(actIndex).execute(hero);
                text = Texts.locationHeader(location, hero) + "\n\n" + result.message();
                keyboard = BotKeyboards.location(locIndex, actions);
                if (!result.success() && result.message().length() <= MAX_TOAST) {
                    toast = result.message();
                }

            } else {
                answer(query.getId(), null, false);
                return;
            }
        }

        answer(query.getId(), toast, false);
        edit(chatId, messageId, text, keyboard);
    }

    private Integer parseIndex(String value, int size) {
        try {
            int index = Integer.parseInt(value);
            return (index >= 0 && index < size) ? index : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String heroName(User from) {
        String name = from.getFirstName();
        if (name == null || name.isBlank()) {
            name = from.getUserName();
        }
        if (name == null || name.isBlank()) {
            name = "Герой";
        }
        return name.length() > 30 ? name.substring(0, 30) : name;
    }

    private String limit(String text) {
        if (text.length() <= MAX_TEXT) {
            return text;
        }
        return "…" + text.substring(text.length() - (MAX_TEXT - 10));
    }

    private void send(long chatId, String text, InlineKeyboardMarkup keyboard) {
        try {
            execute(SendMessage.builder()
                    .chatId(String.valueOf(chatId))
                    .text(limit(text))
                    .replyMarkup(keyboard)
                    .build());
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    private void edit(long chatId, int messageId, String text, InlineKeyboardMarkup keyboard) {
        try {
            execute(EditMessageText.builder()
                    .chatId(String.valueOf(chatId))
                    .messageId(messageId)
                    .text(limit(text))
                    .replyMarkup(keyboard)
                    .build());
        } catch (TelegramApiException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("message is not modified")) {
                e.printStackTrace();
            }
        }
    }

    private void answer(String callbackId, String text, boolean showAlert) {
        try {
            execute(AnswerCallbackQuery.builder()
                    .callbackQueryId(callbackId)
                    .text(text)
                    .showAlert(showAlert)
                    .build());
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}

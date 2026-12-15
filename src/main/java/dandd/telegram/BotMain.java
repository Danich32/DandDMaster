package dandd.telegram;

import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

public class BotMain {
    public static void main(String[] args) throws TelegramApiException {
        String token = System.getenv("BOT_TOKEN");
        String username = System.getenv("BOT_USERNAME");

        if (token == null || token.isBlank() || username == null || username.isBlank()) {
            System.err.println("Задай переменные окружения BOT_TOKEN и BOT_USERNAME");
            return;
        }

        TelegramBotsApi api = new TelegramBotsApi(DefaultBotSession.class);
        api.registerBot(new GameBot(token, username));
        System.out.println("Бот запущен: @" + username);
    }
}

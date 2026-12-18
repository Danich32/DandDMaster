package dandd.console;

import dandd.entity.Hero;
import dandd.i18n.Localizer;
import dandd.view.Texts;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String language = args.length > 0 ? args[0] : System.getenv("GAME_LANG");
        if (language == null || language.isBlank()) {
            language = askLanguage(scanner);
        }
        Texts texts = Texts.forLanguage(language);

        System.out.print(texts.text("ui.askName"));
        String name = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
        if (name.isEmpty()) {
            name = texts.text("ui.defaultName");
        }

        new Game(new Hero(name), scanner, texts).run();
    }

    private static String askLanguage(Scanner scanner) {
        System.out.println(Texts.forLanguage(Localizer.DEFAULT_LANGUAGE).text("ui.chooseLanguage"));
        System.out.print("> ");
        String answer = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
        return answer.equals("2") || answer.equalsIgnoreCase("en") ? "en" : "ru";
    }
}
 
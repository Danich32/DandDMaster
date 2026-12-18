package dandd.console;

import dandd.entity.Hero;
import dandd.location.Action;
import dandd.location.ActionResult;
import dandd.location.Location;
import dandd.location.Locations;
import dandd.view.Texts;

import java.util.List;
import java.util.Scanner;

/**Консольный интерфейс.
 * список локаций берется из dandd.location.Locations, тексты из dandd.view.Texts
 * консоль и тг показывают одно и тоже
 */
public class Game {
    private final Hero hero;
    private final Scanner scanner;
    private final Texts texts;
    private final List<Location> locations = Locations.all();

    public Game(Hero hero, Scanner scanner,  Texts texts) {
        this.hero = hero;
        this.scanner = scanner;
        this.texts = texts;
    }

    public void run() {
        System.out.println(texts.text("ui.welcome", hero.getName()));

        int profileNumber = locations.size() + 1;
        while (true) {
            System.out.println();
            System.out.println(texts.status(hero));
            for (int i = 0; i < locations.size(); i++) {
                System.out.println((i + 1) + ". " + locations.get(i).getName());
            }
            System.out.println(profileNumber + ". " + texts.text("ui.profile"));
            System.out.println("0. " + texts.text("ui.exit"));

            int choice = readNumber(0, profileNumber);
            if (choice == 0) {
                System.out.println(texts.text("ui.goodbye"));
                return;
            }
            if (choice == profileNumber) {
                System.out.println();
                System.out.println(texts.profile(hero));
            } else {
                enter(locations.get(choice - 1));
            }
        }
    }


    private void enter(Location location) {
        while (true) {
            System.out.println();
            System.out.println(texts.locationHeader(location, hero));

            List<Action> actions = location.getActions(hero);
            for (int i = 0; i < actions.size(); i++) {
                System.out.println((i + 1) + ". " + texts.actionTitle(actions.get(i)));
            }
            System.out.println("0. " + texts.text("ui.leave"));

            int choice = readNumber(0, actions.size());
            if (choice == 0) {
                return;
            }
            ActionResult result = actions.get(choice - 1).execute(hero);
            System.out.println();
            System.out.println(texts.result(result));
        }
    }

    private int readNumber(int min, int max) {
        while (true) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                return 0;
            }
            String line = scanner.nextLine().trim();
            try {
                int number = Integer.parseInt(line);
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println(texts.text("ui.invalidNumber", min, max));
        }
    }
}

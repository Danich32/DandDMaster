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
 * заменится обработчиком сообщений бота.
 * список локаций берется из dandd.location.Locations, тексты из dandd.view.Texts
 * консоль и тг показывают одно и тоже
 */
public class Game {
    private final Hero hero;
    private final Scanner scanner;
    private final List<Location> locations = Locations.all();

    public Game(Hero hero, Scanner scanner) {
        this.hero = hero;
        this.scanner = scanner;
    }

    public void run() {
        System.out.println("Добро пожаловать в игру, " + hero.getName() + "!");

        int profileNumber = locations.size() + 1;
        while (true) {
            System.out.println();
            System.out.println(Texts.status(hero));
            for (int i = 0; i < locations.size(); i++) {
                System.out.println((i + 1) + ". " + locations.get(i).getName());
            }
            System.out.println(profileNumber + ". Профиль");
            System.out.println("0. Выход");

            int choice = readNumber(0, profileNumber);
            if (choice == 0) {
                System.out.println("До встречи!");
                return;
            }
            if (choice == profileNumber) {
                System.out.println();
                System.out.println(Texts.profile(hero));
            } else {
                enter(locations.get(choice - 1));
            }
        }
    }

    private void enter(Location location) {
        while (true) {
            System.out.println();
            System.out.println(Texts.locationHeader(location, hero));

            List<Action> actions = location.getActions(hero);
            for (int i = 0; i < actions.size(); i++) {
                System.out.println((i + 1) + ". " + actions.get(i).getTitle());
            }
            System.out.println("0. Выйти");

            int choice = readNumber(0, actions.size());
            if (choice == 0) {
                return;
            }
            ActionResult result = actions.get(choice - 1).execute(hero);
            System.out.println();
            System.out.println(result.message());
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
            System.out.println("Введи число от " + min + " до " + max + ".");
        }
    }
}

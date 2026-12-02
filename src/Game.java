import java.util.List;
import java.util.Scanner;

//Консольный интерфейс.
//заменится обработчиком сообщений бота.
class Game {
    private final Hero hero;
    private final Scanner scanner;
    private final List<Location> locations = List.of(
            new Tavern(), new Forge(), new Forest(), new BattleArena());

    public Game(Hero hero, Scanner scanner) {
        this.hero = hero;
        this.scanner = scanner;
    }

    public void run() {
        System.out.println("Добро пожаловать в игру, " + hero.getName() + "!");

        int profileNumber = locations.size() + 1;
        while (true) {
            System.out.println();
            System.out.println(statusLine());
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
                printProfile();
            } else {
                enter(locations.get(choice - 1));
            }
        }
    }

    private void enter(Location location) {
        while (true) {
            System.out.println();
            System.out.println("=== " + location.getName() + " ===");
            System.out.println(location.getDescription());
            System.out.println(statusLine());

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

    private String statusLine() {
        return "[" + hero.getName() + " | ур. " + hero.getLevel()
                + " | HP " + hero.getHealth() + "/" + hero.getMaxHealth()
                + " | золото " + hero.getMoney() + "]";
    }

    private void printProfile() {
        System.out.println();
        System.out.println("=== Профиль: " + hero.getName() + " ===");
        System.out.println("Уровень: " + hero.getLevel() + " (опыт " + hero.getExp() + "/" + hero.expToNextLevel() + ")");
        System.out.println("Здоровье: " + hero.getHealth() + "/" + hero.getMaxHealth());
        System.out.println("Золото: " + hero.getMoney());

        int bonus = hero.getDamage() - hero.getBaseDamage();
        System.out.println("Урон: " + hero.getDamage() + (bonus > 0 ? " (+" + bonus + ")" : ""));

        Armor armor = hero.getArmor();
        if (armor == null) {
            System.out.println("Броня: нет");
        } else {
            System.out.println("Броня: " + armor.getType().getTitle()
                    + ", прочность " + armor.getDurability() + "/" + armor.getType().getMaxDurability());
        }

        Equipment weapon = hero.getWeapon();
        System.out.println("Оружие: " + (weapon == null ? "нет" : weapon.getTitle() + " (+" + weapon.getBonus() + " к урону)"));

        if (hero.getBuffs().isEmpty()) {
            System.out.println("Эффекты: нет");
        } else {
            System.out.println("Эффекты:");
            for (Buff buff : hero.getBuffs()) {
                System.out.println("  - " + buff.getName() + ": " + buff.describe()
                        + " (осталось вылазок/боёв: " + buff.getRemainingTicks() + ")");
            }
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

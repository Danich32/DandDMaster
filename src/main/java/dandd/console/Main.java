package dandd.console;

import dandd.entity.Hero;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Как зовут героя? ");
        String name = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
        if (name.isEmpty()) {
            name = "Герой";
        }

        new Game(new Hero(name), scanner).run();
    }
}
 
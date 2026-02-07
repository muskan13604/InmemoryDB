package inmemorydb;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InMemoryDatabase<String> db = new InMemoryDatabase<>();

        CleanerThread cleaner = new CleanerThread(db);
        cleaner.start();

        while (true) {
            String input = sc.nextLine();
            Command cmd = CommandParser.parse(input);

            switch (cmd.type) {
                case PUT:
                    db.put(cmd.key, cmd.rawValue, cmd.ttl);
                    break;

                case GET:
                    System.out.println(db.get(cmd.key));
                    break;

                case DELETE:
                    db.delete(cmd.key);
                    break;

                case STOP:
                    db.stop();
                    break;

                case START:
                    db.start();
                    break;

                case EXIT:
                    System.exit(0);
                    sc.close();
            }
        }
    }

}

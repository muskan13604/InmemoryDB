package inmemorydb;

import inmemorydb.exceptions.*;

public class CommandParser {

    public static Command parse(String input) {
        String[] parts = input.trim().split("\\s+");

        try {
            CommandType type = CommandType.valueOf(parts[0].toUpperCase());

            switch (type) {

                case PUT:
                    Integer key = Integer.parseInt(parts[1]);
                    String value = parts[2];
                    Long ttl = null;

                    if (parts.length == 4) {
                        ttl = Long.parseLong(parts[3]);
                        if (ttl <= 0) {
                            throw new InvalidTTLException("TTL must be > 0");
                        }
                    }
                    return new Command(type, key, value, ttl);

                case GET:
                case DELETE:
                    return new Command(type, Integer.parseInt(parts[1]), null, null);

                case STOP:
                case START:
                case EXIT:
                    return new Command(type, null, null, null);

                default:
                    throw new InvalidCommandException("Invalid Command");
            }
        } catch (Exception e) {
            throw new InvalidCommandException("Wrong command format");
        }
    }
}

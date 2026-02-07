package inmemorydb;

public class Command {
    CommandType type;
    Integer key;
    String rawValue;
    Long ttl;

    public Command(CommandType type, Integer key, String rawValue, Long ttl) {
        this.type = type;
        this.key = key;
        this.rawValue = rawValue;
        this.ttl = ttl;
    }
}

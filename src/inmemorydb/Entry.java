package inmemorydb;

public class Entry<T> {
    T value;
    long expiryTime;

    public Entry(T value, long expiryTime) {
        this.value = value;
        this.expiryTime = expiryTime;
    }

    public boolean isExpired() {
        return expiryTime != -1 && System.currentTimeMillis() > expiryTime;
    }
}

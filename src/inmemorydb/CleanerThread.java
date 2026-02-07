package inmemorydb;

public class CleanerThread extends Thread {

    private final InMemoryDatabase<?> db;

    public CleanerThread(InMemoryDatabase<?> db) {
        this.db = db;
        setDaemon(true);
    }

    @Override
    public void run() {
        while (true) {
            db.cleanup();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {

            }
        }
    }
}

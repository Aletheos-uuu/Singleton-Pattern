import java.util.LinkedList;
import java.util.Queue;

public class PagIbigQueueSystem {
    private static PagIbigQueueSystem instance;
    private int currentQueueNumber;
    private Queue<Integer> queue;

    private PagIbigQueueSystem() {
        currentQueueNumber = 0;
        queue = new LinkedList<>();
    }

    public static synchronized PagIbigQueueSystem getInstance() {
        if (instance == null)
            instance = new PagIbigQueueSystem();
        return instance;
    }

    public synchronized int getNextQueueNumber() {
        currentQueueNumber++;
        queue.add(currentQueueNumber);
        System.out.println("Issued queue number: " + currentQueueNumber);
        return currentQueueNumber;
    }

    public synchronized int getCurrentQueueNumber() {
        return currentQueueNumber;
    }

    public synchronized void resetQueueNumber(int newNumber) {
        currentQueueNumber = newNumber;
        queue.clear();
        System.out.println("Queue reset to " + newNumber);
    }
}

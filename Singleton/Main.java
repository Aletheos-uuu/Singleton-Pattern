public class Main {
    public static void main(String[] args) {
        PagIbigQueueSystem system = PagIbigQueueSystem.getInstance();

        system.getNextQueueNumber();
        system.getNextQueueNumber();

        System.out.println("Current number: " + system.getCurrentQueueNumber());

        system.resetQueueNumber(100);
        System.out.println("After reset, current number: " + system.getCurrentQueueNumber());
    }
}

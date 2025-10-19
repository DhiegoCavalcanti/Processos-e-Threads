package Q01.Runnable;

public class RacerRunnable implements Runnable {
    private int id;
    private static final int MAX_PRINTS = 1000;

    public RacerRunnable(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        // while (true) {
        for (int count = 1; count <= MAX_PRINTS; count++) {
            System.out.println("Racer " + id + " - imprimindo");
           
            try {
                Thread.sleep(5);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

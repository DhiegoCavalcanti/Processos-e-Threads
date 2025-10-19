package Q01.Thread;

public class RacerThread extends Thread {
    private int id;
    private static final int MAX_PRINTS = 1000;

    public RacerThread(int id) {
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

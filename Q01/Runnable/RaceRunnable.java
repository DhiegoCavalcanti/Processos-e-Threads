package Q01.Runnable;
import java.util.ArrayList;
import java.util.List;

public class RaceRunnable {
    public static void main(String[] args) {
        List<Thread> racers = new ArrayList<>();

        System.out.println("Iniciando a corrida com 10 Racers...");

        for (int i = 1; i <= 10; i++) {
            RacerRunnable racerTask = new RacerRunnable(i);
            Thread racerThread = new Thread(racerTask);

            racers.add(racerThread);
            racerThread.start();
        }

        System.out.println("Todas as Threads foram iniciadas.");
    }
}

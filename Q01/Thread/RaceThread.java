package Q01.Thread;
import java.util.ArrayList;
import java.util.List;

public class RaceThread {
    public static void main(String[] args) {
        List<Thread> racers = new ArrayList<>();

        System.out.println("Iniciando a corrida com 10 Racers...");

        for (int i = 1; i <= 10; i++) {
            Thread racerThread = new RacerThread(i);

            racers.add(racerThread);
            racerThread.start();
        }
       
        System.out.println("Todas as Threads foram iniciadas.");
    }
}

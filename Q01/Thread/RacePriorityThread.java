package Q01.Thread;
import java.util.ArrayList;
import java.util.List;

public class RacePriorityThread {
    public static void main(String[] args) {
        List<Thread> racers = new ArrayList<>();

        System.out.println("Iniciando a corrida com 10 Racers...");

        for (int i = 1; i <= 10; i++) {
            Thread racerThread = new RacerThread(i);
           
            if (i % 2 == 0) {
                racerThread.setPriority(Thread.MIN_PRIORITY);
            } else {
                racerThread.setPriority(Thread.MAX_PRIORITY);
            }
           
            racers.add(racerThread);
            racerThread.start();
        }
       
        System.out.println("Todas as Threads foram iniciadas.");
    }
}

package Q01.Runnable;
import java.util.ArrayList;
import java.util.List;

public class RaceJoinRunnable {
    public static void main(String[] args) {
        List<Thread> oddRacers = new ArrayList<>();
        List<Thread> evenRacers = new ArrayList<>();

        System.out.println("Iniciando a corrida com 10 Racers...\n");

        for (int i = 1; i <= 10; i++) {
            RacerRunnable racerTask = new RacerRunnable(i);
            Thread racerThread = new Thread(racerTask);
            
            if (i % 2 == 0) {
                evenRacers.add(racerThread);
            } else {
                oddRacers.add(racerThread);
            }
        }
        
        System.out.println("Iniciando a corrida com Racers ímpares...\n");
        
        for (Thread oddRacer : oddRacers) {
            oddRacer.start();
        }
        
        try {
            for (Thread oddRacer : oddRacers) {
                oddRacer.join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        
        System.out.println("\nTodas os Racers ímpares terminaram.\n");
        
        System.out.println("Iniciando a corrida com Racers pares...\n");

        for (Thread evenRacer : evenRacers) {
            evenRacer.start();
        }

        try {
            for (Thread evenRacer : evenRacers) {
                evenRacer.join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("\nCorrida completa. Thread principal finalizando...\n");
    }
}

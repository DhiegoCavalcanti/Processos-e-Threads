public class Produtor extends Thread {
    private Deposito deposito;
    private int tempoProducao;
    private static final int MAX_PRODUCAO = 100;

    public Produtor(Deposito deposito, int tempoProducao) {
        this.deposito = deposito;
        this.tempoProducao = tempoProducao;
    }

    @Override
    public void run() {
        for (int i = 0; i < MAX_PRODUCAO; i++) {
            if (deposito.colocar()) {
                // System.out.println("Produtor: Colocou item. Total: " + deposito.getNumItens());
            }

            try {
                Thread.sleep(tempoProducao);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
      
        System.out.println("Produtor FINALIZOU, produziu " + MAX_PRODUCAO + " caixas.");
    }
}
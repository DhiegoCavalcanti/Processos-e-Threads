public class Consumidor extends Thread {
    private Deposito deposito;
    private int tempoEspera; 
    private static final int MAX_CONSUMO = 20; 
    private static final int TEMPO_ESPERA_FALHA = 200;

    public Consumidor(Deposito deposito, int tempoConsumo) {
        this.deposito = deposito;
        this.tempoEspera = tempoConsumo; 
    }

    @Override
    public void run() {
        int caixasConsumidas = 0;
        
        while (caixasConsumidas < MAX_CONSUMO) { 
            boolean retiradaSucesso = deposito.retirar();
            
            if (retiradaSucesso) {
                caixasConsumidas++; 
                
                try {
                    Thread.sleep(tempoEspera); 
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            } else {
                try {
                    Thread.sleep(TEMPO_ESPERA_FALHA); 
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
        System.out.println(getName() + " FINALIZOU, consumiu " + MAX_CONSUMO + " caixas.");
    }
}

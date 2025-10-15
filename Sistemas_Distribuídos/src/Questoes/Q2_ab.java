package Questoes;

public class Q2_ab {
	// ========================= CLASSE DEPOSITO ==========================
	static class Deposito {
	    private int items = 0;
	    private final int capacidade = 100;

	    public synchronized int getNumItens() {
	        return items;
	    }

	    public synchronized void colocar() throws InterruptedException {
	        while (items == capacidade) {
	            wait(); // espera espaço disponível
	        }
	        items++;
	        System.out.println("Caixa colocada. Itens no depósito: " + items);
	        notifyAll(); // acorda consumidores
	    }

	    public synchronized void retirar() throws InterruptedException {
	        while (items == 0) {
	            wait(); // espera itens disponíveis
	        }
	        items--;
	        System.out.println("Caixa retirada. Itens no depósito: " + items);
	        notifyAll(); // acorda produtores
	    }

	    // ====================== CLASSE PRODUTOR =========================
	    static class Produtor extends Thread {
	        private final Deposito deposito;
	        private final int intervaloMs;
	        private final int totalProduzir = 100; // o produtor faz 100 colocações

	        public Produtor(Deposito deposito, int intervaloMs) {
	            this.deposito = deposito;
	            this.intervaloMs = intervaloMs;
	            setName("Produtor");
	        }

	        @Override
	        public void run() {
	            for (int i = 1; i <= totalProduzir; i++) {
	                try {
	                    deposito.colocar();
	                    System.out.printf("[%s] colocou caixa %d/%d%n", getName(), i, totalProduzir);
	                    Thread.sleep(intervaloMs);
	                } catch (InterruptedException e) {
	                    System.out.println("[Produtor] interrompido.");
	                    break;
	                }
	            }
	            System.out.println("[Produtor] terminou a produção de " + totalProduzir + " caixas.");
	        }
	    }

	    // ====================== CLASSE CONSUMIDOR =======================
	    static class Consumidor extends Thread {
	        private final Deposito deposito;
	        private final int intervaloMs;
	        private final int totalConsumir = 20; // cada consumidor consome 20 caixas

	        public Consumidor(Deposito deposito, int intervaloMs) {
	            this.deposito = deposito;
	            this.intervaloMs = intervaloMs;
	            setName("Consumidor-" + intervaloMs + "ms");
	        }

	        @Override
	        public void run() {
	            for (int i = 1; i <= totalConsumir; i++) {
	                try {
	                    deposito.retirar();
	                    System.out.printf("[%s] retirou caixa %d/%d%n", getName(), i, totalConsumir);
	                    Thread.sleep(intervaloMs);
	                } catch (InterruptedException e) {
	                    System.out.println("[" + getName() + "] interrompido.");
	                    break;
	                }
	            }
	            System.out.println("[" + getName() + "] terminou o consumo de " + totalConsumir + " caixas.");
	        }
	    }

	    // ========================= MÉTODO MAIN ==========================
	    public static void main(String[] args) throws InterruptedException {
	        Deposito dep = new Deposito();

	        Produtor p = new Produtor(dep, 50);
	        Consumidor c1 = new Consumidor(dep, 150);
	        Consumidor c2 = new Consumidor(dep, 100);
	        Consumidor c3 = new Consumidor(dep, 150);
	        Consumidor c4 = new Consumidor(dep, 100);
	        Consumidor c5 = new Consumidor(dep, 150);

	        // Inicia produtor e consumidores
	        p.start();
	        c1.start(); c2.start(); c3.start(); c4.start(); c5.start();

	        // Aguardar todos terminarem
	        p.join(); c1.join(); c2.join(); c3.join(); c4.join(); c5.join();

	        System.out.println("Execução do main da classe Deposito terminada.");
	        System.out.println("Estoque final: " + dep.getNumItens());
	    }
	}
}

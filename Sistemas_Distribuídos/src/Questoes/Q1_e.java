package Questoes;

public class Q1_e {
	static class Prioridade implements Runnable {
	    private final int id;

	    public Prioridade(int id) {
	        this.id = id;
	    }

	    @Override
	    public void run() {
	        while (true) {
	            System.out.println("Racer " + id + " – imprimindo");
	            try {
	                Thread.sleep(400);
	            } catch (InterruptedException e) {
	                break;
	            }
	        }
	    }

	    public static void main(String[] args) throws InterruptedException {
	        for (int i = 1; i <= 10; i++) {
	            Thread t = new Thread(new Prioridade(i), "Racer-" + i);

	            // Alternando prioridades para testar o efeito
	            if (i <= 5) {
	                t.setPriority(Thread.MIN_PRIORITY); // prioridade baixa (1)
	            } else if (i <= 8) {
	                t.setPriority(Thread.NORM_PRIORITY); // prioridade média (5)
	            } else {
	                t.setPriority(Thread.MAX_PRIORITY); // prioridade alta (10)
	            }

	            t.start();
	        }

	        // Deixa "correr" por alguns segundos
	        Thread.sleep(5000);
	        System.out.println("Encerrando corrida...");
	        System.exit(0);
	    }
	}
}

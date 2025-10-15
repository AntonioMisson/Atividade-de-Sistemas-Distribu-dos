package Questoes;

public class Q1_b_Runnable {
	static class RacerRunnable implements Runnable {
	    private int i;

	    // Construtor recebe o identificador
	    public RacerRunnable(int i) {
	        this.i = i;
	    }

	    @Override
	    public void run() {
	        while (true) {
	            System.out.println("Racer " + i + " – imprimindo (Runnable)");
	            try {
	                Thread.sleep(500); // pausa para não travar o console
	            } catch (InterruptedException e) {
	                break; // permite sair do loop se a thread for interrompida
	            }
	        }
	    }

	    public static void main(String[] args) {
	        // Criando e iniciando duas threads usando Runnable
	        Thread t1 = new Thread(new RacerRunnable(1));
	        Thread t2 = new Thread(new RacerRunnable(2));

	        t1.start();
	        t2.start();
	    }
	}
}

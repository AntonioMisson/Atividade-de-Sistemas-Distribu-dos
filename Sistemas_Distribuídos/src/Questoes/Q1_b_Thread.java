package Questoes;

public class Q1_b_Thread {
	static class RacerThread extends Thread {
	    private int i;

	    // Construtor recebe o identificador
	    public RacerThread(int i) {
	        this.i = i;
	    }

	    @Override
	    public void run() {
	        while (true) {
	            System.out.println("Racer " + i + " – imprimindo (Thread)");
	            try {
	                Thread.sleep(500);
	            } catch (InterruptedException e) {
	                break;
	            }
	        }
	    }

	    public static void main(String[] args) {
	        // Criando e iniciando duas threads usando herança de Thread
	        RacerThread r1 = new RacerThread(1);
	        RacerThread r2 = new RacerThread(2);

	        r1.start();
	        r2.start();
	    }
	}
}

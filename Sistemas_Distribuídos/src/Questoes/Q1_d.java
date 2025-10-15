package Questoes;

public class Q1_d {
	static class Racer implements Runnable {
	    private final int id;

	    public Racer(int id) {
	        this.id = id;
	    }

	    @Override
	    public void run() {
	        while (true) {
	            System.out.println("Racer " + id + " – imprimindo");
	            try {
	                // cada Racer "descansa" um pouco entre as impressões
	                Thread.sleep(500);
	            } catch (InterruptedException e) {
	                break; // termina se for interrompido
	            }
	        }
	    }

	    public static void main(String[] args) throws InterruptedException {
	        for (int i = 1; i <= 10; i++) {
	            Thread t = new Thread(new Racer(i));
	            t.start();
	        }
	    }
	}
}

package Questoes;

public class Q1_f_1000 {
	static class RacerMil implements Runnable {
	    private final int id;

	    public RacerMil(int id) {
	        this.id = id;
	    }

	    @Override
	    public void run() {
	        for (int c = 1; c <= 1000; c++) {
	            System.out.println("Racer " + id + " – imprimindo " + c + "/1000");
	            
	        }
	    }

	    public static void main(String[] args) {
	        for (int i = 1; i <= 10; i++) {
	            Thread t = new Thread(new RacerMil(i));
	            t.start();
	        }
	    }
	}
}

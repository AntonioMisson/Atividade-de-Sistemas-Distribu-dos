package Questoes;

import java.util.ArrayList;
import java.util.List;

public class Q1_f_impar {
	static class RaceImpares {
	    static class Racer implements Runnable {
	        private final int id;

	        public Racer(int id) {
	            this.id = id;
	        }

	        @Override
	        public void run() {
	            for (int c = 1; c <= 1000; c++) {
	                System.out.println("Racer " + id + " – imprimindo " + c + "/1000");
	            }
	        }
	    }

	    public static void main(String[] args) throws InterruptedException {
	        List<Thread> impares = new ArrayList<>();
	        List<Thread> pares = new ArrayList<>();

	        // cria as threads (1..10), separando ímpares e pares
	        for (int i = 1; i <= 10; i++) {
	            Thread t = new Thread(new Racer(i), "Racer-" + i);
	            if (i % 2 == 1)
	                impares.add(t);
	            else
	                pares.add(t);
	        }

	        // executa os ímpares primeiro
	        for (Thread t : impares) t.start();
	        for (Thread t : impares) t.join(); // espera todos os ímpares terminarem

	        // depois executa os pares
	        for (Thread t : pares) t.start();
	        for (Thread t : pares) t.join(); // espera todos os pares

	        System.out.println("Corrida finalizada: ímpares correram antes dos pares!");
	    }
	}
}

package Questoes;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Q1_c {
	static class Race {

	    // Tarefa do "corredor"
	    static class Racer implements Runnable {
	        private final int id;

	        public Racer(int id) {
	            this.id = id;
	        }

	        @Override
	        public void run() {
	            // while(true), como pedido — com saída limpa via interrupção
	            while (true) {
	                // Mensagem pedida
	                System.out.println("Racer " + id + " – imprimindo");

	                // Pequena pausa (pseudo-ritmo diferente por thread)
	                try {
	                    // variação aleatória deixa a corrida “imprevisível”
	                    Thread.sleep(ThreadLocalRandom.current().nextInt(50, 120));
	                } catch (InterruptedException e) {
	                    
	                    break;
	                }
	            }
	            
	        }
	    }

	    public static void main(String[] args) throws InterruptedException {
	        final int NUM_RACERS = 10;
	        final long DURACAO_MS = 2500; // ~2,5s para facilitar prints

	        List<Thread> threads = new ArrayList<>(NUM_RACERS);

	        // Cria 10 racers com identificadores 1..10
	        for (int i = 1; i <= NUM_RACERS; i++) {
	            Thread t = new Thread(new Racer(i), "Racer-" + i);
	            
	            threads.add(t);
	        }

	        // Inicia todos
	        threads.forEach(Thread::start);

	        // Deixa “correr” por um tempo
	        Thread.sleep(DURACAO_MS);

	        // Interrompe todos para encerrar o programa
	        for (Thread t : threads) t.interrupt();

	        // Aguarda terminarem
	        for (Thread t : threads) t.join();
	    }
	}
}

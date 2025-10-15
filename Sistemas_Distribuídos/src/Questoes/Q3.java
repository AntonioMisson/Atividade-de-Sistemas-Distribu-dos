package Questoes;

public class Q3 {
	 // ========================= CLASSE DEPOSITO ==========================
    static class Deposito {
        private int items = 0;
        private final int capacidade = 100;

        public synchronized int getNumItens() {
            return items;
        }

        // Permite colocar até atingir a capacidade
        public synchronized void colocar() throws InterruptedException {
            while (items == capacidade) {
                wait();
            }
            items++;
            System.out.println("Caixa colocada. Itens no depósito: " + items);
            notifyAll();
        }

        // Só retira se houver itens > 0
        public synchronized void retirar() throws InterruptedException {
            while (items == 0) {
                System.out.println("Depósito vazio. Aguardando reposição...");
                wait();
            }
            items--;
            System.out.println("Caixa retirada. Itens no depósito: " + items);
            notifyAll();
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
                int consumidos = 0;

                while (consumidos < totalConsumir) {
                    try {
                        synchronized (deposito) {
                            if (deposito.getNumItens() > 0) {
                                deposito.retirar(); // consegue retirar
                                consumidos++;
                                System.out.printf("[%s] retirou caixa %d/%d%n",
                                        getName(), consumidos, totalConsumir);
                            } else {
                                // depósito vazio → aguarda 200 ms e tenta de novo
                                System.out.printf("[%s] depósito vazio, aguardando 200ms...%n", getName());
                            }
                        }
                        Thread.sleep(200); // espera antes de tentar de novo
                    } catch (InterruptedException e) {
                        System.out.println("[" + getName() + "] interrompido.");
                        break;
                    }
                }

                System.out.println("[" + getName() + "] terminou o consumo de " + totalConsumir + " caixas.");
            }
        }
    }

    // ========================= MÉTODO MAIN  ==========================
    public static void main(String[] args) throws InterruptedException {
        Deposito dep = new Deposito();

        Deposito.Produtor p = new Deposito.Produtor(dep, 50);
        Deposito.Consumidor c1 = new Deposito.Consumidor(dep, 150);
        Deposito.Consumidor c2 = new Deposito.Consumidor(dep, 100);
        Deposito.Consumidor c3 = new Deposito.Consumidor(dep, 150);
        Deposito.Consumidor c4 = new Deposito.Consumidor(dep, 100);
        Deposito.Consumidor c5 = new Deposito.Consumidor(dep, 150);

        // Inicia produtor e consumidores
        p.start();
        c1.start(); c2.start(); c3.start(); c4.start(); c5.start();

        // Aguarda todos terminarem
        p.join(); c1.join(); c2.join(); c3.join(); c4.join(); c5.join();

        System.out.println("Execução do main da classe Q2_cd terminada.");
        System.out.println("Estoque final: " + dep.getNumItens());
    }
}

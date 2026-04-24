public class Main {
    public static void main(String[] args) {
        Sportello sportello = new Sportello(2);
         Cliente[] clienti = new Cliente[8];

         for (int i = 0; i < 8; i++) {
             clienti[i] = new Cliente(sportello, i+1);
             clienti[i].start();
         }

         try {
             for (Cliente cliente : clienti) {
                 cliente.join();
             }
         } catch (InterruptedException e){
             System.out.println("Errore: " + e);
         }

         sportello.finish();
    }
}
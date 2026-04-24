public class Sportello{
    private int numCassieri;
    private int clienti_Serviti = 0;
    private int clienti_Abbandonati = 0;

    public Sportello(int numCassieri) {
        this.numCassieri = numCassieri;
    }

    public synchronized boolean serviCliente(int id, long currentTime) throws InterruptedException{
        while (numCassieri == 0) {
                wait(5000);
        }
        if ((currentTime+5000) > System.currentTimeMillis()) {
            numCassieri--;

                Thread.sleep((int) (Math.random() * 2000 + 2000));
                System.out.println("Cliente " + id + " è stato servito.");
                numCassieri++;
                clienti_Serviti++;
                notify();
                return true;
        } else {
            System.out.println("Cliente " + id + " ha abbandonato.");
            clienti_Abbandonati++;
            return false;
        }
    }

    public void finish() {
        System.out.println("Clienti Serviti: " + clienti_Serviti);
        System.out.println("Clienti Abbandonati: " + clienti_Abbandonati);
    }
}

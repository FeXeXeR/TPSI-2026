public class Cliente extends Thread {
    private Sportello sportello;
    private int id;

    public Cliente(Sportello sportello, int id) {
        this.sportello = sportello;
        this.id = id;
    }

    public void run() {
        try {
            wait((int)(Math.random()*2000+1000));
            sportello.serviCliente(id, System.currentTimeMillis());
        } catch (InterruptedException e) {
            System.out.println("Errore: " + e);
        }
    }
}

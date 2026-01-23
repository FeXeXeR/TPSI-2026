import javax.xml.crypto.Data;
import java.util.ArrayList;

public class DatabaseSimulato {
    ArrayList<String> camereOccupate = new ArrayList<>();
    private boolean connessioneAttiva = true;
    public boolean isCameraDisponibile(String numeroCamera) {
        try {
            if(!connessioneAttiva) { throw new DatabaseException("Connessione al Database persa"); }
            for (String camera : camereOccupate) {
                if(camera.equalsIgnoreCase(numeroCamera)) { return false; }
                if((int)(Math.random()*100) <= 5) {
                    connessioneAttiva = false;
                }
            }
        } catch (DatabaseException e) {
            System.out.println("Errore: " + e);
        }
        return true;
    }

    public void salvaPrenotazione(String numeroCamera, String nomeCliente) throws DatabaseException {
            if(!connessioneAttiva) { throw new DatabaseException("Connessione al Database persa"); }
            if((int)(Math.random()*100) <= 3) { throw new DatabaseException("Errore di scrittura"); }
            camereOccupate.add(numeroCamera);
    }

    public void ripristinaConnessione() {
        connessioneAttiva = true;
    }
}

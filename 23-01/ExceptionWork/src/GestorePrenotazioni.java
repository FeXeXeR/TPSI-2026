public class GestorePrenotazioni {
    private DatabaseSimulato db;

    public void prenota(String nomeCliente, String numeroCamera) throws PrenotazioneException, CameraOccupataException {
        if(nomeCliente.trim().replaceAll("//s", "").isEmpty()) {
            boolean isCameraDisponibile = db.isCameraDisponibile(numeroCamera);
            if(!isCameraDisponibile) { throw new CameraOccupataException("Camera " + numeroCamera + " è occupata."); }
            try {
                db.salvaPrenotazione(numeroCamera, nomeCliente);
            } catch (DatabaseException e) {
                throw new PrenotazioneException("Test");
            }
            System.out.println("Prenotazione Confermata");
        }
    }
}

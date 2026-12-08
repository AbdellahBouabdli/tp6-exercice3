public class FacadeReservation {
    private ServiceVol serviceVol;
    private ServiceHotel serviceHotel;
    private ServicePaiement servicePaiement;

    public FacadeReservation(ServiceVol serviceVol, ServiceHotel serviceHotel, ServicePaiement servicePaiement) {
        this.serviceVol = serviceVol;
        this.serviceHotel = serviceHotel;
        this.servicePaiement = servicePaiement;
    }

    public boolean reserverVoyage(String v, String h, double m) {
        System.out.println("--- Démarrage de la réservation : Vol " + v + ", Hôtel " + h + " ---");
        if (!serviceVol.verifier() || !serviceVol.reserver()) {
            return false;
        }
        if (!serviceHotel.verifier() || !serviceHotel.reserver()) {
            serviceVol.annuler();
            return false;
        }
        if (!servicePaiement.payer(m)) {
            serviceHotel.annuler();
            serviceVol.annuler();
            return false;
        }
        System.out.println("Voyage réservé avec succès.");
        return true;
    }

    public void annulerVoyage() {
        System.out.println("--- Annulation du voyage ---");
        servicePaiement.rembourser();
        serviceHotel.annuler();
        serviceVol.annuler();
    }
}
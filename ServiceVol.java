public class ServiceVol {
    private boolean disponible;

    public ServiceVol(boolean disponible) {
        this.disponible = disponible;
    }

    public boolean verifier() {
        return disponible;
    }

    public boolean reserver() {
        if (disponible) {
            System.out.println("Vol réservé.");
            return true;
        }
        System.out.println("Vol indisponible.");
        return false;
    }

    public void annuler() {
        System.out.println("Réservation de vol annulée.");
    }
}
public class ServiceHotel {
    private boolean disponible;

    public ServiceHotel(boolean disponible) {
        this.disponible = disponible;
    }

    public boolean verifier() {
        return disponible;
    }

    public boolean reserver() {
        if (disponible) {
            System.out.println("Hôtel réservé.");
            return true;
        }
        System.out.println("Hôtel indisponible.");
        return false;
    }

    public void annuler() {
        System.out.println("Réservation d'hôtel annulée.");
    }
}
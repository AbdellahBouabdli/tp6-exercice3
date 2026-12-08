public class ServicePaiement {
    private double montant;

    public ServicePaiement(double montant) {
        this.montant = montant;
    }

    public boolean payer(double m) {
        if (m > 0 && m <= montant) {
            montant -= m;
            System.out.println("Paiement de " + m + " accepté. Solde restant : " + montant);
            return true;
        }
        System.out.println("Paiement insuffisant ou invalide pour le montant : " + m);
        return false;
    }

    public void rembourser() {
        System.out.println("Paiement remboursé.");
    }
}
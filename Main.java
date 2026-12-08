public class Main {
    public static void main(String[] args) {
        // 1. Complete reservation with all availabilities confirmed
        FacadeReservation facadeOk = new FacadeReservation(
                new ServiceVol(true),
                new ServiceHotel(true),
                new ServicePaiement(5000.0)
        );
        boolean res1 = facadeOk.reserverVoyage("AF101", "Hotel Atlas", 2500.0);
        System.out.println("Résultat test 1 : " + res1 + "\n");

        // 2. Unavailable flight
        FacadeReservation facadeVolIndispo = new FacadeReservation(
                new ServiceVol(false),
                new ServiceHotel(true),
                new ServicePaiement(5000.0)
        );
        boolean res2 = facadeVolIndispo.reserverVoyage("AF102", "Hotel Atlas", 2500.0);
        System.out.println("Résultat test 2 : " + res2 + "\n");

        // 3. Unavailable hotel
        FacadeReservation facadeHotelIndispo = new FacadeReservation(
                new ServiceVol(true),
                new ServiceHotel(false),
                new ServicePaiement(5000.0)
        );
        boolean res3 = facadeHotelIndispo.reserverVoyage("AF103", "Hotel Palais", 2500.0);
        System.out.println("Résultat test 3 : " + res3 + "\n");

        // 4. Insufficient payment
        FacadeReservation facadePaiementInsuffisant = new FacadeReservation(
                new ServiceVol(true),
                new ServiceHotel(true),
                new ServicePaiement(1000.0)
        );
        boolean res4 = facadePaiementInsuffisant.reserverVoyage("AF104", "Hotel Atlas", 2500.0);
        System.out.println("Résultat test 4 : " + res4 + "\n");

        // 5. Cancel an existing reservation
        facadeOk.annulerVoyage();
    }
}
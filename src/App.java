import services.MedicamentService;
import services.VenteService;
import views.AdminView;

public class App {
    public static void main(String[] args) throws Exception {
        int choice;
        do {
            choice = AdminView.menu();
            switch (choice) {

                
                case 1:
                    var med = AdminView.saisieMedicament();
                    var resultat = MedicamentService.addMedicament(med);
                    if (resultat.equals("OK")) {
                        System.out.println(
                            " Médicament ajouté avec succès !"
                        );
                    } else {
                        System.out.println(resultat);
                    }
                    break;

                
                case 2:
                    var medicaments = MedicamentService.getAllMedicaments();
                    AdminView.afficherMedicaments(medicaments);
                    break;

                
                case 3:
                    var saisie = AdminView.saisieVente();
                    if (saisie != null) {
                        String codeMed  = saisie[0];
                        int quantite    = Integer.parseInt(saisie[1]);
                        var res = VenteService.enregistrerVente(
                            codeMed, quantite
                        );
                        if (res.startsWith("OK")) {
                            double montant = Double.parseDouble(
                                res.split(":")[1]
                            );
                            System.out.printf(
                                " Vente enregistrée ! Montant : %.0f CFA%n",
                                montant
                            );
                        } else {
                            System.out.println(res);
                        }
                    }
                    break;

                
                case 4:
                    var filtre = AdminView.saisieFiltre();
                    var ventes = filtre.isBlank()
                        ? VenteService.getAllVentes()
                        : VenteService.getVentesByCodeMedicament(filtre);
                    AdminView.afficherVentes(ventes);
                    break;

                
                case 5:
                    var stockFaible = MedicamentService.getStockFaible();
                    AdminView.afficherStockFaible(stockFaible);
                    break;

                
                case 6:
                    System.out.println("Au revoir ! ⚕");
                    break;

                default:
                    System.out.println(
                        "Choix invalide. Veuillez réessayer."
                    );
            }
        } while (choice != 6);
    }
}
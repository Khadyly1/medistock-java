package services;

import java.util.ArrayList;
import entity.Medicament;
import entity.Vente;

public final class VenteService {

    private static ArrayList<Vente> ventes = new ArrayList<>();
    private static int compteurCode = 1;

    // Constructeur privé — classe non instanciable
    private VenteService() {}

    // ── Feat 2 : Enregistrer une vente ───────────────────────
    public static String enregistrerVente(String codeMedicament, int quantite) {

        // Règle : médicament doit exister
        Medicament med = MedicamentService.findByCode(codeMedicament);
        if (med == null) {
            return "ERREUR : Aucun médicament trouvé avec ce code.";
        }

        // Règle : quantité positive
        if (quantite <= 0) {
            return "ERREUR : La quantité vendue doit être positive.";
        }

        // Règle : stock suffisant
        if (quantite > med.getQuantiteStock()) {
            return "ERREUR : Stock insuffisant. Stock disponible : "
                   + med.getQuantiteStock() + " unité(s).";
        }

        // Calcul montant total
        double montant = quantite * med.getPrixUnitaire();

        // Générer le code de vente
        String codeVente = "VNT-" + String.format("%04d", compteurCode++);

        // Créer la vente
        Vente vente = new Vente(codeVente, med, quantite, montant);
        ventes.add(vente);

        // Décrémenter le stock
        MedicamentService.updateStock(med, med.getQuantiteStock() - quantite);

        return "OK:" + montant;
    }

    // ── Feat 4 : Lister toutes les ventes ────────────────────
    public static ArrayList<Vente> getAllVentes() {
        return ventes;
    }

    // ── Filtrer les ventes par code médicament ────────────────
    public static ArrayList<Vente> getVentesByCodeMedicament(String code) {
        ArrayList<Vente> filtrees = new ArrayList<>();
        for (Vente v : ventes) {
            if (v.getMedicament().getCode().equalsIgnoreCase(code)) {
                filtrees.add(v);
            }
        }
        return filtrees;
    }

    // ── Total des recettes ────────────────────────────────────
    public static double getTotalRecettes() {
        double total = 0;
        for (Vente v : ventes) {
            total += v.getMontantTotal();
        }
        return total;
    }
}
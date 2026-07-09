package services;

import java.util.ArrayList;
import entity.Medicament;
import entity.Vente;

public final class VenteService {

    private static ArrayList<Vente> ventes = new ArrayList<>();
    private static int compteurCode = 1;

    private VenteService() {}

    
    public static String enregistrerVente(String codeMedicament, int quantite) {

       
        Medicament med = MedicamentService.findByCode(codeMedicament);
        if (med == null) {
            return "ERREUR : Aucun médicament trouvé avec ce code.";
        }

        
        if (quantite <= 0) {
            return "ERREUR : La quantité vendue doit être positive.";
        }

        
        if (quantite > med.getQuantiteStock()) {
            return "ERREUR : Stock insuffisant. Stock disponible : "
                   + med.getQuantiteStock() + " unité(s).";
        }

        
        double montant = quantite * med.getPrixUnitaire();

        
        String codeVente = "VNT-" + String.format("%04d", compteurCode++);

        
        Vente vente = new Vente(codeVente, med, quantite, montant);
        ventes.add(vente);

        
        MedicamentService.updateStock(med, med.getQuantiteStock() - quantite);

        return "OK:" + montant;
    }

    
    public static ArrayList<Vente> getAllVentes() {
        return ventes;
    }

        public static ArrayList<Vente> getVentesByCodeMedicament(String code) {
        ArrayList<Vente> filtrees = new ArrayList<>();
        for (Vente v : ventes) {
            if (v.getMedicament().getCode().equalsIgnoreCase(code)) {
                filtrees.add(v);
            }
        }
        return filtrees;
    }

    
    public static double getTotalRecettes() {
        double total = 0;
        for (Vente v : ventes) {
            total += v.getMontantTotal();
        }
        return total;
    }
}
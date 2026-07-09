package services;

import java.util.ArrayList;
import entity.Medicament;
import entity.TypeMedicament;

public final class MedicamentService {

    private static ArrayList<Medicament> medicaments = new ArrayList<>();

    
    private MedicamentService() {}

    
    public static String addMedicament(Medicament m) {
        
        if (codeExiste(m.getCode())) {
            return "ERREUR : Ce code médicament existe déjà.";
        }
        
        if (m.getPrixUnitaire() <= 0) {
            return "ERREUR : Le prix unitaire doit être positif.";
        }
        
        if (m.getQuantiteStock() < 0) {
            return "ERREUR : La quantité en stock doit être positive ou nulle.";
        }
        medicaments.add(m);
        return "OK";
    }

    
    public static ArrayList<Medicament> getAllMedicaments() {
        return medicaments;
    }

    
    public static ArrayList<Medicament> getAllMedicaments(TypeMedicament type) {
        ArrayList<Medicament> filtres = new ArrayList<>();
        for (Medicament m : medicaments) {
            if (m.getType() == type) {
                filtres.add(m);
            }
        }
        return filtres;
    }

    
    public static Medicament findByCode(String code) {
        for (Medicament m : medicaments) {
            if (m.getCode().equalsIgnoreCase(code)) {
                return m;
            }
        }
        return null;
    }

    
    public static ArrayList<Medicament> getStockFaible() {
        ArrayList<Medicament> faible = new ArrayList<>();
        for (Medicament m : medicaments) {
            if (m.getQuantiteStock() <= 10) {
                faible.add(m);
            }
        }
        return faible;
    }

    
    private static boolean codeExiste(String code) {
        for (Medicament m : medicaments) {
            if (m.getCode().equalsIgnoreCase(code)) {
                return true;
            }
        }
        return false;
    }

    
    public static void updateStock(Medicament m, int nouvelleQte) {
        m.setQuantiteStock(nouvelleQte);
    }
}
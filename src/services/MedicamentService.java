package services;

import java.util.ArrayList;
import entity.Medicament;
import entity.TypeMedicament;

public final class MedicamentService {

    private static ArrayList<Medicament> medicaments = new ArrayList<>();

    // Constructeur privé — classe non instanciable
    private MedicamentService() {}

    // ── Feat 1 : Ajouter un médicament ───────────────────────
    public static String addMedicament(Medicament m) {
        // Règle : code unique
        if (codeExiste(m.getCode())) {
            return "ERREUR : Ce code médicament existe déjà.";
        }
        // Règle : prix positif
        if (m.getPrixUnitaire() <= 0) {
            return "ERREUR : Le prix unitaire doit être positif.";
        }
        // Règle : quantité positive ou nulle
        if (m.getQuantiteStock() < 0) {
            return "ERREUR : La quantité en stock doit être positive ou nulle.";
        }
        medicaments.add(m);
        return "OK";
    }

    // ── Lister tous les médicaments ───────────────────────────
    public static ArrayList<Medicament> getAllMedicaments() {
        return medicaments;
    }

    // ── Filtrer par type ──────────────────────────────────────
    public static ArrayList<Medicament> getAllMedicaments(TypeMedicament type) {
        ArrayList<Medicament> filtres = new ArrayList<>();
        for (Medicament m : medicaments) {
            if (m.getType() == type) {
                filtres.add(m);
            }
        }
        return filtres;
    }

    // ── Trouver par code ──────────────────────────────────────
    public static Medicament findByCode(String code) {
        for (Medicament m : medicaments) {
            if (m.getCode().equalsIgnoreCase(code)) {
                return m;
            }
        }
        return null;
    }

    // ── Médicaments en stock faible (≤ 10) ───────────────────
    public static ArrayList<Medicament> getStockFaible() {
        ArrayList<Medicament> faible = new ArrayList<>();
        for (Medicament m : medicaments) {
            if (m.getQuantiteStock() <= 10) {
                faible.add(m);
            }
        }
        return faible;
    }

    // ── Vérifier unicité du code ──────────────────────────────
    private static boolean codeExiste(String code) {
        for (Medicament m : medicaments) {
            if (m.getCode().equalsIgnoreCase(code)) {
                return true;
            }
        }
        return false;
    }

    // ── Mettre à jour le stock ────────────────────────────────
    public static void updateStock(Medicament m, int nouvelleQte) {
        m.setQuantiteStock(nouvelleQte);
    }
}
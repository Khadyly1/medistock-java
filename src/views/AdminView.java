package views;

import java.time.LocalDate;
import java.util.ArrayList;

import entity.Medicament;
import entity.TypeMedicament;
import entity.Vente;
import services.MedicamentService;
import services.VenteService;

public final class AdminView {

    // Constructeur privé — classe non instanciable
    private AdminView() {}

    // ════════════════════════════════════════════════════════
    //  MENU PRINCIPAL
    // ════════════════════════════════════════════════════════
    public static int menu() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║       ⚕  MEDISTOCK ⚕            ║");
        System.out.println("║   Gestion de Pharmacie           ║");
        System.out.println("╠══════════════════════════════════╣");
        System.out.println("║  1. Ajouter un médicament        ║");
        System.out.println("║  2. Lister les médicaments       ║");
        System.out.println("║  3. Enregistrer une vente        ║");
        System.out.println("║  4. Lister les ventes            ║");
        System.out.println("║  5. Médicaments stock faible     ║");
        System.out.println("║  6. Quitter                      ║");
        System.out.println("╚══════════════════════════════════╝");
        return Integer.parseInt(
            System.console().readLine("Entrez votre choix : ")
        );
    }

    // ════════════════════════════════════════════════════════
    //  SAISIE D'UN MÉDICAMENT
    // ════════════════════════════════════════════════════════
    public static Medicament saisieMedicament() {
        System.out.println("\n── Ajouter un Médicament ──");

        String code = System.console().readLine("Code (ex: PARA500) : ");
        String nom  = System.console().readLine("Nom (ex: Paracétamol 500mg) : ");

        double prix = Double.parseDouble(
            System.console().readLine("Prix unitaire (CFA) : ")
        );
        int qte = Integer.parseInt(
            System.console().readLine("Quantité en stock : ")
        );

        String dateStr = System.console().readLine(
            "Date d'expiration (YYYY-MM-DD) : "
        );
        LocalDate dateExp = LocalDate.parse(dateStr);

        TypeMedicament type = selectTypeMedicament();

        return new Medicament(code, nom, prix, qte, dateExp, type);
    }

    // ════════════════════════════════════════════════════════
    //  SÉLECTIONNER UN TYPE DE MÉDICAMENT
    // ════════════════════════════════════════════════════════
    public static TypeMedicament selectTypeMedicament() {
        System.out.println("\nSélectionnez un type de médicament :");
        var types = TypeMedicament.getAllTypes();
        for (int i = 0; i < types.length; i++) {
            System.out.println(i + ". " + types[i]);
        }
        int index = Integer.parseInt(
            System.console().readLine("Entrez le numéro du type : ")
        );
        return types[index];
    }

    // ════════════════════════════════════════════════════════
    //  AFFICHER LES MÉDICAMENTS
    // ════════════════════════════════════════════════════════
    public static void afficherMedicaments(ArrayList<Medicament> medicaments) {
        System.out.println("\n── Liste des Médicaments ──");
        if (medicaments.isEmpty()) {
            System.out.println("Aucun médicament enregistré.");
        } else {
            System.out.println(
                String.format("%-5s %-10s %-25s %-12s %-8s %-12s %-12s",
                "ID", "Code", "Nom", "Prix(CFA)", "Stock", "Expiration", "Type")
            );
            System.out.println("-".repeat(90));
            for (Medicament m : medicaments) {
                System.out.println(
                    String.format("%-5d %-10s %-25s %-12.0f %-8d %-12s %-12s",
                    m.getId(),
                    m.getCode(),
                    m.getNom(),
                    m.getPrixUnitaire(),
                    m.getQuantiteStock(),
                    m.getDateExpiration(),
                    m.getType().name())
                );
                // Alerte stock faible
                if (m.getQuantiteStock() <= 10) {
                    System.out.println(
                        "   ⚠ STOCK FAIBLE : " + m.getNom()
                        + " (" + m.getQuantiteStock() + " restant(s))"
                    );
                }
            }
        }
    }

    // ════════════════════════════════════════════════════════
    //  SAISIE D'UNE VENTE
    // ════════════════════════════════════════════════════════
    public static String[] saisieVente() {
        System.out.println("\n── Enregistrer une Vente ──");

        // Afficher les médicaments disponibles
        var medicaments = MedicamentService.getAllMedicaments();
        if (medicaments.isEmpty()) {
            System.out.println(
                "Aucun médicament disponible. Ajoutez-en d'abord."
            );
            return null;
        }
        afficherMedicaments(medicaments);

        String code = System.console().readLine(
            "\nCode du médicament à vendre : "
        );
        String qte  = System.console().readLine("Quantité vendue : ");

        return new String[]{code, qte};
    }

    // ════════════════════════════════════════════════════════
    //  AFFICHER LES VENTES
    // ════════════════════════════════════════════════════════
    public static void afficherVentes(ArrayList<Vente> ventes) {
        System.out.println("\n── Liste des Ventes ──");
        if (ventes.isEmpty()) {
            System.out.println("Aucune vente enregistrée.");
        } else {
            System.out.println(
                String.format("%-12s %-25s %-10s %-8s %-14s %-20s",
                "Code vente", "Médicament", "Code méd.", "Qté",
                "Montant(CFA)", "Date/Heure")
            );
            System.out.println("-".repeat(95));
            for (Vente v : ventes) {
                System.out.println(
                    String.format("%-12s %-25s %-10s %-8d %-14.0f %-20s",
                    v.getCode(),
                    v.getMedicament().getNom(),
                    v.getMedicament().getCode(),
                    v.getQuantiteVendue(),
                    v.getMontantTotal(),
                    v.getDateHeure())
                );
            }
            System.out.printf(
                "%nTotal recettes : %.0f CFA%n",
                VenteService.getTotalRecettes()
            );
        }
    }

    // ════════════════════════════════════════════════════════
    //  FILTRE DES VENTES PAR CODE MÉDICAMENT
    // ════════════════════════════════════════════════════════
    public static String saisieFiltre() {
        return System.console().readLine(
            "Code médicament à filtrer (laisser vide pour tout voir) : "
        );
    }

    // ════════════════════════════════════════════════════════
    //  AFFICHER STOCK FAIBLE
    // ════════════════════════════════════════════════════════
    public static void afficherStockFaible(ArrayList<Medicament> medicaments) {
        System.out.println("\n── ⚠ Médicaments en Stock Faible (≤ 10) ──");
        if (medicaments.isEmpty()) {
            System.out.println("✓ Tous les médicaments ont un stock suffisant.");
        } else {
            afficherMedicaments(medicaments);
        }
    }
}
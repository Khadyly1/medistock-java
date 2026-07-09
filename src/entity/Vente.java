package entity;

import java.time.LocalDateTime;

public class Vente {

    private static int compteur = 0;
    private int id;
    private String code;
    private Medicament medicament;
    private int quantiteVendue;
    private double montantTotal;
    private LocalDateTime dateHeure;

    public Vente(String code, Medicament medicament,
                 int quantiteVendue, double montantTotal) {
        this.id             = ++compteur;
        this.code           = code;
        this.medicament     = medicament;
        this.quantiteVendue = quantiteVendue;
        this.montantTotal   = montantTotal;
        this.dateHeure      = LocalDateTime.now();
    }

    // ── Getters ──────────────────────────────────────────────
    public int getId()                   { return id; }
    public String getCode()              { return code; }
    public Medicament getMedicament()    { return medicament; }
    public int getQuantiteVendue()       { return quantiteVendue; }
    public double getMontantTotal()      { return montantTotal; }
    public LocalDateTime getDateHeure()  { return dateHeure; }

    @Override
    public String toString() {
        return "Code=" + code
             + ", Médicament=" + medicament.getNom()
             + " (" + medicament.getCode() + ")"
             + ", Quantité=" + quantiteVendue
             + ", Montant=" + montantTotal + " CFA"
             + ", Date=" + dateHeure;
    }
}
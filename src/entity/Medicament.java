package entity;

import java.time.LocalDate;

public class Medicament {

    private static int compteur = 0;
    private int id;
    private String code;
    private String nom;
    private double prixUnitaire;
    private int quantiteStock;
    private LocalDate dateExpiration;
    private TypeMedicament type;

    public Medicament(String code, String nom, double prixUnitaire,
                      int quantiteStock, LocalDate dateExpiration,
                      TypeMedicament type) {
        this.id             = ++compteur;
        this.code           = code;
        this.nom            = nom;
        this.prixUnitaire   = prixUnitaire;
        this.quantiteStock  = quantiteStock;
        this.dateExpiration = dateExpiration;
        this.type           = type;
    }

    // ── Getters ──────────────────────────────────────────────
    public int getId()                  { return id; }
    public String getCode()             { return code; }
    public String getNom()              { return nom; }
    public double getPrixUnitaire()     { return prixUnitaire; }
    public int getQuantiteStock()       { return quantiteStock; }
    public LocalDate getDateExpiration(){ return dateExpiration; }
    public TypeMedicament getType()     { return type; }

    // ── Setters ──────────────────────────────────────────────
    public void setCode(String code)                   { this.code = code; }
    public void setNom(String nom)                     { this.nom = nom; }
    public void setPrixUnitaire(double prix)           { this.prixUnitaire = prix; }
    public void setQuantiteStock(int qte)              { this.quantiteStock = qte; }
    public void setDateExpiration(LocalDate date)      { this.dateExpiration = date; }
    public void setType(TypeMedicament type)           { this.type = type; }

    @Override
    public String toString() {
        return "Id=" + id
             + ", Code=" + code
             + ", Nom=" + nom
             + ", Prix=" + prixUnitaire + " CFA"
             + ", Stock=" + quantiteStock
             + ", Expiration=" + dateExpiration
             + ", Type=" + type.name();
    }
}
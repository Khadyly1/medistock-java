package entity;

public enum TypeMedicament {
    COMPRIMES,
    SIROP,
    INJECTABLE,
    CREME,
    AUTRE;

    public static TypeMedicament[] getAllTypes() {
        return TypeMedicament.values();
    }
}
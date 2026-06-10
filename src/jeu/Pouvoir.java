package jeu;

public enum Pouvoir {
    AUCUN("Aucun"),
    NOMBREUSES_VIES("Nombreuses Vies"),
    COUREUR("Coureur"),
    CROISSANCE("Croissance"),
    PIQUES_POINTUES("Piques pointues"),
    PUANT("Puant"),
    CONTACT_MORTEL("Contact mortel");

    private final String libelle;

    Pouvoir(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return this.libelle;
    }

    @Override
    public String toString() {
        return this.libelle;
    }
}

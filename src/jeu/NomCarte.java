package jeu;

public enum NomCarte {
    // Animaux
    CHAT("Chat"),
    CORBEAU("Corbeau"),
    COYOTE("Coyote"),
    ECUREUIL("Écureuil"),
    ELAN("Élan"),
    GRIZZLY("Grizzly"),
    HERMINE("Hermine"),
    LOUP("Loup"),
    LOUVETEAU("Louveteau"),
    MOINEAU("Moineau"),
    PORC_EPIC("PorcEpic"),
    PUNAISE("Punaise"),
    VIPERE("Vipère"),

    // Obstacles
    ROCHER("Rocher"),
    SAPIN("Sapin");

    private final String libelle;

    NomCarte(String libelle) {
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

package jeu;

public class Plateau {
    private final Carte[] ligneAdversaire;
    private final Carte[] ligneJoueur;
    private final Carte[] lignePrevisionsAdversaire;

    public Plateau() {
        this.ligneJoueur = new Carte[4];
        this.ligneAdversaire = new Carte[4];
        this.lignePrevisionsAdversaire = new Carte[4];
    }

    public Boolean poserCarteJoueur(Carte carte, int position) {
        if (position < 0 || position >= 4) {
            return false;
        }

        if (this.ligneJoueur[position] != null) {
            return false;
        }

        this.ligneJoueur[position] = carte;
        return true;
    }

    public Boolean poserCarteAdversaire(Carte carte, int position) {
        if (position < 0 || position >= 4) {
            return false;
        }
        if (this.ligneAdversaire[position] != null) {
            return false;
        }

        this.ligneAdversaire[position] = carte;
        return true;
    }

    public Boolean sacrifierCarte(int position) {
        if (position < 0 || position >= 4) {
            return false;
        }

        if (this.ligneJoueur[position] == null) {
            return false;
        }

        this.ligneJoueur[position] = null;
        return true;
    }

    public void preparerAttaqueAdversaire(Carte carte, int position) {
        if (position >= 0 && position < 4) {
            this.lignePrevisionsAdversaire[position] = carte;
        }
    }

    public Carte[] getLigneJoueur() {
        return this.ligneJoueur;
    }

    public Carte[] getLigneAdversaire() {
        return this.ligneAdversaire;
    }

    public Carte[] getLignePrevisionsAdversaire() {
        return this.lignePrevisionsAdversaire;
    }
}
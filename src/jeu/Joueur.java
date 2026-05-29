package jeu;

import java.util.ArrayList;
import java.util.List;

public class Joueur {

    private String nom;
    private List<Carte> main;
    private List<Carte> pioche;
    private int reserveOs;

    public Joueur(String nom) {
        this.nom = nom;
        this.main = new ArrayList<>();
        this.pioche = new ArrayList<>();
        this.reserveOs = 0;
    }

    public void piocherCarte() {
        if (!this.pioche.isEmpty()) {
            // Retire l'élément à l'index 0 et l'ajoute directement à la main
            this.main.add(this.pioche.remove(0));
        }
    }

    public void ajouterOs(int quantite) {
        if (quantite > 0) {
            this.reserveOs += quantite;
        }
    }


    public String getNom() {
        return this.nom;
    }

    public List<Carte> getMain() {
        return this.main;
    }

    public List<Carte> getPioche() {
        return this.pioche;
    }

    public int getReserveOs() {
        return this.reserveOs;
    }
}
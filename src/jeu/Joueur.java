package jeu;

import java.util.ArrayList;
import java.util.List;

public class Joueur {

    private String m_nom;
    private List<Carte> m_main;
    private List<Carte> m_pioche;
    private int m_reserveOs;

    public Joueur(String nom, List<Carte> p) {
        this.m_nom = nom;
        this.m_main = new ArrayList<>();
        this.m_pioche = p;
        this.m_reserveOs = 0;
    }
    public Joueur(String nom) {
        this.m_nom = nom;
        this.m_main = new ArrayList<>();
        this.m_pioche = new ArrayList<>();
        this.m_reserveOs = 0;
    }

    public void piocherCarte() {
        if (!this.m_pioche.isEmpty()) {
            this.m_main.add(this.m_pioche.removeFirst());
        }
    }

    public void ajouterOs(int quantite) {
        if (quantite > 0) {
            this.m_reserveOs += quantite;
        }
    }

    public String getNom() {
        return this.m_nom;
    }

    public List<Carte> getMain() {
        return this.m_main;
    }

    public List<Carte> getPioche() {
        return this.m_pioche;
    }

    public int getReserveOs() {
        return this.m_reserveOs;
    }


}
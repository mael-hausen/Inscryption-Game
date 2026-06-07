package jeu;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Joueur {

    private String m_nom;
    private List<Carte> m_main;
    private List<Carte> m_pioche;
    private int m_reserveOs;
    private int m_sangTour;


    public Joueur(String nom, List<Carte> p) {
        this.m_nom = nom;
        this.m_main = new ArrayList<>();
        this.m_pioche = p;
        this.m_reserveOs = 0;
        this.m_sangTour = 0;
    }
    public Joueur(String nom) {
        this.m_nom = nom;
        this.m_main = new ArrayList<>();
        this.m_pioche = new ArrayList<>();
        this.m_reserveOs = 0;
        this.m_sangTour = 0;

    }

    public void piocherCarte() {
        if (!this.m_pioche.isEmpty()) {
            this.m_main.add(this.m_pioche.removeFirst());
        }
    }

    public void ajouterOs(int quantite) {
        this.m_reserveOs += quantite;
    }

    public void melangerPioche()
    {
        Collections.shuffle(m_pioche);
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


    public int getSangTour() {
        return this.m_sangTour;
    }

    public void ajouterSang(int quantite) {
        this.m_sangTour += quantite;
    }

    public void reinitialiserSang() {
        this.m_sangTour = 0;
    }

    public void reinitialiserOs() {
        this.m_reserveOs = 0;
    }
}
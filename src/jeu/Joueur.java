package jeu;

import java.util.ArrayList;

public class Joueur {

    //Cette classe gère l'objet joueur et son inventaire

    //Attributs
    private String m_nom;
    private ArrayList<Carte> m_main;
    private ArrayList<Carte> m_pioche;
    private int m_reserveOs;

    //Méthodes
    public Joueur(String nom) {
        this.m_nom = nom;
        this.m_main = new ArrayList<>();
        this.m_pioche = new ArrayList<>();
        this.m_reserveOs = 0;
    }

    public void piocherCarte() {
        if (this.m_pioche.size() != 0)
        {
            this.m_main.add(this.m_pioche.remove((0)));
        }
        else
        {
            System.out.println("Impossible de piocher, la pioche est vide ! ");
        }
    }

    public boolean sacrifierCarte(int position, Joueur joueur) {
        Carte carteCible = this.ligneJoueur[position];

        if (carteCible == null) {
            System.out.println("Erreur : Aucune carte à sacrifier sur cette case");
            return false;
        }

        this.ligneJoueur[position] = null;
        joueur.ajouterOs(1);
        System.out.println("-> " + carteCible.getNom() + " a été sacrifié. +1 Os pour " + joueur.getNom());

    }
    public void melangerPioche() {
        java.util.Collections.shuffle(this.m_pioche);
    }

    public ArrayList<Carte> getMain() {
        return this.m_main;
    }

    public ArrayList<Carte> getPioche() {
        return this.m_pioche;
    }

    public int getReserveOs() {
        return this.m_reserveOs;
    }

    public String getNom() {
        return this.m_nom;
    }

    public void ajouterOs(int quantite) {
        this.m_reserveOs = this.m_reserveOs + quantite;
    }
}

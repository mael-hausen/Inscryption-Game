package jeu;

import java.util.Collections;

import animaux.*;
import obstacles.*;

public class GestionnaireJeu {

    private int score;
    private Joueur humain;
    private Joueur ordinateur;
    private Plateau plateau;
    private int numeroTour;
    private int numeroPartie;
    private int nbVictoire;

    public GestionnaireJeu() {
        this.score = 0;
        this.humain = new Joueur("Joueur");
        this.ordinateur = new Joueur("Leshy");
        this.plateau = new Plateau();
        this.numeroTour = 1;
        this.numeroPartie = 1;
        this.nbVictoire = 0;
    }

    // --- INITIALISATION DE LA PARTIE ---
    public void démarrerPartie() {
        this.score = 0;
        this.numeroTour = 1;

        for (int i = 0; i < 4; i++) {
            this.humain.getPioche().add(new CarteEcureuil());
        }
        this.humain.getPioche().add(new CarteHermine());
        this.humain.getPioche().add(new CartePunaise());
        this.humain.getPioche().add(new CarteCoyote());

        Collections.shuffle(this.humain.getPioche());

        for (int i = 0; i < 3; i++) {
            this.humain.piocherCarte();
        }

        this.plateau.preparerAttaqueAdversaire(new CarteCoyote(), 1);
    }

    // --- COMPORTEMENT DE L'ORDINATEUR ---
    public void jouerTourOrdinateur() {
        Carte[] previsions = this.plateau.getLignePrevisionsAdversaire();

        for (int i = 0; i < 4; i++) {
            if (previsions[i] != null) {
                this.plateau.poserCarteAdversaire(previsions[i], i);
                previsions[i] = null;
            }
        }

        if (this.numeroTour % 2 == 0) {
            this.plateau.preparerAttaqueAdversaire(new CarteMoineau(), 0);
        } else {
            this.plateau.preparerAttaqueAdversaire(new CarteLouveteau(), 2);
        }

        this.numeroTour++;
    }

    // --- PHASE DE COMBAT LIGNE PAR LIGNE ---
    public String lancerAttaques() {
        Carte[] ligneJ = this.plateau.getLigneJoueur();
        Carte[] ligneA = this.plateau.getLigneAdversaire();

        for (int i = 0; i < 4; i++) {
            if (ligneJ[i] instanceof CarteAnimal) {
                CarteAnimal attaquant = (CarteAnimal) ligneJ[i];
                int degats = attaquant.getAttaque();

                if (degats > 0) {
                    if (attaquant.estVolant()) {
                        this.score += degats;
                    } else if (ligneA[i] != null) {
                        ligneA[i].setPV(ligneA[i].getPV() - degats);
                        if (ligneA[i].estMorte()) {
                            ligneA[i] = null;
                        }
                    } else {
                        this.score += degats;
                    }
                }
            }
        }

        for (int i = 0; i < 4; i++) {
            if (ligneA[i] instanceof CarteAnimal) {
                CarteAnimal attaquant = (CarteAnimal) ligneA[i];
                int degats = attaquant.getAttaque();

                if (degats > 0) {
                    if (attaquant.estVolant()) {
                        this.score -= degats;
                    } else if (ligneJ[i] != null) {
                        ligneJ[i].setPV(ligneJ[i].getPV() - degats);
                        if (ligneJ[i].estMorte()) {
                            ligneJ[i] = null;
                            this.humain.ajouterOs(1);
                        }
                    } else {
                        this.score -= degats;
                    }
                }
            }
        }

        return "Phase d'attaque terminée.";
    }

    // --- VÉRIFICATION DES CONDITIONS DE FIN ---
    public Boolean verifierFinDePartie() {
        if (this.score >= 5) {
            this.nbVictoire++;
            return true;
        } else if (this.score <= -5) {
            return true;
        }
        return false;
    }

    // --- GETTERS ---
    public int getScore() {
        return this.score;
    }

    public Plateau getPlateau() {
        return this.plateau;
    }

    public Joueur getHumain() {
        return this.humain;
    }

    public int getNumeroTour() {
        return this.numeroTour;
    }
}
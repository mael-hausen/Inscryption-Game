package jeu;

import java.util.ArrayList;
import java.util.List;

public class Plateau {
    private final Carte[] ligneAdversaire;
    private final Carte[] ligneJoueur;
    private final Carte[] lignePrevisionsAdversaire;

    public Plateau() {
        this.ligneJoueur = new Carte[4];
        this.ligneAdversaire = new Carte[4];
        this.lignePrevisionsAdversaire = new Carte[4];
    }

    public boolean poserCarteJoueur(Carte carte, int position) {
        if (position < 0 || position >= 4) {
            return false;
        }

        if (this.ligneJoueur[position] != null) {
            return false;
        }

        this.ligneJoueur[position] = carte;
        return true;
    }

    public boolean poserCarteAdversaire(Carte carte, int position) {
        if (position < 0 || position >= 4) {
            return false;
        }
        if (this.ligneAdversaire[position] != null) {
            return false;
        }

        this.ligneAdversaire[position] = carte;
        return true;
    }

    public boolean retirerCarte(boolean typePlayer, int position) {
        if (position < 0 || position >= 4) {
            return false;
        }

        if(typePlayer)
        {
            if (this.ligneJoueur[position] == null) {
                return false;
            }

            this.ligneJoueur[position] = null;
            return true;
        }
        else
        {
            if (this.ligneAdversaire[position] == null) {
                return false;
            }

            this.ligneAdversaire[position] = null;
            return true;
        }

    }

    public void preparerAttaqueAdversaire(Carte carte, int position) {
        if (position >= 0 && position < 4) {
            this.lignePrevisionsAdversaire[position] = carte;
        }
    }



    public void traiterActionPlacement(String action, Joueur joueur) {
        String[] parties = action.split(" ");

        if (parties.length != 3) {
            presentation.InterfaceConsole.afficherErreur("Format incorrect. Exemple : placer 0 B1");
            return;
        }

        try {
            int indexCarte = Integer.parseInt(parties[1]) - 1;
            String numPosition = parties[2].substring(1);
            int positionPlateau = Integer.parseInt(numPosition) - 1;

            List<Carte> mainJoueur = joueur.getMain();
            if (indexCarte < 0 || indexCarte >= mainJoueur.size()) {
                presentation.InterfaceConsole.afficherErreur("Cette carte n'existe pas dans votre main.");
                return;
            }

            Carte carteAJouer = mainJoueur.get(indexCarte);

            if (carteAJouer.getCoutOs() > joueur.getReserveOs()) {
                presentation.InterfaceConsole.afficherErreur("Pas assez d'os !");
                return;
            }

            if (carteAJouer.getCoutSang() > joueur.getSangTour()) {
                presentation.InterfaceConsole.afficherErreur("Pas assez de sang ! Sacrifiez des cartes d'abord.");
                return;
            }

            boolean placementReussi = this.poserCarteJoueur(carteAJouer, positionPlateau);

            if (placementReussi) {
                joueur.ajouterOs(-carteAJouer.getCoutOs());
                joueur.ajouterSang(-carteAJouer.getCoutSang());

                mainJoueur.remove(indexCarte);

                System.out.println("[SUCCÈS] " + carteAJouer.getNom() + " est sur le terrain !");
            } else {
                presentation.InterfaceConsole.afficherErreur("L'emplacement est déjà occupé !");
            }

        } catch (Exception e) {
            presentation.InterfaceConsole.afficherErreur("Commande invalide. Exemple correct : placer 0 B1");
        }
    }

    public void traiterActionSacrifice(String action, Joueur joueur) {
        String[] parties = action.split(" ");

        if (parties.length != 2) {
            presentation.InterfaceConsole.afficherErreur("Format incorrect. Utilisez : sacrifier <position> (ex: sacrifier B1)");
            return;
        }

        try {
            String positionStr = parties[1];
            String numPosition = positionStr.substring(1);
            int index = Integer.parseInt(numPosition) - 1;

            Carte carteASacrifier = this.getCarteAuPoste(true, index);
            if (carteASacrifier == null) {
                presentation.InterfaceConsole.afficherErreur("Il n'y a aucune carte à sacrifier à cet emplacement !");
                return;
            }

            if (NomCarte.ROCHER.getLibelle().equals(carteASacrifier.getNom()) || NomCarte.SAPIN.getLibelle().equals(carteASacrifier.getNom())) {
                presentation.InterfaceConsole.afficherErreur("Vous ne pouvez pas sacrifier un obstacle ! Ce n'est pas un être vivant...");
                return;
            }

            if (carteASacrifier.getPouvoir() == Pouvoir.NOMBREUSES_VIES) {
                System.out.println("[POUVOIR] Le Chat miaule... Son pouvoir 'Nombreuses Vies' lui permet de survivre au sacrifice !");
                joueur.ajouterSang(1);
                System.out.println("[SACRIFICE] " + carteASacrifier.getNom() + " a été sacrifié ! (+1 Sang)");
            } else {
                this.retirerCarte(true, index);
                joueur.ajouterSang(1);
                joueur.ajouterOs(1);
                System.out.println("[SACRIFICE] " + carteASacrifier.getNom() + " a été sacrifié ! (+1 Sang, +1 Os)");
            }

        } catch (Exception e) {
            presentation.InterfaceConsole.afficherErreur("Commande invalide. Exemple correct : sacrifier B1");
        }
    }

    public Carte getCarteAuPoste(boolean estJoueur, int position)
    {
        if (position < 0 || position >= 4) {
            return null;
        }

        if (estJoueur) {
            return this.ligneJoueur[position];
        } else {
            return this.ligneAdversaire[position];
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
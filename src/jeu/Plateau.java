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

    public void traiterActionPlacement(String action, Joueur joueur) {
        // Découpe la commande par les espaces
        String[] parties = action.split("\\s+");

        if (parties.length != 3) {
            presentation.InterfaceConsole.afficherErreur("Format incorrect. Utilisez : placer <num_carte> <position>");
            return;
        }

        try {
            // -1 car le joueur ne compte pas en 0-1-2-3 mais en 1-2-3-4
            int indexCarte = Integer.parseInt(parties[1]) - 1;

            // Récupération de la position (ex : B1 -> 1)
            String posString = parties[2].replaceAll("[^0-9]", "");
            if (posString.isEmpty()) {
                presentation.InterfaceConsole.afficherErreur("Position invalide. Utilisez B1, B2, B3 ou B4.");
                return;
            }
            int positionPlateau = Integer.parseInt(posString) - 1; // Index 0 à 3

            List<Carte> mainJoueur = joueur.getMain();
            if (indexCarte < 0 || indexCarte >= mainJoueur.size()) {
                presentation.InterfaceConsole.afficherErreur("Numéro de carte invalide. Vous avez " + mainJoueur.size() + " cartes.");
                return;
            }

            Carte carteAJouer = mainJoueur.get(indexCarte);

            // Vérification des coûts (Sang / Os)
            if (carteAJouer.getCoutOs() > joueur.getReserveOs()) {
                presentation.InterfaceConsole.afficherErreur("Ressources insuffisantes (Os manquants) !");
                return;
            }

            if (carteAJouer.getCoutSang() > 0) {
                presentation.InterfaceConsole.afficherErreur("Cette carte nécessite " + carteAJouer.getCoutSang() + " sacrifice(s) !");
                return;
            }

            boolean placementReussi = this.poserCarteJoueur(carteAJouer, positionPlateau);

            if (placementReussi) {
                mainJoueur.remove(indexCarte);

                // Payer le coût en os si la carte en consomme
                if (carteAJouer.getCoutOs() > 0) {
                    joueur.ajouterOs(-carteAJouer.getCoutOs());
                }
            } else {
                presentation.InterfaceConsole.afficherErreur("Emplacement occupé ou invalide ! Éliminez l'obstacle d'abord s'il y en a un.");
            }

        } catch (NumberFormatException e) {
            presentation.InterfaceConsole.afficherErreur("Les paramètres de la commande doivent contenir des chiffres.");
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
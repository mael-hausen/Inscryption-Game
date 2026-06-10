package jeu;

import animaux.*;
import presentation.InterfaceConsole;
import java.util.List;

public class GestionnairePouvoirs {

    // Reduit les dégâts si la carte en face est Puante
    public static int appliquerPuant(Carte adverse, int degatsInitiaux) {
        if (adverse != null && adverse.getPouvoir() == Pouvoir.PUANT) {
            return Math.max(0, degatsInitiaux - 1);
        }
        return degatsInitiaux;
    }

    // Gère Contact mortel et Piques Pointues après qu'un coup a été porté
    public static void appliquerContactEtPiques(Carte attaquant, Carte cible, int degats, boolean estHumain, int index, Plateau plateau) {
        if (cible == null || degats <= 0) return;

        // Contact mortel (Ne marche pas sur Rocher ou Sapin)
        if (attaquant.getPouvoir() == Pouvoir.CONTACT_MORTEL) {
            if (!NomCarte.ROCHER.getLibelle().equals(cible.getNom()) && !NomCarte.SAPIN.getLibelle().equals(cible.getNom())) {
                cible.perdrePointsDeVie(cible.getPV());
                InterfaceConsole.afficherPouvoirContactMortel(cible.getNom());
            }
        }

        // Piques pointues
        if (cible.getPouvoir() == Pouvoir.PIQUES_POINTUES) {
            attaquant.perdrePointsDeVie(1);
            InterfaceConsole.afficherPouvoirPiquesPointues(cible.getNom(), attaquant.getNom());
            if (attaquant.getPV() <= 0) {
                plateau.retirerCarte(estHumain, index);
            }
        }
    }

    // Déplacement automatique du Coureur
    public static void appliquerCoureurs(boolean estHumain, Plateau plateau) {
        Carte[] ligne = estHumain ? plateau.getLigneJoueur() : plateau.getLigneAdversaire();
        boolean[] dejaDéplacé = new boolean[4];

        for (int i = 3; i >= 0; i--) {
            Carte c = plateau.getCarteAuPoste(estHumain, i);
            if (c != null && c.getPouvoir() == Pouvoir.COUREUR && !dejaDéplacé[i]) {

                if (i + 1 < 4 && ligne[i + 1] == null) {
                    ligne[i + 1] = c;
                    ligne[i] = null;
                    dejaDéplacé[i + 1] = true;
                    InterfaceConsole.afficherPouvoirCoureur(c.getNom(), "droite");
                } else if (i - 1 >= 0 && ligne[i - 1] == null) {
                    ligne[i - 1] = c;
                    ligne[i] = null;
                    dejaDéplacé[i - 1] = true;
                    InterfaceConsole.afficherPouvoirCoureur(c.getNom(), "gauche");
                }
            }
        }
    }

    // Fait progresser l'évolution du Louveteau
    public static void appliquerCroissance(Plateau plateau) {
        transformerLigne(plateau.getLigneJoueur());
        transformerLigne(plateau.getLigneAdversaire());
    }

    private static void transformerLigne(Carte[] ligne) {
        for (int i = 0; i < 4; i++) {
            Carte c = ligne[i];
            if (c != null) {
                c.incrementerTours();

                if (c.getPouvoir() == Pouvoir.CROISSANCE && c.getToursSurTerrain() >= 1) {
                    String ancienNom = c.getNom();

                    if (NomCarte.LOUVETEAU.getLibelle().equals(ancienNom)) {
                        ligne[i] = new CarteLoup();
                    } else {
                        ligne[i] = new CarteLoup();
                    }

                    InterfaceConsole.afficherPouvoirCroissance(ancienNom, ligne[i].getNom());
                }
            }
        }
    }

    public static Carte appliquerPierreSacrifice(List<Carte> collection, String[] outNomSacrifie) {
        int idxSacrifice = InterfaceConsole.choisirCarteASacrifierPierre(collection);
        if (idxSacrifice == -1) return null;

        Carte sacrifiee = collection.remove(idxSacrifice);
        outNomSacrifie[0] = sacrifiee.getNom();
        Pouvoir pwr = sacrifiee.getPouvoir();

        if (pwr == Pouvoir.AUCUN) {
            InterfaceConsole.afficherMessagePouvoir(1);
            return null;
        }

        if (collection.isEmpty()) {
            InterfaceConsole.afficherMessagePouvoir(2);
            return null;
        }

        int idxRecepteur = InterfaceConsole.choisirCarteReceptricePierre(collection, pwr.getLibelle());
        Carte cible = collection.get(idxRecepteur);
        cible.setPouvoir(pwr);

        InterfaceConsole.afficherMessagePouvoir(3);

        return cible;
    }
}

package presentation;

import java.util.Scanner;
import jeu.GestionnaireJeu;
import jeu.Carte;
import jeu.Plateau;
import jeu.Joueur;

public class InterfaceConsole {
//Cette classe comporte les différents affichage nécessaire a la partie

    private static Scanner scanner;

    public InterfaceConsole() {
        this.scanner = new Scanner(System.in);
    }

    public static void afficherPlateauEtMain(GestionnaireJeu jeu) {
        Plateau plateau = jeu.getPlateau();
        Joueur humain = jeu.getHumain();

        System.out.println("\n=================== INSCRIPTION (PHASE 1) ===================");
        System.out.println("Score Balance : " + jeu.getScore() + " | Tour : " + jeu.getNumeroTour());
        System.out.println("Réserve d'Os : " + humain.getReserveOs());
        System.out.println("-------------------------------------------------------------");

        System.out.print("PRÉVISIONS ADVERSAIRE : ");
        afficherLignePlateau(plateau.getLignePrevisionsAdversaire());

        System.out.print("PLATEAU ADVERSAIRE   :  ");
        afficherLignePlateau(plateau.getLigneAdversaire());

        System.out.println("                        ---------------------");

        System.out.print("PLATEAU JOUEUR       : ");
        afficherLignePlateau(plateau.getLigneJoueur());

        System.out.println("-------------------------------------------------------------");

        System.out.println("VOTRE MAIN :");
        if (humain.getMain().isEmpty()) {
            System.out.println("  [ Vide ]");
        } else {
            for (int i = 0; i < humain.getMain().size(); i++) {
                Carte c = humain.getMain().get(i);
                System.out.println("  (" + i + ") " + c.getNom() + " [PV: " + c.getPV() + "]");
            }
        }
        System.out.println("=============================================================\n");
    }

    public static String recupererActionJoueur() {
        System.out.println("Actions possibles : 'piocher', 'poser', 'sacrifier', 'passer'");
        System.out.print("Votre choix > ");
        String e = scanner.nextLine().trim().toLowerCase();

        while (!e.equals("piocher") && !e.equals("poser") && !e.equals("sacrifier") && !e.equals("passer")) {
            System.out.println("Veuillez saisir votre action correctement.");
            System.out.print("Votre choix > ");

            e = scanner.nextLine().trim().toLowerCase();
        }
        return e;
    }

    public static void afficherErreur(String message) {
        System.out.println("ERREUR : " + message);
    }

    public static void afficherNvPartie() {
        System.out.println("\n\n\n--------------------------------------------------------------------");
        System.out.println("\n                        NOUVELLE PARTIE");

        System.out.println("\n--------------------------------------------------------------------");
    }

    public static void afficherLignePlateau(Carte[] ligne) {
        for (int i = 0; i < 4; i++) {
            if (ligne[i] == null) {
                System.out.print("[ Vide ] ");
            } else {
                System.out.print("[" + ligne[i].getNom() + " (PV: " + ligne[i].getPV() + ")] ");
            }
        }
        System.out.println();
    }

    public static void afficherDebutJeu() {

        System.out.println("\n\n\n--------------------------------------------------------------------");
        System.out.println("\n                      BIENVENUE DANS INSCRYPTION");
        System.out.println("\n\n\n---------------------------------------------------------------------");

    }

    public static void afficherFinJeu(int victoire) {

        System.out.println("\n\n\n--------------------------------------------------------------------");
        System.out.println("\n     JEU TERMINE !     Votre score : " + victoire + " remportées.");
        System.out.println("\n\n\n---------------------------------------------------------------------");

    }

    public static void afficherDegatsScore(Carte attaquant, int degats) {
        System.out.println(" [ATTAQUE] " + attaquant.getNom() + " inflige " + degats + " point(s) de dégât directement au score !");
    }

    public static void afficherDegatsCarte(Carte attaquant, Carte cible, int degats) {
        System.out.println("[COMBAT] " + attaquant.getNom() + " attaque " + cible.getNom() + " et lui inflige " + degats + " dégât(s).");
        if (cible.getPV() <= 0) {
            System.out.println("[MORT] " + cible.getNom() + " a été éliminé du plateau !");
        } else {
            System.out.println("[STATUT] " + cible.getNom() + " a maintenant " + cible.getPV() + " PV restants.");
        }
    }

}

package presentation;

import java.util.Scanner;
import jeu.GestionnaireJeu;
import jeu.Carte;
import jeu.Plateau;
import jeu.Joueur;

public class InterfaceConsole {
    private Scanner scanner;

    public InterfaceConsole() {
        this.scanner = new Scanner(System.in);
    }

    public void afficherPlateauEtMain(GestionnaireJeu jeu) {
        Plateau plateau = jeu.getPlateau();
        Joueur humain = jeu.getHumain();

        System.out.println("\n=================== INSCRIPTION (PHASE 1) ===================");
        System.out.println("Score Balance : " + jeu.getScore() + " | Tour : " + jeu.getNumeroTour());
        System.out.println("Réserve d'Os : " + humain.getReserveOs());
        System.out.println("-------------------------------------------------------------");

        System.out.print("PRÉVISIONS ADVERSAIRE : ");
        afficherLignePlateau(plateau.getLignePrevisionsAdversaire());

        System.out.print("PLATEAU ADVERSAIRE   : ");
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
                System.out.println("  (" + i + ") " + c.getNom() + " [PV: " + c.getPointsDeVie() + "]");
            }
        }
        System.out.println("=============================================================\n");
    }

    public String recupererActionJoueur() {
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

    public void afficherErreur(String message)
    {
        System.out.println("ERREUR : " + message);
    }

    public void afficherLignePlateau(Carte[] ligne) {
        for (int i = 0; i < 4; i++) {
            if (ligne[i] == null) {
                System.out.print("[ Vide ] ");
            } else {
                System.out.print("[" + ligne[i].getNom() + " (PV: " + ligne[i].getPointsDeVie() + ")] ");
            }
        }
        System.out.println();
    }
}

package presentation;

import java.util.Scanner;
import jeu.GestionnaireJeu;
import jeu.Carte;
import jeu.Plateau;
import jeu.Joueur;

public class InterfaceConsole {
//Cette classe comporte les différents affichage nécessaire a la partie


    public static void afficherPlateauEtMain(GestionnaireJeu jeu)
    {

    }
    private Scanner scanner;

    public InterfaceConsole() {
        this.scanner = new Scanner(System.in);
    }

    public static String recupererActionJoueur()
    {

    }

    public static void afficherErreur(String message)
    {
        System.out.println("ERREUR : " + message);
    }

    public static void afficherNvPartie() {
        System.out.println("\n\n\n--------------------------------------------------------------------");
        System.out.println("\n                        NOUVELLE PARTIE");

        System.out.println("\n--------------------------------------------------------------------");
    }

    public void afficherLignePlateau(Carte[] ligne) {
        for (int i = 0; i < 4; i++) {
            if (ligne[i] == null) {
                System.out.print("[ Vide ] ");
            } else {
                System.out.print("[" + ligne[i].getNom() + " (PV: " + ligne[i].getPV() + ")] ");
            }
        }
        System.out.println();
    }

    public void afficherDebutJeu()
    {

        System.out.println("\n\n\n--------------------------------------------------------------------");
        System.out.println("\n                      BIENVENUE DANS INSCRYPTION");
        System.out.println("\n\n\n--------------------------------------------------------------------");

    }

    public static void afficherFinJeu(int victoire){
        System.out.println("\n\n\n--------------------------------------------------------------------");
        System.out.println("                        JEU TERMINEE !");
        System.out.println("\n          VOTRE SCORE : " +  victoire + " parties remportées.");
        System.out.println("\n--------------------------------------------------------------------");
    }
}

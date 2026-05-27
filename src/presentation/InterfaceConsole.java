package presentation;

import java.util.Scanner;
import jeu.GestionnaireJeu;
import jeu.Carte;
import jeu.Plateau;
import jeu.Joueur;

public class InterfaceConsole {
//Cette classe comporte les différents affichage nécessaire a la partie


    public void afficherPlateauEtMain(GestionnaireJeu jeu)
    {
    private Scanner scanner;

    public InterfaceConsole() {
        this.scanner = new Scanner(System.in);
    }

    public String recupererActionJoueur()
    {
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

    public static void afficherDebutJeu()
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

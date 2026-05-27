package presentation;

import jeu.GestionnaireJeu;

public class InterfaceConsole {
//Cette classe comporte les différents affichage nécessaire a la partie


    public void afficherPlateauEtMain(GestionnaireJeu jeu)
    {
    }

    public String recupererActionJoueur()
    {
    }

    public void afficherErreur(String message)
    {
    }

    public static void afficherNvPartie()
    {
        System.out.println("\n\n\n--------------------------------------------------------------------");
        System.out.println("\nNOUVELLE PARTIE");
        System.out.println("\n---------------");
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

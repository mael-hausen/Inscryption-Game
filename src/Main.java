import jeu.Carte;
import jeu.GestionnaireJeu;
import jeu.Joueur;
import animaux.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {

        System.out.println("Un autre voyageur... Ça fait une éternité que je n'en ai pas vu dans cette forêt.");
        Joueur player = new Joueur("Player");

        GestionnaireJeu g1 = new GestionnaireJeu(player);
        g1.demarrerJeu();

    }
}




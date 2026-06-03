import jeu.Carte;
import jeu.GestionnaireJeu;
import jeu.Joueur;
import animaux.*;

import java.util.ArrayList;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {

        System.out.println("Another challenger... It has been ages.");


        List<Carte> P1 = new ArrayList<>();
        for (int i = 0; i < 10; i++)
        {
            P1.add(new CarteEcureuil());
        }
        P1.add(new CarteChat());
        P1.add(new CarteMoineau());
        P1.add(new CarteCoyote());
        P1.add(new CarteCorbeau());
        P1.add(new CartePunaise());

        Joueur player = new Joueur("Player 1",P1);

        GestionnaireJeu g1 = new GestionnaireJeu(player);
        g1.demarrerJeu();

    }
}




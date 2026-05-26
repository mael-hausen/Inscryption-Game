package jeu;
import presentation.InterfaceConsole

public class GestionnaireJeu {

    //La classe GestionnaireJeu a pour but de gérer le système du jeu et des différentes parties.


    //attributs
    private int m_score;
    private Joueur m_humain;
    private Joueur m_ordinateur;
    private Plateau m_plateau;
    private int m_numeroTour;
    private int m_numeroPartie;
    private int m_nbVictoire;


    //Méthodes
    public GestionnaireJeu()
    {
        m_score = 0;
        m_humain = new Joueur();
        m_ordinateur = new Joueur("Ordinateur");
        m_plateau = new Plateau();
        m_numeroTour = 0;
        m_numeroPartie = 0;
        m_nbVictoire = 0;
    }

    public void demarrerJeu(){
        while(!this.verifierFinDuJeu()){
            demarrerPartie();
        }
        System.out.println("\n\n\n--------------------------------------------------------------------");
        System.out.println("JEU TERMINEE !");
        System.out.println("\nVOTRE SCORE : " + m_nbVictoire + " parties remportées.");
        System.out.println("\n--------------------------------------------------------------------");
    }

    public void demarrerPartie(){

        m_numeroPartie++;
        
        InterfaceConsole.afficherNvPartie();








    }

    public void jouerTourOrdinateur(){

    }

    public String lancerAttaques(){

    }

    public boolean verifierFinDePartie(){
        if(m_score >= 5 || m_score <= -5)
        {
            if(m_score >= 5)
            {m_nbVictoire ++;}
            return true;
        }
        else
        {
            return false;
        }
    }

    public int getScore(){
        return m_score;
    }

    public int getNumeroTour(){
        return m_numeroTour;
    }

    public int getNumeroPartie(){
        return m_numeroPartie;
    }

    public boolean verifierFinDuJeu(){
        if(m_numeroPartie == 3)
        {
            return true;
        }
        else {
            return false;
        }
    }

    public Joueur getHumain()
    {
        return m_humain;

    }

    public Joueur getOrdinateur()
    {
        return m_ordinateur;    }


}

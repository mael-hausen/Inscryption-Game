package jeu;
import presentation.InterfaceConsole;

import static presentation.InterfaceConsole.afficherFinJeu;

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
        afficherFinJeu(m_nbVictoire);
    }

    public void demarrerPartie() {
        m_numeroPartie++;
        initialiserPartie();

        InterfaceConsole.afficherNvPartie();

        while (!verifierFinDePartie()) {
            m_numeroTour++;

            // DEBUT DU TOUR
            // L'ordinateur affiche ses prévisions (ce qu'il va jouer au prochain tour)
            prevoirProchainCoupOrdinateur();
            // Le joueur pioche sa carte du tour
            m_humain.piocherCarte();

            // TOUR DE TABLE DU JOUEUR
            boolean tourEnCours = true;
            while (tourEnCours) {
                InterfaceConsole.afficherPlateauEtMain(this);

                String action = InterfaceConsole.recupererActionJoueur();

                if (action.equalsIgnoreCase("fin")) {
                    tourEnCours = false;
                }
                else if (action.startsWith("placer")) {
                    traiterActionPlacement(action);
                }
                else {
                    InterfaceConsole.afficherErreur("Commande inconnue. Utilisez [placer <num> <pos>] ou [fin]");
                }
            }

            // PHASE D'ATTAQUE DU JOUEUR
            lancerAttaques(m_humain);
            if (verifierFinDePartie()) break;

            // TOUR DE L'ORDINATEUR
            jouerTourOrdinateur();

            // PHASE D'ATTAQUE DE L'ORDINATEUR
            lancerAttaques(m_ordinateur);
        }
    }

    private void initialiserPartie() {
        m_score = 0;
        m_numeroTour = 0;

        m_humain.getMain().clear();
        m_humain.getPioche().clear();
        m_ordinateur.getMain().clear();
        m_ordinateur.getPioche().clear();

        for (int i = 0; i < 10; i++) {
            m_humain.getPioche().add(new CarteEcureuil());
        }
        for (int i = 0; i < 4; i++) {
            m_humain.getPioche().add(new CarteHermine());
        }
        m_humain.getPioche().add(new CarteLouveteau());

        for (int i = 0; i < 15; i++) {
            m_ordinateur.getPioche().add(new CarteCoyote());
        }

        m_humain.melangerPioche();
        // 4. Le joueur pioche ses 4 cartes de départ
        for (int i = 0; i < 4; i++) {
            m_humain.piocherCarte();
            m_ordinateur.piocherCarte();
        }

    }

    public void prevoirProchainCoupOrdinateur() {
        if (m_numeroPartie == 1) {
            if (m_numeroTour == 0) { // Avant le tour 1
                // L'ordinateur prévoit de poser un Louveteau en case 0 et un Moineau en case 2
                m_plateau.preparerAttaqueAdversaire(new CarteLouveteau(), 0);
                m_plateau.preparerAttaqueAdversaire(new CarteMoineau(), 2);
            }
            else if (m_numeroTour == 1) { // Avant le tour 2
                // L'ordinateur prévoit de poser un Coyote en case 1
                m_plateau.preparerAttaqueAdversaire(new CarteCoyote(), 1);
            }
        }
    }

    public void jouerTourOrdinateur(){

    }

    public void lancerAttaques(){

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

    public int getnbVictoire ()
    {
       return m_nbVictoire;
    }
}

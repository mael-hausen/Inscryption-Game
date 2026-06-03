package jeu;
import presentation.InterfaceConsole;
import animaux.*;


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
        m_humain = new Joueur("Joueur");
        m_ordinateur = new Joueur("Ordinateur");
        m_plateau = new Plateau();
        m_numeroTour = 1;
        m_numeroPartie = 1;
        m_nbVictoire = 0;
    }

    public void demarrerJeu(){
        while(!this.verifierFinDuJeu()){
            demarrerPartie();
        }
        InterfaceConsole.afficherFinJeu(m_nbVictoire);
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
                    traiterActionPlacement(action,m_humain);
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

        // --- Pioche SCRIPTÉE de l'ordinateur selon la manche ---
        if (m_numeroPartie == 1) {
            // Manche 1 : Facile (que des Coyotes et des Moineaux)
            for (int i = 0; i < 8; i++) { m_ordinateur.getPioche().add(new CarteCoyote()); }
            for (int i = 0; i < 7; i++) { m_ordinateur.getPioche().add(new CarteMoineau()); }
        }
        else if (m_numeroPartie == 2) {
            // Manche 2 : Intermédiaire (Introduction du Loup et de la Punaise)
            for (int i = 0; i < 5; i++) { m_ordinateur.getPioche().add(new CarteCoyote()); }
            for (int i = 0; i < 5; i++) { m_ordinateur.getPioche().add(new CartePunaise()); }
            for (int i = 0; i < 5; i++) { m_ordinateur.getPioche().add(new CarteLoup()); }
        }
        else {
            // Manche 3 : Le boss final (Grizzlys et Corbeaux)
            for (int i = 0; i < 5; i++) { m_ordinateur.getPioche().add(new CarteCorbeau()); }
            for (int i = 0; i < 5; i++) { m_ordinateur.getPioche().add(new CarteLoup()); }
            for (int i = 0; i < 5; i++) { m_ordinateur.getPioche().add(new CarteGrizzly()); }
        }


        // 4. Pioche de départ (4 cartes chacun)
        for (int i = 0; i < 4; i++) {
            m_humain.piocherCarte();
            m_ordinateur.piocherCarte();
        }
    }

    public void prevoirProchainCoupOrdinateur() {
        // --- MANCHE 1 ---
        if (m_numeroPartie == 1) {
            if (m_numeroTour == 0) { // Avant le Tour 1
                m_plateau.preparerAttaqueAdversaire(new CarteLouveteau(), 0);
                m_plateau.preparerAttaqueAdversaire(new CarteMoineau(), 2);
            }
            else if (m_numeroTour == 1) { // Avant le Tour 2
                m_plateau.preparerAttaqueAdversaire(new CarteCoyote(), 1);
            }
        }
        // --- MANCHE 2 ---
        else if (m_numeroPartie == 2) {
            if (m_numeroTour == 0) {
                // Elle commence plus fort : une Punaise pour t'affaiblir dès le départ
                m_plateau.preparerAttaqueAdversaire(new CartePunaise(), 1);
            }
            else if (m_numeroTour == 1) {
                // Tour 2 : un Loup arrive en case 3 !
                m_plateau.preparerAttaqueAdversaire(new CarteLoup(), 3);
            }
            else if (m_numeroTour == 2) {
                m_plateau.preparerAttaqueAdversaire(new CarteCoyote(), 0);
            }
        }
        // --- MANCHE 3 (BOSS) ---
        else if (m_numeroPartie == 3) {
            if (m_numeroTour == 0) {
                // Direct un Corbeau volant en case 2
                m_plateau.preparerAttaqueAdversaire(new CarteCorbeau(), 2);
            }
            else if (m_numeroTour == 1) {
                // L'ordinateur pose un énorme Grizzly en plein milieu !
                m_plateau.preparerAttaqueAdversaire(new CarteGrizzly(), 1);
            }
            else if (m_numeroTour == 3) {
                m_plateau.preparerAttaqueAdversaire(new CarteLoup(), 0);
            }
        }
    }

    public void jouerTourOrdinateur(){

    }

    public void lancerAttaques(Joueur attaquant) {
        boolean estHumain = (attaquant == m_humain);

        for (int i = 0; i < 4; i++) {
            // Récupérer la carte sur la ligne correspondante à l'attaquant
            Carte carteAttaquante = m_plateau.getCarteAuPoste(estHumain, i);

            if (carteAttaquante != null && carteAttaquante.getAttaque() > 0) {
                Carte carteAdverse = m_plateau.getCarteAuPoste(!estHumain, i);

                if (carteAttaquante.estVolant() || carteAdverse == null) {
                    // Attaque directe au score
                    if (estHumain) {
                        m_score += carteAttaquante.getAttaque();
                    } else {
                        m_score -= carteAttaquante.getAttaque();
                    }
                    InterfaceConsole.afficherDegatsScore(carteAttaquante, carteAttaquante.getAttaque());
                } else {
                    // Attaque sur la carte en face
                    carteAdverse.perdrePointsDeVie(carteAttaquante.getAttaque());
                    InterfaceConsole.afficherDegatsCarte(carteAttaquante, carteAdverse, carteAttaquante.getAttaque());

                    // Vérifier si la carte adverse est morte
                    if (carteAdverse.getPV() <= 0) {
                        m_plateau.retirerCarte(!estHumain, i);
                        // Ajouter un os au défenseur si besoin pour la suite !
                    }
                }
            }
        }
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
        return this.m_humain;

    }

    public Plateau getPlateau()
    {
        return this.m_plateau;
    }

    public Joueur getOrdinateur()
    {
        return this.m_ordinateur;    }

    public int getnbVictoire ()
    {
        return this.m_nbVictoire;
    }
}

package jeu;
import obstacles.*;
import presentation.InterfaceConsole;
import animaux.*;

import java.util.ArrayList;
import java.util.List;


public class GestionnaireJeu {

    //La classe GestionnaireJeu a pour but de gérer le système du jeu et des différentes parties.


    //attributs
    private int m_score;
    private final Joueur m_humain;
    private final Joueur m_ordinateur;
    private final Plateau m_plateau;
    private int m_numeroTour;
    private int m_numeroPartie;
    private int m_nbVictoire;
    private final List<Carte> m_cartesBonus = new ArrayList<>();
    private String m_carteSacrifieeNom = null;
    private String m_carteReceptriceNom = null;

    //Méthodes
    public GestionnaireJeu(Joueur joueur)
    {
        m_score = 0;
        m_humain = joueur;
        m_ordinateur = new Joueur("Ordinateur");
        m_plateau = new Plateau();
        m_numeroTour = 0;
        m_numeroPartie = 1;
        m_nbVictoire = 0;
    }

    public void demarrerJeu(){
        InterfaceConsole.afficherDebutJeu();
        while(!this.verifierFinDuJeu()){
            demarrerPartie();
        }
        InterfaceConsole.afficherFinJeu(m_nbVictoire);
    }

    public void demarrerPartie() {

        initialiserPartie();

        InterfaceConsole.afficherNvPartie();

        while (!verifierFinDePartie()) {

            prevoirProchainCoupOrdinateur();

            GestionnairePouvoirs.appliquerCroissance(m_plateau);

            m_humain.reinitialiserSang();


            boolean aPiocheCeTour = false;

            boolean tourEnCours = true;
            while (tourEnCours) {
                InterfaceConsole.afficherPlateauEtMain(this);

                String action = InterfaceConsole.recupererActionJoueur();

                if (action.equalsIgnoreCase("fin")) {
                    tourEnCours = false;
                }
                else if (action.trim().equalsIgnoreCase("abandonner")) {
                    InterfaceConsole.abandonAffichage();
                    m_score = -5;
                    tourEnCours = false;
                }

                else if (action.equalsIgnoreCase("piocher")) {
                    if (aPiocheCeTour) {
                        InterfaceConsole.afficherErreur("Vous avez déjà pioché une carte ce tour-ci !");

                    } else {
                        m_humain.piocherCarte();
                        aPiocheCeTour = true;
                        InterfaceConsole.piocherCarteAffichage();
                    }
                }
                else if (action.startsWith("placer")) {
                    m_plateau.traiterActionPlacement(action, m_humain);
                }
                else if (action.startsWith("sacrifier")) {
                    m_plateau.traiterActionSacrifice(action, m_humain);
                }
                else {
                    InterfaceConsole.afficherErreur("Commande inconnue. Utilisez 'piocher', 'placer', 'sacrifier' ou 'fin'.");
                }
            }

            // PHASE D'ATTAQUE DU JOUEUR
            lancerAttaques(m_humain);
            if (verifierFinDePartie()) break;


            // TOUR DE L'ORDINATEUR
            jouerTourOrdinateur();

            // PHASE D'ATTAQUE DE L'ORDINATEUR
            lancerAttaques(m_ordinateur);

            m_numeroTour++;
        }
        InterfaceConsole.afficherFinManche(m_score, m_numeroPartie);

        if (m_numeroPartie == 2) {
            proposerChoixCarteBonus();

            List<Carte> cartesDisponibles = new ArrayList<>();
            for (int i = 0; i < 8; i++) { cartesDisponibles.add(new CarteEcureuil()); }
            cartesDisponibles.add(new CarteLouveteau());
            cartesDisponibles.add(new CartePunaise());
            cartesDisponibles.add(new CartePorcEpic());
            cartesDisponibles.add(new CarteVipere());
            cartesDisponibles.add(new CarteElan());
            cartesDisponibles.add(new CarteChat());
            cartesDisponibles.add(new CarteHermine());
            for (Carte cb : m_cartesBonus) {
                cartesDisponibles.add(cb);
            }
            String[] outNomSacrifie = new String[1];
            Carte carteAmelioree = GestionnairePouvoirs.appliquerPierreSacrifice(cartesDisponibles, outNomSacrifie);

            if (outNomSacrifie[0] != null) {
                this.m_carteSacrifieeNom = outNomSacrifie[0];
            }

            if (carteAmelioree != null) {
                this.m_carteReceptriceNom = carteAmelioree.getNom();

                for (int i = 0; i < m_cartesBonus.size(); i++) {
                    if (m_cartesBonus.get(i).getNom().equals(m_carteSacrifieeNom)) {
                        m_cartesBonus.remove(i);
                        break;
                    }
                }

                for (int i = 0; i < m_cartesBonus.size(); i++) {
                    if (m_cartesBonus.get(i).getNom().equals(carteAmelioree.getNom())) {
                        m_cartesBonus.remove(i);
                        break;
                    }
                }

                m_cartesBonus.add(carteAmelioree);
            }
        }
        m_numeroPartie++;

    }

    private void initialiserPartie() {
        m_score = 0;
        m_numeroTour = 0;
        m_humain.reinitialiserOs();

        for (int i = 0; i < 4; i++) {
            m_plateau.getLigneJoueur()[i] = null;
            m_plateau.getLigneAdversaire()[i] = null;
            m_plateau.getLignePrevisionsAdversaire()[i] = null;
        }

        m_humain.getMain().clear();
        m_humain.getPioche().clear();

        // 1. Les Écureuils de base
        int nbEcureuils = 8;
        if ("Écureuil".equals(m_carteReceptriceNom) || "Écureuil".equals(m_carteSacrifieeNom)) {
            nbEcureuils = 7;
        }
        for (int i = 0; i < nbEcureuils; i++) {
            m_humain.getPioche().add(new CarteEcureuil());
        }

        // 2. Ajout des cartes de base
        if (!"Louveteau".equals(m_carteSacrifieeNom) && !contientCarteBonus("Louveteau") && !"Louveteau".equals(m_carteReceptriceNom)) {
            m_humain.getPioche().add(new CarteLouveteau());
        }
        if (!"Punaise".equals(m_carteSacrifieeNom) && !contientCarteBonus("Punaise") && !"Punaise".equals(m_carteReceptriceNom)) {
            m_humain.getPioche().add(new CartePunaise());
        }
        if (!"PorcEpic".equals(m_carteSacrifieeNom) && !contientCarteBonus("PorcEpic") && !"PorcEpic".equals(m_carteReceptriceNom)) {
            m_humain.getPioche().add(new CartePorcEpic());
        }
        if (!"Vipère".equals(m_carteSacrifieeNom) && !contientCarteBonus("Vipère") && !"Vipère".equals(m_carteReceptriceNom)) {
            m_humain.getPioche().add(new CarteVipere());
        }
        if (!"Élan".equals(m_carteSacrifieeNom) && !contientCarteBonus("Élan") && !"Élan".equals(m_carteReceptriceNom)) {
            m_humain.getPioche().add(new CarteElan());
        }
        if (!"Chat".equals(m_carteSacrifieeNom) && !contientCarteBonus("Chat") && !"Chat".equals(m_carteReceptriceNom)) {
            m_humain.getPioche().add(new CarteChat());
        }
        if (!"Hermine".equals(m_carteSacrifieeNom) && !contientCarteBonus("Hermine") && !"Hermine".equals(m_carteReceptriceNom)) {
            m_humain.getPioche().add(new CarteHermine());
        }

        // 3. Ajout des cartes bonus (dont la carte améliorée)
        for (Carte carteBonus : m_cartesBonus) {
            m_humain.getPioche().add(carteBonus);
        }

        m_humain.melangerPioche();

        m_ordinateur.getMain().clear();
        m_ordinateur.getPioche().clear();

        // Configuration de la pioche de l'ordinateur selon la manche
        if (m_numeroPartie == 1) {
            for (int i = 0; i < 8; i++) {
                m_ordinateur.getPioche().add(new CarteCoyote());
            }
            for (int i = 0; i < 7; i++) {
                m_ordinateur.getPioche().add(new CarteMoineau());
            }
        }
        else if (m_numeroPartie == 2) {
            for (int i = 0; i < 5; i++) {
                m_ordinateur.getPioche().add(new CarteCoyote());
            }
            for (int i = 0; i < 5; i++) {
                m_ordinateur.getPioche().add(new CartePunaise());
            }
            for (int i = 0; i < 5; i++) {
                m_ordinateur.getPioche().add(new CarteLoup());
            }
        }
        else {
            for (int i = 0; i < 5; i++) {
                m_ordinateur.getPioche().add(new CarteCorbeau());
            }
            for (int i = 0; i < 5; i++) {
                m_ordinateur.getPioche().add(new CarteLoup());
            }
            for (int i = 0; i < 5; i++) {
                m_ordinateur.getPioche().add(new CarteGrizzly());
            }
        }

        m_plateau.getLigneJoueur()[1] = new CarteRocher();
        m_plateau.getLigneAdversaire()[3] = new CarteSapin();

        for (int i = 0; i < 4; i++) {
            m_humain.piocherCarte();
            m_ordinateur.piocherCarte();
        }
    }

    private boolean contientCarteBonus(String nom) {
        for (Carte c : m_cartesBonus) {
            if (c.getNom().equals(nom)) {
                return true;
            }
        }
        return false;
    }

    public void prevoirProchainCoupOrdinateur() {
        // MANCHE 1 : Introduction soft
        if (m_numeroPartie == 1) {
            if (m_numeroTour == 0) {
                m_plateau.preparerAttaqueAdversaire(new CarteLouveteau(), 0);
                m_plateau.preparerAttaqueAdversaire(new CarteMoineau(), 2);
            }
            else if (m_numeroTour == 1) {
                m_plateau.preparerAttaqueAdversaire(new CarteCoyote(), 1);
            }
        }
        // MANCHE 2
        else if (m_numeroPartie == 2) {
            if (m_numeroTour == 0) {
                m_plateau.preparerAttaqueAdversaire(new CartePunaise(), 1);
            }
            else if (m_numeroTour == 1) {
                m_plateau.preparerAttaqueAdversaire(new CartePorcEpic(), 0);
            }
            else if (m_numeroTour == 2) {
                m_plateau.preparerAttaqueAdversaire(new CarteCoyote(), 2);
            }
        }
        // MANCHE 3 : Le boss final
        else if (m_numeroPartie == 3) {
            if (m_numeroTour == 0) {
                m_plateau.preparerAttaqueAdversaire(new CarteCorbeau(), 2);
            }
            else if (m_numeroTour == 1) {
                m_plateau.preparerAttaqueAdversaire(new CarteGrizzly(), 1);
            }
            else if (m_numeroTour == 2) {
                m_plateau.preparerAttaqueAdversaire(new CarteElan(), 0);
            }
        }
    }

    public void jouerTourOrdinateur() {
        for (int i = 0; i < 4; i++) {
            Carte cartePrevue = m_plateau.getLignePrevisionsAdversaire()[i];
            if (cartePrevue != null) {
                if (m_plateau.getCarteAuPoste(false, i) == null) {
                    m_plateau.poserCarteAdversaire(cartePrevue, i);
                    m_plateau.getLignePrevisionsAdversaire()[i] = null;
                }
            }
        }
    }

    public void lancerAttaques(Joueur attaquant) {
        boolean estHumain = (attaquant == m_humain);

        for (int i = 0; i < 4; i++) {
            Carte carteAttaquante = m_plateau.getCarteAuPoste(estHumain, i);

            if (carteAttaquante != null && carteAttaquante.getAttaque() > 0) {
                Carte carteAdverse = m_plateau.getCarteAuPoste(!estHumain, i);

                int degatsAInfliger = GestionnairePouvoirs.appliquerPuant(carteAdverse, carteAttaquante.getAttaque());

                if (carteAttaquante.estVolant() || carteAdverse == null) {
                    if (estHumain) {
                        m_score += degatsAInfliger;
                    } else {
                        m_score -= degatsAInfliger;
                    }
                    InterfaceConsole.afficherDegatsScore(carteAttaquante, degatsAInfliger);
                } else {
                    carteAdverse.perdrePointsDeVie(degatsAInfliger);
                    InterfaceConsole.afficherDegatsCarte(carteAttaquante, carteAdverse, degatsAInfliger);

                    GestionnairePouvoirs.appliquerContactEtPiques(carteAttaquante, carteAdverse, degatsAInfliger, estHumain, i, m_plateau);

                    if (carteAdverse.getPV() <= 0) {
                        m_plateau.retirerCarte(!estHumain, i);
                    }
                }
            }
        }

        GestionnairePouvoirs.appliquerCoureurs(estHumain, m_plateau);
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
        if(m_numeroPartie > 3)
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


    private void proposerChoixCarteBonus() {
        InterfaceConsole.choixBonusAffichage();

        String choix = InterfaceConsole.recupererChoixBonus();

        if (choix.equals("1")) {
            Carte grizzly = new CarteGrizzly();
            m_cartesBonus.add(grizzly);
            InterfaceConsole.validBonus(grizzly);
        } else {
            Carte corbeau = new CarteCorbeau();
            m_cartesBonus.add(corbeau);
            InterfaceConsole.validBonus(corbeau);
        }
    }
}

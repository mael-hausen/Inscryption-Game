package presentation;

import java.util.List;
import java.util.Scanner;
import jeu.GestionnaireJeu;
import jeu.Carte;
import jeu.Plateau;
import jeu.Joueur;

public class InterfaceConsole {
    private static final Scanner scanner = new Scanner(System.in);

    public InterfaceConsole() {}


    private static String completerEspaces(String texte, int tailleTotale) {
        while (texte.length() < tailleTotale) {
            texte = texte + " ";
        }
        return texte;
    }

    public static void afficherPlateauEtMain(GestionnaireJeu jeu) {
        Plateau plateau = jeu.getPlateau();
        Joueur humain = jeu.getHumain();

        // Modification ici : Ajout de la manche actuelle sur 3
        System.out.println("\n=================== INSCRIPTION (PHASE 1) ===================");
        System.out.println("Manche : " + jeu.getNumeroPartie() + " / 3 | Score Balance : " + jeu.getScore() + " | Tour : " + (jeu.getNumeroTour()+1));
        System.out.println("Ressources   : Sang disponible : " + humain.getSangTour() + " | Os en reserve : " + humain.getReserveOs());
        System.out.println("=============================================================");

        // 1. Previsions de l'adversaire
        System.out.println("\n[PREVISIONS ADVERSAIRE]");
        afficherLignePlateau(plateau.getLignePrevisionsAdversaire());

        // 2. Terrain de l'adversaire
        System.out.println("\n[TERRAIN ADVERSAIRE]");
        afficherLignePlateau(plateau.getLigneAdversaire());

        System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        // 3. Terrain du joueur
        System.out.println("\n[VOTRE TERRAIN] (Cases B1 a B4)");
        afficherLignePlateau(plateau.getLigneJoueur());

        // 4. Affichage de la main simple
        System.out.println("\n[VOTRE MAIN] :");
        if (humain.getMain().isEmpty()) {
            System.out.println("  [ Votre main est vide ]");
        } else {
            for (int i = 0; i < humain.getMain().size(); i++) {
                Carte c = humain.getMain().get(i);
                System.out.println("  (" + (i + 1) + ") " + c.getNom()
                        + " [AT: " + c.getAttaque()
                        + " | PV: " + c.getPV()
                        + " | Cout Sang: " + c.getCoutSang()
                        + " | Cout Os: " + c.getCoutOs()
                        + " | Pouvoir: " + c.getPouvoir() + "]");
            }
        }


        System.out.println("\n[VOTRE PIOCHE] : il reste " + humain.getPioche().size() + " carte(s) dans le deck.");
        System.out.println("=============================================================\n");
    }


    public static void afficherLignePlateau(Carte[] ligne) {
        // Le cadre fait 12 tirets de large entre les pipes '|'
        String bordure = "+------------+   ";

        // Etape 1 : Afficher les bordures superieures
        for (int i = 0; i < 4; i++) {
            System.out.print(bordure);
        }
        System.out.println();

        // Etape 2 : Afficher les Noms
        for (int i = 0; i < 4; i++) {
            Carte c = ligne[i];
            if (c == null) {
                System.out.print("|   (Vide)   |   ");
            } else {
                String nom = " " + c.getNom();
                if (nom.length() > 12) {
                    nom = nom.substring(0, 12);
                }
                System.out.print("|" + completerEspaces(nom, 12) + "|   ");
            }
        }
        System.out.println();

        // Etape 3 : Afficher l'Attaque (AT) et les PV
        for (int i = 0; i < 4; i++) {
            Carte c = ligne[i];
            if (c == null) {
                System.out.print("|            |   ");
            } else {
                String stats = " AT:" + c.getAttaque() + " PV:" + c.getPV();
                if (stats.length() > 12) {
                    stats = stats.substring(0, 12);
                }
                System.out.print("|" + completerEspaces(stats, 12) + "|   ");
            }
        }
        System.out.println();

        // Etape 4 : Afficher les Couts (SG pour Sang et OS pour Os) et pouvoir
        for (int i = 0; i < 4; i++) {
            Carte c = ligne[i];
            if (c == null) {
                System.out.print("|            |   ");
            } else {
                String couts = " SG:" + c.getCoutSang() + " OS:" + c.getCoutOs();
                if (couts.length() > 12) {
                    couts = couts.substring(0, 12);
                }
                System.out.print("|" + completerEspaces(couts, 12) + "|   ");
            }
        }
        System.out.println();

        for (int i = 0; i < 4; i++) {
            Carte c = ligne[i];
            if (c == null) {
                System.out.print("|            |   ");
            } else {
                String pwr = " " + c.getPouvoir();
                if (pwr.length() > 12) {
                    pwr = pwr.substring(0, 12);
                }
                System.out.print("|" + completerEspaces(pwr, 12) + "|   ");
            }
        }
        System.out.println();

        // Etape 5 : Afficher les bordures inferieures
        for (int i = 0; i < 4; i++) {
            System.out.print(bordure);
        }
        System.out.println();
    }

    public static String recupererActionJoueur() {
        System.out.println("Actions possibles : 'piocher', 'placer <num_carte> <pos>', 'sacrifier <pos>',  'fin', 'abandonner'");
        System.out.print("Votre choix > ");
        String e = scanner.nextLine().trim().toLowerCase();

        while (!e.equalsIgnoreCase("piocher") && !e.startsWith("placer") && !e.startsWith("sacrifier") && !e.equalsIgnoreCase("fin") && !e.equalsIgnoreCase("abandonner")) {
            System.out.println("\nERREUR : Veuillez saisir votre action correctement.");
            System.out.println("Actions valides : 'piocher', 'placer <num_carte> <pos>', 'sacrifier <pos>', 'fin', 'abandonner'");
            System.out.print("Votre choix > ");
            e = scanner.nextLine().trim().toLowerCase();
        }
        return e;
    }

    public static void afficherErreur(String message) {
        System.out.println("ERREUR : " + message);
    }

    public static void afficherNvPartie() {
        System.out.println("\n\t. . . . . . . . . . . . . . . . . . . . . . . . . . . . . . .");
        System.out.println("\t ___________________________________________________________ ");
        System.out.println("\t|                                                           |");
        System.out.println("\t|                      NOUVELLE MANCHE                      |");
        System.out.println("\t|___________________________________________________________|");
        System.out.println("\t|                                                           |");
        System.out.println("\t|  Les cartes sont rebattues... Le plateau se réinitialise. |");
        System.out.println("\t|        La balance est à zéro. Avance ton premier pion.    |");
        System.out.println("\t|___________________________________________________________|");
        System.out.println("\t. . . . . . . . . . . . . . . . . . . . . . . . . . . . . . .\n");
    }

    public static void afficherDebutJeu() {
        System.out.println("  ___ _   _ ____   ____ ______     ______ _____ ___ ___  _   _ ");
        System.out.println(" |_ _| \\ | / ___| / ___|  _ \\ \\   / /  _ \\_   _|_ _/ _ \\| \\ | |");
        System.out.println("  | ||  \\| \\___ \\| |   | |_) \\ \\ / /| |_) || |  | | | | |  \\| |");
        System.out.println("  | || |\\  |___) | |___|  _ < \\ V / |  __/ | |  | | |_| | |\\  |");
        System.out.println(" |___|_| \\_|____/ \\____|_| \\_\\ |_|  |_|    |_| |___\\___/|_| \\_|");
        System.out.println("                                                               ");
        System.out.println("=============================================================================");
        System.out.println("               L'obscurité s'installe dans la forêt....              ");
        System.out.println("               Bonne chance, voyageur. Tu en auras besoin.                       ");
        System.out.println("=============================================================================\n");
    }

    public static void afficherFinJeu(int m_nbVictoire) {
        System.out.println("\n=================================================================================");
        System.out.println("                             --- FIN DE LA PARTIE ---                            ");
        System.out.println("=================================================================================");

        if (m_nbVictoire == 3) {
            System.out.println(" [MAÎTRE DE LA FORÊT]");
            System.out.println(" Impitoyable. Tu as triomphé des trois manches sans ciller.");
            System.out.println(" Les créatures de ces bois se souviendront de ton nom... et de tes sacrifices.");
        }
        else if (m_nbVictoire > 0) {
            System.out.println(" [SURVIVANT DES OMBRES]");
            System.out.println(" Tu as arraché " + m_nbVictoire + " victoire(s) aux griffes de l'adversaire.");
            System.out.println(" La forêt t'accorde son respect mutuel. Tu repars vivant, mais changé.");
        }
        else {
            System.out.println(" [ÂME PERDUE]");
            System.out.println(" La pioche est vide, le sang a coulé, ou tu as préféré fuir.");
            System.out.println(" Les arbres murmurent ton échec... Ton histoire s'arrête ici, dans l'oubli.");
        }

        System.out.println("=================================================================================");
        System.out.println("                      Merci d'avoir joué à INSCRYPTION.\n               Jeu créé par HAUSEN Maël et CHATIBI Mohamed");
        System.out.println("=================================================================================\n");
    }

    public static void afficherDegatsScore(Carte attaquant, int degats) {
        System.out.println(" [ATTAQUE] " + attaquant.getNom() + " inflige " + degats + " point(s) de degat directement a la balance !");
    }

    public static void afficherDegatsCarte(Carte attaquant, Carte cible, int degats) {
        System.out.println(" [COMBAT] " + attaquant.getNom() + " attaque " + cible.getNom() + " et lui inflige " + degats + " degat(s).");
        if (cible.getPV() <= 0) {
            System.out.println(" [MORT] " + cible.getNom() + " a ete balaye du terrain !");
        } else {
            System.out.println(" [STATUT] " + cible.getNom() + " a maintenant " + cible.getPV() + " PV restants.");
        }
    }

    public static void afficherFinManche(int score, int numeroManche) {
        System.out.println("\n=============================================================");
        if (score >= 5) {
            System.out.println("VICTOIRE ! Vous avez remporte la manche " + numeroManche + " !");
            System.out.println("Les yeux de votre adversaire se serrent de depit...");
        } else {
            System.out.println("DEFAITE... Vous avez perdu la manche " + numeroManche + ".");
            System.out.println("L'adversaire avance ses pions dans l'obscurite...");
        }
        System.out.println("=============================================================\n");
    }

    public static String recupererChoixBonus() {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        String choix = "";
        boolean saisieValide = false;

        while (!saisieValide) {
            System.out.print("Entrez votre choix (1 ou 2) : ");
            choix = sc.nextLine().trim();

            if (choix.equals("1") || choix.equals("2")) {
                saisieValide = true;
            } else {
                System.out.println("[ERREUR] Saisie invalide. Vous devez taper uniquement '1' pour le Grizzly ou '2' pour le Corbeau.");
            }
        }
        return choix;
    }

    public static void abandonAffichage()
    {
        System.out.println("\n[ABANDON] Vous jetez l'éponge durant la manche... L'adversaire sourit dans l'ombre.");
    }

    public static void piocheVideAffichage(){
        System.out.println("\n[FIN DE PARTIE] Votre pioche est completement vide ! Vous n'avez plus d'animaux a invoquer...");
    }

    public static void piocherCarteAffichage(){
        System.out.println("[PIOCHE] Vous avez pioché une carte.");
    }

    public static void choixBonusAffichage()
    {
        System.out.println("\n---  RECOMPENSE DE FIN DE MANCHE ---");
        System.out.println("Choisissez une carte à ajouter définitivement à votre deck pour le Boss Final :");
        System.out.println("1. Un puissant Grizzly (Attaque: 4, PV: 6, Coût: 3 Sang)");
        System.out.println("2. Un Corbeau agile (Attaque: 2, PV: 3, Coût: 2 Sang, Volant)");
    }

    public static void validBonus(Carte carte)
    {
        System.out.println("[BONUS] Un(e) " + carte.getNom() + " a été ajouté à votre pioche !");
    }

    public static void afficherPouvoirNombreusesVies(String nom) {
        System.out.println("[POUVOIR] " + nom + " a de nombreuses vies ! Elle offre son sang mais reste sur le terrain.");
    }

    public static void afficherPouvoirCroissance(String ancien, String nouveau) {
        System.out.println("[CROISSANCE] Votre " + ancien + " évolue en un majestueux " + nouveau + " !");
    }

    public static void afficherPouvoirContactMortel(String nomCible) {
        System.out.println("[CONTACT MORTEL] " + nomCible + " succombe instantanément au venin !");
    }

    public static void afficherPouvoirPiquesPointues(String defenseur, String attaquant) {
        System.out.println("[PIQUES POINTUES] " + defenseur + " blesse " + attaquant + " en retour (-1 PV).");
    }

    public static void afficherPouvoirCoureur(String nom, String direction) {
        System.out.println("[COUREUR] " + nom + " se décale vers la " + direction + ".");
    }

    public static int choisirCarteASacrifierPierre(java.util.List<Carte> main) {
        System.out.println("\n=============================================================");
        System.out.println("  [PIERRE DE SACRIFICE] Un autel de pierre s'élève... ");
        System.out.println("=============================================================");
        if (main.isEmpty()) return -1;

        System.out.println("Choisissez une carte de votre main à DÉTRUIRE pour extraire son pouvoir :");
        for (int i = 0; i < main.size(); i++) {
            System.out.println((i + 1) + " - " + main.get(i).getNom() + " [Pouvoir: " + main.get(i).getPouvoir() + "]");
        }
        int idx = -1;
        while (idx < 0 || idx >= main.size()) {
            System.out.print("Numéro de la carte à sacrifier : ");
            try { idx = Integer.parseInt(scanner.nextLine().trim()) - 1; } catch (Exception e) {}
        }
        return idx;
    }

    public static int choisirCarteReceptricePierre(List<Carte> main, String pouvoirExtrait) {
        System.out.println("\nPouvoir extrait : ★ " + pouvoirExtrait + " ★");
        System.out.println("Choisissez une carte de votre main qui va RECEVOIR ce pouvoir :");
        for (int i = 0; i < main.size(); i++) {
            System.out.println((i + 1) + " - " + main.get(i).getNom() + " [Pouvoir actuel: " + main.get(i).getPouvoir() + "]");
        }
        int idx = -1;
        while (idx < 0 || idx >= main.size()) {
            System.out.print("Numéro de la carte réceptrice : ");
            try {
                idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            }
            catch (Exception e) {}
        }
        return idx;
    }

    public static void afficherMessagePouvoir(int code) {
        switch (code) {
            case 1:
                System.out.println("[PIERRE] Cette carte n'avait aucun pouvoir transmissible.");
                break;
            case 2:
                System.out.println("[PIERRE] Aucune carte en main pour recevoir le pouvoir.");
                break;
            case 3:
                System.out.println("[SUCCÈS] Pouvoir transféré avec succès !");
                break;
            default:
                System.out.println("[INFO] Action de pouvoir inconnue.");
                break;
        }
    }

}
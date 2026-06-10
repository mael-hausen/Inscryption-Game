package jeu;

import animaux.*;
import obstacles.*;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class GestionnairePouvoirsTest {

    private Plateau plateau;

    @Before
    public void setUp() {
        plateau = new Plateau();
    }

    // ─── appliquerPuant ─────────────────────────────────────────────────────────

    @Test
    public void testPuantReduitDegats() {
        CartePunaise punaise = new CartePunaise();
        int degats = GestionnairePouvoirs.appliquerPuant(punaise, 3);
        assertEquals(2, degats);
    }

    @Test
    public void testPuantNePasDescendreEnDessousZero() {
        CartePunaise punaise = new CartePunaise();
        int degats = GestionnairePouvoirs.appliquerPuant(punaise, 0);
        assertEquals(0, degats);
    }

    @Test
    public void testSansPuantDegatsInchanges() {
        CarteLoup loup = new CarteLoup();
        int degats = GestionnairePouvoirs.appliquerPuant(loup, 3);
        assertEquals(3, degats);
    }

    @Test
    public void testPuantAvecAdverseNull() {
        int degats = GestionnairePouvoirs.appliquerPuant(null, 3);
        assertEquals(3, degats);
    }

    // ─── appliquerContactEtPiques : Contact mortel ──────────────────────────────

    @Test
    public void testContactMortelTueAnimal() {
        CarteVipere vipere = new CarteVipere();
        CarteLoup loup = new CarteLoup();
        plateau.poserCarteJoueur(vipere, 0);
        plateau.poserCarteAdversaire(loup, 0);

        GestionnairePouvoirs.appliquerContactEtPiques(vipere, loup, 1, true, 0, plateau);
        assertTrue(loup.estMorte());
    }

    @Test
    public void testContactMortelSansEffetSurRocher() {
        CarteVipere vipere = new CarteVipere();
        CarteRocher rocher = new CarteRocher();
        int pvInitial = rocher.getPV();

        GestionnairePouvoirs.appliquerContactEtPiques(vipere, rocher, 1, true, 0, plateau);
        assertEquals(pvInitial, rocher.getPV());
    }

    @Test
    public void testContactMortelSansEffetSurSapin() {
        CarteVipere vipere = new CarteVipere();
        CarteSapin sapin = new CarteSapin();
        int pvInitial = sapin.getPV();

        GestionnairePouvoirs.appliquerContactEtPiques(vipere, sapin, 1, true, 0, plateau);
        assertEquals(pvInitial, sapin.getPV());
    }

    @Test
    public void testContactMortelSansEffetSiDegatsZero() {
        CarteVipere vipere = new CarteVipere();
        CarteLoup loup = new CarteLoup();
        int pvInitial = loup.getPV();

        GestionnairePouvoirs.appliquerContactEtPiques(vipere, loup, 0, true, 0, plateau);
        assertEquals(pvInitial, loup.getPV());
    }

    // ─── appliquerContactEtPiques : Piques pointues ─────────────────────────────

    @Test
    public void testPiquesPointuesBlesseLAttaquant() {
        CarteLoup loup = new CarteLoup();
        CartePorcEpic porcEpic = new CartePorcEpic();
        plateau.poserCarteJoueur(loup, 0);
        plateau.poserCarteAdversaire(porcEpic, 0);

        GestionnairePouvoirs.appliquerContactEtPiques(loup, porcEpic, 2, true, 0, plateau);
        assertEquals(loup.getPV(), new CarteLoup().getPV() - 1);
    }

    @Test
    public void testPiquesPointuesSansEffetSiDegatsZero() {
        CarteLoup loup = new CarteLoup();
        CartePorcEpic porcEpic = new CartePorcEpic();
        int pvLoupInitial = loup.getPV();

        GestionnairePouvoirs.appliquerContactEtPiques(loup, porcEpic, 0, true, 0, plateau);
        assertEquals(pvLoupInitial, loup.getPV());
    }

    // ─── appliquerCoureurs ──────────────────────────────────────────────────────

    @Test
    public void testCoureurSeDeplaceADroite() {
        CarteElan elan = new CarteElan();
        plateau.poserCarteJoueur(elan, 0);
        // poste 1 libre

        GestionnairePouvoirs.appliquerCoureurs(true, plateau);
        assertNull(plateau.getCarteAuPoste(true, 0));
        assertEquals(elan, plateau.getCarteAuPoste(true, 1));
    }

    @Test
    public void testCoureurSeDeplaceAGaucheQuandDroiteOccupee() {
        CarteElan elan = new CarteElan();
        CarteLoup bloqueur = new CarteLoup();
        plateau.poserCarteJoueur(elan, 1);
        plateau.poserCarteJoueur(bloqueur, 2); // droite occupée
        // poste 0 libre

        GestionnairePouvoirs.appliquerCoureurs(true, plateau);
        assertNull(plateau.getCarteAuPoste(true, 1));
        assertEquals(elan, plateau.getCarteAuPoste(true, 0));
    }

    @Test
    public void testCoureurResteSiBloque() {
        CarteElan elan = new CarteElan();
        CarteLoup gauche = new CarteLoup();
        CarteLoup droite = new CarteLoup();
        plateau.poserCarteJoueur(gauche, 0);
        plateau.poserCarteJoueur(elan, 1);
        plateau.poserCarteJoueur(droite, 2);

        GestionnairePouvoirs.appliquerCoureurs(true, plateau);
        assertEquals(elan, plateau.getCarteAuPoste(true, 1));
    }

    @Test
    public void testSansCoureurPasDeDeplaceme() {
        CarteLoup loup = new CarteLoup();
        plateau.poserCarteJoueur(loup, 0);

        GestionnairePouvoirs.appliquerCoureurs(true, plateau);
        assertEquals(loup, plateau.getCarteAuPoste(true, 0));
    }

    // ─── appliquerCroissance ────────────────────────────────────────────────────

    @Test
    public void testLouvetauTransformeEnLoupApresUnTour() {
        plateau.poserCarteJoueur(new CarteLouveteau(), 0);

        GestionnairePouvoirs.appliquerCroissance(plateau);

        Carte apres = plateau.getCarteAuPoste(true, 0);
        assertNotNull(apres);
        assertEquals(NomCarte.LOUP.getLibelle(), apres.getNom());
    }

    @Test
    public void testCarteNormaleNeSeTranforme() {
        CarteLoup loup = new CarteLoup();
        plateau.poserCarteJoueur(loup, 0);

        GestionnairePouvoirs.appliquerCroissance(plateau);

        assertEquals(loup, plateau.getCarteAuPoste(true, 0));
    }
}

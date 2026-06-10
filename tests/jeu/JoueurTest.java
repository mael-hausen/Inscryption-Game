package jeu;

import animaux.*;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.List;

public class JoueurTest {

    private Joueur joueur;

    @Before
    public void setUp() {
        joueur = new Joueur("Alice");
    }

    // ─── Construction ───────────────────────────────────────────────────────────

    @Test
    public void testNom() {
        assertEquals("Alice", joueur.getNom());
    }

    @Test
    public void testMainVideeInitialement() {
        assertTrue(joueur.getMain().isEmpty());
    }

    @Test
    public void testPiocheVideInitialement() {
        assertTrue(joueur.getPioche().isEmpty());
    }

    @Test
    public void testOsInitialZero() {
        assertEquals(0, joueur.getReserveOs());
    }

    @Test
    public void testSangInitialZero() {
        assertEquals(0, joueur.getSangTour());
    }

    // ─── Pioche ─────────────────────────────────────────────────────────────────

    @Test
    public void testPiocherCarte() {
        joueur.getPioche().add(new CarteLoup());
        joueur.piocherCarte();
        assertEquals(1, joueur.getMain().size());
        assertTrue(joueur.getPioche().isEmpty());
    }

    @Test
    public void testPiocherCartePiocheVide() {
        joueur.piocherCarte(); // ne doit pas planter
        assertTrue(joueur.getMain().isEmpty());
    }

    @Test
    public void testPiocherOrdrePreserve() {
        CarteLoup loup = new CarteLoup();
        CarteMoineau moineau = new CarteMoineau();
        joueur.getPioche().add(loup);
        joueur.getPioche().add(moineau);
        joueur.piocherCarte();
        assertEquals(loup, joueur.getMain().get(0));
    }

    // ─── Ressources ─────────────────────────────────────────────────────────────

    @Test
    public void testAjouterOs() {
        joueur.ajouterOs(3);
        assertEquals(3, joueur.getReserveOs());
    }

    @Test
    public void testRetirerOs() {
        joueur.ajouterOs(3);
        joueur.ajouterOs(-2);
        assertEquals(1, joueur.getReserveOs());
    }

    @Test
    public void testReinitialiserOs() {
        joueur.ajouterOs(5);
        joueur.reinitialiserOs();
        assertEquals(0, joueur.getReserveOs());
    }

    @Test
    public void testAjouterSang() {
        joueur.ajouterSang(2);
        assertEquals(2, joueur.getSangTour());
    }

    @Test
    public void testReinitialiserSang() {
        joueur.ajouterSang(3);
        joueur.reinitialiserSang();
        assertEquals(0, joueur.getSangTour());
    }

    // ─── Constructeur avec pioche ────────────────────────────────────────────────

    @Test
    public void testConstructeurAvecPioche() {
        List<Carte> pioche = new ArrayList<>();
        pioche.add(new CarteLoup());
        Joueur j2 = new Joueur("Bob", pioche);
        assertEquals(1, j2.getPioche().size());
        assertTrue(j2.getMain().isEmpty());
    }
}

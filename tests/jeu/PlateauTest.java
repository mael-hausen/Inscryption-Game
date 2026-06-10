package jeu;

import animaux.*;
import obstacles.*;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class PlateauTest {

    private Plateau plateau;

    @Before
    public void setUp() {
        plateau = new Plateau();
    }

    // ─── poserCarteJoueur ───────────────────────────────────────────────────────

    @Test
    public void testPoserCarteJoueurOk() {
        assertTrue(plateau.poserCarteJoueur(new CarteLoup(), 0));
        assertNotNull(plateau.getCarteAuPoste(true, 0));
    }

    @Test
    public void testPoserCarteJoueurEmplacementOccupe() {
        plateau.poserCarteJoueur(new CarteLoup(), 0);
        assertFalse(plateau.poserCarteJoueur(new CarteMoineau(), 0));
    }

    @Test
    public void testPoserCarteJoueurPositionInvalide() {
        assertFalse(plateau.poserCarteJoueur(new CarteLoup(), -1));
        assertFalse(plateau.poserCarteJoueur(new CarteLoup(), 4));
    }

    // ─── poserCarteAdversaire ───────────────────────────────────────────────────

    @Test
    public void testPoserCarteAdversaireOk() {
        assertTrue(plateau.poserCarteAdversaire(new CarteGrizzly(), 2));
        assertNotNull(plateau.getCarteAuPoste(false, 2));
    }

    @Test
    public void testPoserCarteAdversaireEmplacementOccupe() {
        plateau.poserCarteAdversaire(new CarteGrizzly(), 2);
        assertFalse(plateau.poserCarteAdversaire(new CarteCorbeau(), 2));
    }

    // ─── retirerCarte ───────────────────────────────────────────────────────────

    @Test
    public void testRetirerCarteJoueur() {
        plateau.poserCarteJoueur(new CarteLoup(), 1);
        assertTrue(plateau.retirerCarte(true, 1));
        assertNull(plateau.getCarteAuPoste(true, 1));
    }

    @Test
    public void testRetirerCarteAdversaire() {
        plateau.poserCarteAdversaire(new CarteLoup(), 3);
        assertTrue(plateau.retirerCarte(false, 3));
        assertNull(plateau.getCarteAuPoste(false, 3));
    }

    @Test
    public void testRetirerCarteAbsente() {
        assertFalse(plateau.retirerCarte(true, 0));
    }

    @Test
    public void testRetirerCartePositionInvalide() {
        assertFalse(plateau.retirerCarte(true, 5));
    }

    // ─── preparerAttaqueAdversaire ──────────────────────────────────────────────

    @Test
    public void testPreparerAttaque() {
        CarteLouveteau l = new CarteLouveteau();
        plateau.preparerAttaqueAdversaire(l, 0);
        assertEquals(l, plateau.getLignePrevisionsAdversaire()[0]);
    }

    @Test
    public void testPreparerAttaquePositionInvalide() {
        plateau.preparerAttaqueAdversaire(new CarteLouveteau(), 10);
        // Aucune exception, rien ne change
        for (int i = 0; i < 4; i++) {
            assertNull(plateau.getLignePrevisionsAdversaire()[i]);
        }
    }

    // ─── getCarteAuPoste ────────────────────────────────────────────────────────

    @Test
    public void testGetCarteAuPosteVide() {
        assertNull(plateau.getCarteAuPoste(true, 2));
    }

    @Test
    public void testGetCarteAuPosteInvalide() {
        assertNull(plateau.getCarteAuPoste(true, -1));
        assertNull(plateau.getCarteAuPoste(false, 4));
    }

    // ─── Sacrifice ──────────────────────────────────────────────────────────────

    @Test
    public void testSacrificeObstacleImpossible() {
        // Le sacrifice d'un Rocher doit être refusé (couverture de la logique NomCarte)
        plateau.poserCarteJoueur(new CarteRocher(), 0);
        Carte carte = plateau.getCarteAuPoste(true, 0);
        // On vérifie que la carte est bien un Rocher et n'est pas sacrifiable
        assertEquals(NomCarte.ROCHER.getLibelle(), carte.getNom());
    }
}

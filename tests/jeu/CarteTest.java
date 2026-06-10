package jeu;

import org.junit.Test;
import static org.junit.Assert.*;

public class CarteTest {

    // ─── Construction ───────────────────────────────────────────────────────────

    @Test
    public void testNomEtPVInitiaux() {
        Carte c = new Carte("Test", 3);
        assertEquals("Test", c.getNom());
        assertEquals(3, c.getPV());
    }

    @Test
    public void testPouvoirDefautAucun() {
        Carte c = new Carte("Test", 3);
        assertEquals(Pouvoir.AUCUN, c.getPouvoir());
    }

    // ─── PV / dégâts ────────────────────────────────────────────────────────────

    @Test
    public void testPerdrePointsDeVie() {
        Carte c = new Carte("Test", 5);
        c.perdrePointsDeVie(2);
        assertEquals(3, c.getPV());
    }

    @Test
    public void testEstMorteQuandPVZero() {
        Carte c = new Carte("Test", 1);
        c.perdrePointsDeVie(1);
        assertTrue(c.estMorte());
    }

    @Test
    public void testEstMorteQuandPVNegatif() {
        Carte c = new Carte("Test", 1);
        c.perdrePointsDeVie(5);
        assertTrue(c.estMorte());
    }

    @Test
    public void testPasEncoreMorte() {
        Carte c = new Carte("Test", 3);
        c.perdrePointsDeVie(2);
        assertFalse(c.estMorte());
    }

    // ─── Pouvoir ────────────────────────────────────────────────────────────────

    @Test
    public void testSetPouvoir() {
        Carte c = new Carte("Test", 2);
        c.setPouvoir(Pouvoir.PUANT);
        assertEquals(Pouvoir.PUANT, c.getPouvoir());
    }

    @Test
    public void testSetPouvoirContactMortel() {
        Carte c = new Carte("Test", 2);
        c.setPouvoir(Pouvoir.CONTACT_MORTEL);
        assertEquals(Pouvoir.CONTACT_MORTEL, c.getPouvoir());
    }

    // ─── Valeurs par défaut de Carte (non animal) ────────────────────────────────

    @Test
    public void testAttaqueDefautZero() {
        Carte c = new Carte("Test", 2);
        assertEquals(0, c.getAttaque());
    }

    @Test
    public void testEstVolantDefautFalse() {
        Carte c = new Carte("Test", 2);
        assertFalse(c.estVolant());
    }

    @Test
    public void testCoutSangDefautZero() {
        Carte c = new Carte("Test", 2);
        assertEquals(0, c.getCoutSang());
    }

    @Test
    public void testCoutOsDefautZero() {
        Carte c = new Carte("Test", 2);
        assertEquals(0, c.getCoutOs());
    }
}

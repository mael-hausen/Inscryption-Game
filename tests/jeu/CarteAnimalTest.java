package jeu;

import animaux.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class CarteAnimalTest {

    // ─── Statistiques des cartes concrètes ──────────────────────────────────────

    @Test
    public void testChatStats() {
        CarteAnimal chat = new CarteChat();
        assertEquals("Chat", chat.getNom());
        assertEquals(1, chat.getPV());
        assertEquals(0, chat.getAttaque());
        assertEquals(1, chat.getCoutSang());
        assertEquals(0, chat.getCoutOs());
        assertFalse(chat.estVolant());
        assertEquals(Pouvoir.NOMBREUSES_VIES, chat.getPouvoir());
    }

    @Test
    public void testLouvetauStats() {
        CarteAnimal l = new CarteLouveteau();
        assertEquals("Louveteau", l.getNom());
        assertEquals(1, l.getPV());
        assertEquals(1, l.getAttaque());
        assertEquals(Pouvoir.CROISSANCE, l.getPouvoir());
    }

    @Test
    public void testVipereStats() {
        CarteAnimal v = new CarteVipere();
        assertEquals("Vipère", v.getNom());
        assertEquals(Pouvoir.CONTACT_MORTEL, v.getPouvoir());
    }

    @Test
    public void testPunaiseStats() {
        CarteAnimal p = new CartePunaise();
        assertEquals(Pouvoir.PUANT, p.getPouvoir());
    }

    @Test
    public void testPorcEpicStats() {
        CarteAnimal pe = new CartePorcEpic();
        assertEquals(Pouvoir.PIQUES_POINTUES, pe.getPouvoir());
    }

    @Test
    public void testElanStats() {
        CarteAnimal e = new CarteElan();
        assertEquals("Élan", e.getNom());
        assertEquals(Pouvoir.COUREUR, e.getPouvoir());
        assertFalse(e.estVolant());
    }

    @Test
    public void testCorbeauEstVolant() {
        CarteAnimal corbeau = new CarteCorbeau();
        assertTrue(corbeau.estVolant());
    }

    @Test
    public void testMoineauEstVolant() {
        CarteAnimal moineau = new CarteMoineau();
        assertTrue(moineau.estVolant());
    }

    @Test
    public void testGrizzlyStats() {
        CarteAnimal g = new CarteGrizzly();
        assertEquals(6, g.getPV());
        assertEquals(4, g.getAttaque());
        assertEquals(3, g.getCoutSang());
        assertEquals(Pouvoir.AUCUN, g.getPouvoir());
    }

    @Test
    public void testCoyoteCoutOs() {
        CarteAnimal c = new CarteCoyote();
        assertEquals(4, c.getCoutOs());
        assertEquals(0, c.getCoutSang());
    }

    // ─── toursSurTerrain ────────────────────────────────────────────────────────

    @Test
    public void testToursSurTerrainInitialZero() {
        CarteAnimal l = new CarteLouveteau();
        assertEquals(0, l.getToursSurTerrain());
    }

    @Test
    public void testIncrementerTours() {
        CarteAnimal l = new CarteLouveteau();
        l.incrementerTours();
        l.incrementerTours();
        assertEquals(2, l.getToursSurTerrain());
    }
}

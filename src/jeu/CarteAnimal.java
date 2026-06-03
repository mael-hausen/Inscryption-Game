package jeu;

public class CarteAnimal extends Carte {
    private int m_attaque;
    private int m_coutSang;
    private int m_coutOs;
    private boolean m_estVolant;

    public CarteAnimal(String nom, int pv, int att, int sang, int os, boolean volant) {
        super(nom, pv);
        this.m_attaque = att;
        this.m_coutSang = sang;
        this.m_coutOs = os;
        this.m_estVolant = volant;
    }

    @Override
    public int getAttaque() {
        return this.m_attaque;
    }

    @Override
    public int getCoutSang() {
        return this.m_coutSang;
    }

    @Override
    public int getCoutOs() {
        return this.m_coutOs;
    }

    @Override
    public boolean estVolant() {
        return this.m_estVolant;
    }

    public void perdrePointsDeVie(int montant) {
        this.setPV(this.getPV() - montant);
    }
}

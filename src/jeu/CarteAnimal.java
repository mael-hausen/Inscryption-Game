package jeu;

public class CarteAnimal extends Carte {
    private int m_attaque;
    private int m_coutSang;
    private int m_coutOs;
    private boolean m_estVolant;

    protected String pouvoir = "Aucun";
    protected int toursSurTerrain = 0;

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

    @Override
    public String getPouvoir() {
        return this.pouvoir;
    }


    public void setPouvoir(String pouvoir)
    {
        this.pouvoir = pouvoir;
    }

    public int getToursSurTerrain()
    {
        return this.toursSurTerrain;
    }

    public void incrementerTours()
    {
        this.toursSurTerrain++;
    }
}

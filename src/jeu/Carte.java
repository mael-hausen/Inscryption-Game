package jeu;

public class Carte {
    private final String m_nom;
    private int m_pv;
    private Pouvoir m_pouvoir = Pouvoir.AUCUN;

    public Carte(String nom, int pv)
    {
        this.m_nom = nom;
        this.m_pv = pv;
    }

    public String getNom()
    {
        return this.m_nom;
    }

    public int getPV() {
        return this.m_pv;
    }

    public boolean estMorte() {
        return this.m_pv <= 0;
    }

    public void setPV(int pv) {
        this.m_pv = pv;
    }

    public int getAttaque() {
        return 0;
    }

    public boolean estVolant() {
        return false;
    }
    public void perdrePointsDeVie(int montant)
    {
        this.setPV(this.getPV()-montant);
    }

    public int getCoutSang() {
        return 0;
    }

    public int getCoutOs() {
        return 0;
    }

    public Pouvoir getPouvoir() {
        return this.m_pouvoir;
    }

    // Pour la croissance du Louveteau
    public void incrementerTours() {
    }

    public int getToursSurTerrain() {
        return 0;
    }

    public void setPouvoir(Pouvoir pouvoir) {
        this.m_pouvoir = pouvoir;
    }
}

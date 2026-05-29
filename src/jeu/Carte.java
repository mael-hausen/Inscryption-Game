package jeu;

public class Carte {
    private String m_nom;
    private int m_pv;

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

    public Boolean estMorte() {
        if (this.m_pv == 0)
            return true;
        return false;
    }

    public void setPV(int pv) {
        this.m_pv = this.m_pv + pv;
    }
}

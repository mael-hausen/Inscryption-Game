package jeu;

public class Carte {
    private String m_nom;
    private Integer m_pv;

    public Carte(String nom, Integer pv)
    {
        this.m_nom = nom;
        this.m_pv = pv;
    }

    public String getNom()
    {
        return this.m_nom;
    }

    public Integer getPV() {
        return this.m_pv;
    }

    public void setPV(Integer pv) {
        this.m_pv = this.m_pv + pv;
    }
}

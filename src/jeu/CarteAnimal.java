package jeu;

public class CarteAnimal extends Carte {
    private Integer m_attaque;
    private Integer m_coutSang;
    private Integer m_coutOs;
    private Boolean m_estVolant;

    public CarteAnimal(String nom, Integer pv, Integer att, Integer sang, Integer os, Boolean volant) {
        super(nom,pv);
        this.m_attaque = att;
        this.m_coutSang = sang;
        this.m_coutOs = os;
        this.m_estVolant = volant;
    }

    public Integer getAttaque()
    {
        return this.m_attaque;
    }

    public Integer getCoutSang()
    {
        return this.m_coutSang;
    }

    public Integer getCoutOs()
    {
        return this.m_coutOs;
    }

    public Boolean getEstVolant()
    {
        return this.m_estVolant;
    }

    public void perdrePointsDeVie(Integer montant)
    {
        this.setPV(this.getPV()-montant);
    }


}

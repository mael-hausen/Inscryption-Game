package animaux;

import jeu.Pouvoir;

import jeu.CarteAnimal;

public class CarteElan extends CarteAnimal {
    public CarteElan() {
        super("Élan", 4, 2, 2, 0, false);
        this.setPouvoir(Pouvoir.COUREUR);
    }
 }


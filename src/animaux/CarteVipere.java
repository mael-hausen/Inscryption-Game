package animaux;

import jeu.Pouvoir;
import jeu.CarteAnimal;

public class CarteVipere extends CarteAnimal {
    public CarteVipere() {
        super("Vipère", 1, 1, 2, 0, false);
        this.setPouvoir(Pouvoir.CONTACT_MORTEL);
    }
}
package animaux;

import jeu.Pouvoir;

import jeu.CarteAnimal;

public class CarteLouveteau extends CarteAnimal {
    public CarteLouveteau() {
        super("Louveteau", 1, 1, 1, 0, false);
        this.setPouvoir(Pouvoir.CROISSANCE);
    }
}
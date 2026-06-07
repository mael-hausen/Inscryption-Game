package animaux;

import jeu.CarteAnimal;

public class CartePunaise extends CarteAnimal {
    public CartePunaise() {
        super("Punaise", 2, 1, 0, 2, false);
        this.setPouvoir("Puant");
    }
}
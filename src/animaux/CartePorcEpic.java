package animaux;

import jeu.Pouvoir;
import jeu.CarteAnimal;

public class CartePorcEpic extends CarteAnimal {
    public CartePorcEpic() {
        super("PorcEpic", 2, 1, 1, 0, false);
        this.setPouvoir(Pouvoir.PIQUES_POINTUES);
    }
}
package animaux;

import jeu.Pouvoir;

import jeu.CarteAnimal;

public class CarteChat extends CarteAnimal {
    public CarteChat() {
        super("Chat", 1, 0, 1, 0, false);
        this.setPouvoir(Pouvoir.NOMBREUSES_VIES);
    }
}
package ui;

import cryptography.Des;

public class FenetreDes extends FenetreChiffrement {

    public FenetreDes() {
        this(new Des());
    }

    private FenetreDes(Des chiffre) {
        super("Des", chiffre::crypte, chiffre::decrypte);
    }
}

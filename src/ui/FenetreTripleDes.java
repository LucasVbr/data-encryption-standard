package ui;

import cryptography.TripleDes;

public class FenetreTripleDes extends FenetreChiffrement {

    public FenetreTripleDes() {
        this(new TripleDes());
    }

    private FenetreTripleDes(TripleDes chiffre) {
        super("Triple Des", chiffre::crypte, chiffre::decrypte);
    }
}

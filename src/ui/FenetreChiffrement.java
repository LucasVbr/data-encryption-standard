package ui;

import javax.swing.*;
import java.awt.*;
import java.util.function.Function;

/**
 * Fenêtre pour crypter et décrypter un message. Le message crypté est affiché
 * en hexadécimal : un champ de texte supprimerait certains de ses caractères.
 */
public abstract class FenetreChiffrement extends JFrame {

    private final JTextField inputMsgClair = new JTextField();
    private final JTextField inputMsgCrypte = new JTextField();

    protected FenetreChiffrement(String titre, Function<String, int[]> crypte, Function<int[], String> decrypte) {
        super(titre);

        JButton crypterButton = new JButton("Crypter");
        JButton decrypterButton = new JButton("Décrypter");

        JPanel mainPanel = new JPanel(new GridLayout(6, 1, 0, 4));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        mainPanel.add(new JLabel("Message clair"));
        mainPanel.add(inputMsgClair);
        mainPanel.add(crypterButton);
        mainPanel.add(new JLabel("Message crypté (hexadécimal)"));
        mainPanel.add(inputMsgCrypte);
        mainPanel.add(decrypterButton);
        this.add(mainPanel);

        crypterButton.addActionListener(e -> {
            try {
                inputMsgCrypte.setText(bitsToHexa(crypte.apply(inputMsgClair.getText())));
            } catch (RuntimeException ignored) {
                new FenetreErreur("Impossible de crypter le message", this);
            }
        });

        decrypterButton.addActionListener(e -> {
            try {
                inputMsgClair.setText(decrypte.apply(hexaToBits(inputMsgCrypte.getText())));
            } catch (RuntimeException ignored) {
                new FenetreErreur("Impossible de décrypter le message", this);
            }
        });

        this.setSize(480, 260);
        this.setVisible(true);
    }

    static String bitsToHexa(int[] bits) {
        StringBuilder resultat = new StringBuilder();
        for (int i = 0; i < bits.length; i += 4) {
            int valeur = bits[i] << 3 | bits[i + 1] << 2 | bits[i + 2] << 1 | bits[i + 3];
            resultat.append(Character.forDigit(valeur, 16));
        }
        return resultat.toString();
    }

    static int[] hexaToBits(String hexa) {
        hexa = hexa.trim();
        int[] resultat = new int[hexa.length() * 4];
        for (int i = 0; i < resultat.length; i++) {
            int valeur = Character.digit(hexa.charAt(i / 4), 16);
            if (valeur < 0) throw new IllegalArgumentException("Le message crypté n'est pas en hexadécimal");
            resultat[i] = valeur >> (3 - i % 4) & 1;
        }
        return resultat;
    }
}

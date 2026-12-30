package ui;

import javax.swing.*;
import java.awt.*;

/**
 * Menu de l'application
 */
public class App extends JFrame {

    public App() {
        super("Projet Cryptographie");

        JButton desButton = new JButton("Des");
        JButton tripleDesButton = new JButton("Triple Des");
        JButton quitterButton = new JButton("Quitter");

        JPanel mainPanel = new JPanel(new GridLayout(3, 1, 0, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));
        mainPanel.add(desButton);
        mainPanel.add(tripleDesButton);
        mainPanel.add(quitterButton);
        this.add(mainPanel);

        // Actions
        desButton.addActionListener(e -> new FenetreDes());
        tripleDesButton.addActionListener(e -> new FenetreTripleDes());
        quitterButton.addActionListener(e -> System.exit(0));

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400, 250);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(App::new);
    }
}

package gui_geruest;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TextGroesseGUI extends JFrame {

    private JLabel label;
    private JButton plusButton;
    private JButton minusButton;
    private JButton beendenButton;
    private int schriftgroesse = 20;

    public TextGroesseGUI(String titel) {
        super(titel);
        setLayout(new FlowLayout());

        // Text über JOptionPane einlesen
        String text = JOptionPane.showInputDialog("Bitte geben Sie den Text ein:");
        if (text == null || text.isEmpty()) {
            text = "Kein Text angegeben";
        }

        // Label mit Text
        label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, schriftgroesse));

        // Schaltflächen
        plusButton = new JButton("Größe +");
        minusButton = new JButton("Größe -");
        beendenButton = new JButton("Beenden");

        // Adapterklasse für Aktionen
        ButtonAdapter listener = new ButtonAdapter();

        plusButton.addActionListener(listener);
        minusButton.addActionListener(listener);
        beendenButton.addActionListener(listener);

        // Komponenten hinzufügen
        add(label);
        add(plusButton);
        add(minusButton);
        add(beendenButton);

        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // 🔹 Innere Adapterklasse (statt anonymer Klassen)
    class ButtonAdapter implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Object quelle = e.getSource();

            if (quelle == plusButton) {
                schriftgroesse += 2;
                label.setFont(new Font("Arial", Font.PLAIN, schriftgroesse));
            } else if (quelle == minusButton) {
                if (schriftgroesse > 6) {
                    schriftgroesse -= 2;
                    label.setFont(new Font("Arial", Font.PLAIN, schriftgroesse));
                }
            } else if (quelle == beendenButton) {
                System.exit(0);
            }

            // Fenster neu packen, damit Größe angepasst wird
            pack();
        }
    }
}
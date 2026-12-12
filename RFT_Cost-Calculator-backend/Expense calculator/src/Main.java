import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Main {

    public static void main(String[] args) {
        JFrame ablak = new JFrame("Utazasi koltsegkalkulator");
        ablak.setSize(950, 650);
        ablak.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ablak.setLocationRelativeTo(null);

        JPanel foPanel = new JPanel(new BorderLayout(10, 10));
        foPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        foPanel.setBackground(new Color(245, 247, 250));

        JLabel cim = new JLabel("Utazasi koltsegkalkulator", JLabel.CENTER);
        cim.setFont(new Font("Arial", Font.BOLD, 24));
        cim.setForeground(new Color(35, 55, 80));
        foPanel.add(cim, BorderLayout.NORTH);

        JPanel adatPanel = new JPanel(new GridLayout(3, 4, 10, 12));
        adatPanel.setBorder(BorderFactory.createTitledBorder("Uj utazas adatai"));
        adatPanel.setBackground(Color.WHITE);

        adatPanel.add(new JLabel("Indulasi hely (varos):"));
        JTextField indulasiHely = new JTextField();
        adatPanel.add(indulasiHely);

        adatPanel.add(new JLabel("Erkezesi hely (varos):"));
        JTextField erkezesiHely = new JTextField();
        adatPanel.add(erkezesiHely);

        adatPanel.add(new JLabel("Datum (EEEE-HH-NN):"));
        JTextField datum = new JTextField();
        adatPanel.add(datum);

        adatPanel.add(new JLabel("Kozlekedesi mod:"));
        String[] modok = {"Auto", "Busz", "Vonat"};
        JComboBox<String> kozlekedes = new JComboBox<>(modok);
        adatPanel.add(kozlekedes);

        adatPanel.add(new JLabel("Tavolsag (km):"));
        JTextField tavolsag = new JTextField();
        adatPanel.add(tavolsag);

        adatPanel.add(new JLabel("Koltseg (Ft):"));
        JTextField koltseg = new JTextField();
        adatPanel.add(koltseg);

        JPanel felsoPanel = new JPanel(new BorderLayout(10, 10));
        felsoPanel.setBackground(new Color(245, 247, 250));
        felsoPanel.add(cim, BorderLayout.NORTH);
        felsoPanel.add(adatPanel, BorderLayout.CENTER);

        String[] oszlopok = {
                "Indulasi hely", "Erkezesi hely", "Datum",
                "Kozlekedes", "Tavolsag (km)", "Koltseg (Ft)"
        };

        DefaultTableModel modell = new DefaultTableModel(oszlopok, 0);
        for (String[] utazas : AdatKezelo.betoltesFajlbol()) {
            modell.addRow(utazas);
        }

        JTable tabla = new JTable(modell);
        tabla.setRowHeight(25);
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane gorgeto = new JScrollPane(tabla);
        gorgeto.setBorder(BorderFactory.createTitledBorder("Rogzitett utazasok"));

        JPanel alsoPanel = new JPanel(new BorderLayout());
        alsoPanel.setBackground(new Color(245, 247, 250));

        JButton hozzaadas = new JButton("Utazas rogzitese");
        JLabel osszesKoltseg = new JLabel("Osszes koltseg: - Ft");
        osszesKoltseg.setFont(new Font("Arial", Font.BOLD, 15));

        alsoPanel.add(hozzaadas, BorderLayout.WEST);
        alsoPanel.add(osszesKoltseg, BorderLayout.EAST);

        hozzaadas.addActionListener(e -> {
            String indulas = indulasiHely.getText();
            String erkezes = erkezesiHely.getText();
            String dat = datum.getText();
            String mod = kozlekedes.getSelectedItem().toString();
            String tav = tavolsag.getText();
            String kolts = koltseg.getText();

            modell.addRow(new Object[]{indulas, erkezes, dat, mod, tav, kolts});
            AdatKezelo.mentesFajlba(indulas, erkezes, dat, mod, tav, kolts);

            indulasiHely.setText("");
            erkezesiHely.setText("");
            datum.setText("");
            tavolsag.setText("");
            koltseg.setText("");
        });

        JPanel kozepPanel = new JPanel(new BorderLayout(10, 10));
        kozepPanel.setBackground(new Color(245, 247, 250));
        kozepPanel.add(felsoPanel, BorderLayout.NORTH);
        kozepPanel.add(gorgeto, BorderLayout.CENTER);

        foPanel.add(kozepPanel, BorderLayout.CENTER);
        foPanel.add(alsoPanel, BorderLayout.SOUTH);

        ablak.add(foPanel);
        ablak.setVisible(true);
    }
}
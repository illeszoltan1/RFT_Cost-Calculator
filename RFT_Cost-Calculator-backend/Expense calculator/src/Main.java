
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main {

    private static DefaultTableModel modell;
    private static JLabel osszesKoltseg;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::ablakLetrehozasa);
    }

    public static boolean isUresBemenet(String indulas, String erkezes, String datum, String tavolsag) {
        return indulas == null || indulas.trim().isEmpty()
                || erkezes == null || erkezes.trim().isEmpty()
                || datum == null || datum.trim().isEmpty()
                || tavolsag == null || tavolsag.trim().isEmpty();
    }

    public static double parseTavolsag(String tavolsagSzoveg) {
        return Double.parseDouble(tavolsagSzoveg.trim().replace(',', '.'));
    }

    private static void ablakLetrehozasa() {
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

        JPanel adatPanel = new JPanel(new GridLayout(3, 4, 10, 12));
        adatPanel.setBorder(BorderFactory.createTitledBorder("Uj utazas adatai"));
        adatPanel.setBackground(Color.WHITE);

        JTextField indulasiHely = new JTextField();
        JTextField erkezesiHely = new JTextField();
        JTextField datum = new JTextField();
        JComboBox<String> kozlekedes =
                new JComboBox<>(new String[]{"Auto", "Busz", "Vonat"});
        JTextField tavolsag = new JTextField();
        JTextField koltseg = new JTextField();

        koltseg.setEditable(false);
        koltseg.setToolTipText("A program automatikusan szamolja ki.");

        adatPanel.add(new JLabel("Indulasi hely (varos):"));
        adatPanel.add(indulasiHely);
        adatPanel.add(new JLabel("Erkezesi hely (varos):"));
        adatPanel.add(erkezesiHely);
        adatPanel.add(new JLabel("Datum (EEEE-HH-NN):"));
        adatPanel.add(datum);
        adatPanel.add(new JLabel("Kozlekedesi mod:"));
        adatPanel.add(kozlekedes);
        adatPanel.add(new JLabel("Tavolsag (km):"));
        adatPanel.add(tavolsag);
        adatPanel.add(new JLabel("Koltseg (Ft):"));
        adatPanel.add(koltseg);

        JPanel felsoPanel = new JPanel(new BorderLayout(10, 10));
        felsoPanel.setBackground(new Color(245, 247, 250));
        felsoPanel.add(cim, BorderLayout.NORTH);
        felsoPanel.add(adatPanel, BorderLayout.CENTER);

        String[] oszlopok = {
                "Indulasi hely", "Erkezesi hely", "Datum",
                "Kozlekedes", "Tavolsag (km)", "Koltseg (Ft)"
        };

        modell = new DefaultTableModel(oszlopok, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabla = new JTable(modell);
        tabla.setRowHeight(25);
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane gorgeto = new JScrollPane(tabla);
        gorgeto.setBorder(BorderFactory.createTitledBorder("Rogzitett utazasok"));

        JPanel alsoPanel = new JPanel(new BorderLayout());
        alsoPanel.setBackground(new Color(245, 247, 250));

        JPanel gombPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        gombPanel.setOpaque(false);

        JButton hozzaadas = new JButton("Utazas rogzitese es mentese");
        JButton betoltes = new JButton("Mentett adatok betoltese");

        gombPanel.add(hozzaadas);
        gombPanel.add(betoltes);

        osszesKoltseg = new JLabel("Osszes koltseg: 0 Ft");
        osszesKoltseg.setFont(new Font("Arial", Font.BOLD, 15));

        alsoPanel.add(gombPanel, BorderLayout.WEST);
        alsoPanel.add(osszesKoltseg, BorderLayout.EAST);

        hozzaadas.addActionListener(e -> {
            String indulas = indulasiHely.getText().trim();
            String erkezes = erkezesiHely.getText().trim();
            String datumErtek = datum.getText().trim();
            String mod = (String) kozlekedes.getSelectedItem();
            String tavolsagSzoveg = tavolsag.getText().trim();

            if (isUresBemenet(indulas, erkezes, datumErtek, tavolsagSzoveg)) {
                JOptionPane.showMessageDialog(
                        ablak,
                        "Kerlek, tolts ki minden kotelezo mezot!",
                        "Hibas adat",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            try {
                double km = parseTavolsag(tavolsagSzoveg);

                int szamitottKoltseg = KoltsegKalkulator.szamol(mod, km);
                koltseg.setText(String.valueOf(szamitottKoltseg));

                modell.addRow(new Object[]{
                        indulas, erkezes, datumErtek, mod, km, szamitottKoltseg
                });

                AdatKezelo.mentesFajlba(
                        indulas,
                        erkezes,
                        datumErtek,
                        mod,
                        String.valueOf(km),
                        String.valueOf(szamitottKoltseg)
                );

                osszesitoFrissitese();

                indulasiHely.setText("");
                erkezesiHely.setText("");
                datum.setText("");
                tavolsag.setText("");
                koltseg.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        ablak,
                        "A tavolsagot szammal add meg!",
                        "Hibas adat",
                        JOptionPane.ERROR_MESSAGE
                );
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                        ablak,
                        ex.getMessage(),
                        "Szamitasi hiba",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        betoltes.addActionListener(e -> {
            List<String[]> adatok = AdatKezelo.betoltesFajlbol();
            modell.setRowCount(0);

            for (String[] sor : adatok) {
                modell.addRow(new Object[]{
                        sor[0], sor[1], sor[2], sor[3], sor[4], sor[5]
                });
            }

            osszesitoFrissitese();

            JOptionPane.showMessageDialog(
                    ablak,
                    adatok.size() + " utazas betoltve."
            );
        });

        JPanel kozepPanel = new JPanel(new BorderLayout(10, 10));
        kozepPanel.setBackground(new Color(245, 247, 250));
        kozepPanel.add(felsoPanel, BorderLayout.NORTH);
        kozepPanel.add(gorgeto, BorderLayout.CENTER);

        foPanel.add(kozepPanel, BorderLayout.CENTER);
        foPanel.add(alsoPanel, BorderLayout.SOUTH);

        ablak.add(foPanel);
        ablak.setVisible(true);

        betoltes.doClick();
    }

    private static void osszesitoFrissitese() {
        List<Integer> ertekek = new ArrayList<>();

        for (int i = 0; i < modell.getRowCount(); i++) {
            Object ertek = modell.getValueAt(i, 5);
            ertekek.add(Integer.parseInt(ertek.toString()));
        }

        int[] koltsegek = ertekek.stream()
                .mapToInt(Integer::intValue)
                .toArray();

        int osszeg = KoltsegKalkulator.osszesit(koltsegek);

        osszesKoltseg.setText("Osszes koltseg: " + osszeg + " Ft");
    }
}

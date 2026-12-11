import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class AdatKezelo {
    private static final String FAJLNEV = "utazasok.csv";


    public static void mentesCSVbe(String indulas, String erkezes, String datum, String mod, String tavolsag, String koltseg) {
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(FAJLNEV, true), StandardCharsets.UTF_8))) {
            String sor = indulas + ";" + erkezes + ";" + datum + ";" + mod + ";" + tavolsag + ";" + koltseg;
            pw.println(sor);
        } catch (IOException e) {
            System.out.println("Hiba történt a fájlba íráskor: " + e.getMessage());
        }
    }


    public static List<String[]> beolvasCSVbol() {
        List<String[]> utazasok = new ArrayList<>();
        File fajl = new File(FAJLNEV);


        if (!fajl.exists()) {
            return utazasok;
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(fajl), StandardCharsets.UTF_8))) {
            String sor;
            while ((sor = br.readLine()) != null) {
                if (!sor.trim().isEmpty()) {
                    // Szétdaraboljuk a sort a pontosvesszők mentén
                    String[] adatok = sor.split(";");
                    if (adatok.length == 6) {
                        utazasok.add(adatok);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Hiba történt a fájl beolvasásakor: " + e.getMessage());
        }

        return utazasok;
    }
}
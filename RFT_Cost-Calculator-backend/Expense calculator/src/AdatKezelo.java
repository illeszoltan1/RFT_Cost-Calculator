import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class AdatKezelo {
    // A kimeneti fájl neve (a projekt gyökerében fog létrejönni)
    private static final String FAJLNEV = "utazasok.csv";

    // Ez a metódus kapja meg az adatokat a Main-ből, és fűzi hozzá a fájl végéhez
    public static void mentesCSVbe(String indulas, String erkezes, String datum, String mod, String tavolsag, String koltseg) {
        // A 'true' paraméter a FileWriter-ben biztosítja, hogy ne írjuk felül a fájlt, hanem a végéhez fűzzük (append)
        try (PrintWriter pw = new PrintWriter(new FileWriter(FAJLNEV, true))) {
            // Adatok összefűzése pontosvesszővel (CSV standard)
            String sor = indulas + ";" + erkezes + ";" + datum + ";" + mod + ";" + tavolsag + ";" + koltseg;
            pw.println(sor);
            System.out.println("Sikeres mentés: " + sor);
        } catch (IOException e) {
            System.out.println("Hiba történt a fájlba íráskor: " + e.getMessage());
        }
    }
}
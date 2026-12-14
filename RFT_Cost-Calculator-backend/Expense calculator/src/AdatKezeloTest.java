import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AdatKezeloTest {

    private static final String TESZT_FAJL = "teszt_utazasok.csv";

    @BeforeEach
    void setUp() {
        AdatKezelo.setFajlnev(TESZT_FAJL);
        File fajl = new File(TESZT_FAJL);
        if (fajl.exists()) {
            fajl.delete();
        }
    }

    @AfterEach
    void tearDown() {
        File fajl = new File(TESZT_FAJL);
        if (fajl.exists()) {
            fajl.delete();
        }
        AdatKezelo.setFajlnev("utazasok.csv");
    }

    @Test
    void testMentesFajlbaEsBetoltesFajlbol() {
        AdatKezelo.mentesFajlba("Nyíregyháza", "Hajdúszoboszló", "2026-11-10", "Auto", "70", "4500");
        AdatKezelo.mentesFajlba("Debrecen", "Budapest", "2026-11-12", "Vonat", "230", "5200");

        List<String[]> betoltott = AdatKezelo.betoltesFajlbol();

        assertEquals(2, betoltott.size(), "Pontosan 2 utazást kell visszatöltenie.");
        assertArrayEquals(new String[]{"Nyíregyháza", "Hajdúszoboszló", "2026-11-10", "Auto", "70", "4500"}, betoltott.get(0));
        assertArrayEquals(new String[]{"Debrecen", "Budapest", "2026-11-12", "Vonat", "230", "5200"}, betoltott.get(1));
    }

    @Test
    void testBetoltesNemLetezoFajlEseten() {
        List<String[]> betoltott = AdatKezelo.betoltesFajlbol();

        assertNotNull(betoltott, "A visszatérési érték nem lehet null.");
        assertTrue(betoltott.isEmpty(), "Nem létező fájl esetén üres listát kell visszaadnia.");
    }
}
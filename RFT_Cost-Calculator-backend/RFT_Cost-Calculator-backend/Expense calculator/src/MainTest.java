
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void uresBemenetEllenorzese() {
        assertTrue(Main.isUresBemenet("", "Debrecen", "2026-12-13", "30"));
    }

    @Test
    public void helyesBemenetEllenorzese() {
        assertFalse(Main.isUresBemenet("Nyíradony", "Debrecen", "2026-12-13", "30"));
    }

    @Test
    public void tavolsagAtalakitas() {
        assertEquals(30.5, Main.parseTavolsag("30,5"), 0.001);
    }
}

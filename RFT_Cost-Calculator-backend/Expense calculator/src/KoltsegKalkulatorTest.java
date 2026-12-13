
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class KoltsegKalkulatorTest {

    @Test
    public void buszKoltsegSzamitas() {
        int eredmeny = KoltsegKalkulator.szamol("Busz", 30);

        assertEquals(750, eredmeny);
    }

    @Test
    public void autoKoltsegSzamitas() {
        int eredmeny = KoltsegKalkulator.szamol("Auto", 100);

        assertEquals(4200, eredmeny);
    }

    @Test
    public void negativTavolsagHibatDob() {
        assertThrows(IllegalArgumentException.class,
                () -> KoltsegKalkulator.szamol("Busz", -10));
    }

    @Test
    public void koltsegekOsszesitese() {
        int eredmeny = KoltsegKalkulator.osszesit(
                new int[]{750, 1000, 500});

        assertEquals(2250, eredmeny);
    }
}


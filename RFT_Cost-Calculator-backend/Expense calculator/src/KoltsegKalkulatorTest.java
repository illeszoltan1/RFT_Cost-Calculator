import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KoltsegKalkulatorTest {

    @Test
    void autoKoltsegHelyesSzamitasa() {
        // Arrange
        String mod = "Auto";
        double km = 74.0;

        // Act
        int eredmeny = KoltsegKalkulator.szamol(mod, km);

        // Assert
        assertEquals(3108, eredmeny);
    }

    @Test
    void negativTavolsagEsetenHibatDob() {
        // Arrange
        String mod = "Auto";
        double km = -10.0;

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            KoltsegKalkulator.szamol(mod, km);
        });
    }

    @Test
    void koltsegekOsszesiteseHelyesenMukodik() {
        // Arrange
        int[] arak = {1000, 2500, 500};

        // Act
        int osszeg = KoltsegKalkulator.osszesit(arak);

        // Assert
        assertEquals(4000, osszeg);
    }

    @Test
    void negativKoltsegOsszesitesnelHibatDob() {
        // Arrange
        int[] arak = {1000, -500, 2000};

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            KoltsegKalkulator.osszesit(arak);
        });
    }
}

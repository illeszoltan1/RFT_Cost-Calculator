public class KoltsegKalkulator {

    private static final double fogyasztas = 7.0;
    private static final int benzinar = 600;
    private static final int buszAr = 25;
    private static final int vonatAr = 20;

    public static int szamol(String mod, double km) {
        if (km < 0) {
            throw new IllegalArgumentException("A tavolsag nem lehet negativ!");
        }
        if (mod == null) {
            throw new IllegalArgumentException("A kozlekedesi mod nem lehet ures!");
        }

        double ar = 0;
        if (mod.equals("Auto")) {
            ar = (km / 100.0) * fogyasztas * benzinar;
        } else if (mod.equals("Busz")) {
            ar = km * buszAr;
        } else if (mod.equals("Vonat")) {
            ar = km * vonatAr;
        } else {
            throw new IllegalArgumentException("Ismeretlen kozlekedesi mod: " + mod);
        }

        return (int) Math.round(ar);
    }

    public static int osszesit(int[] koltsegek) {
        if (koltsegek == null) {
            return 0;
        }
        int osszeg = 0;
        for (int k : koltsegek) {
            if (k < 0) {
                throw new IllegalArgumentException("A koltseg nem lehet negativ!");
            }
            osszeg += k;
        }
        return osszeg;
    }
}
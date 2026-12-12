# Interfész-szerződés (Modulok közötti kapcsolatok)

Ez a dokumentum rögzíti az **RFT_Cost-Calculator** három fő osztálya (`Main`, `KoltsegKalkulator`, `AdatKezelo`) közötti metódusaláírásokat, bemeneti paramétereket és visszatérési értékeket.

| Osztály | Metódus aláírása | Bemeneti paraméterek | Visszatérési érték | Felelősség / Leírás |
| :--- | :--- | :--- | :--- | :--- |
| `AdatKezelo` | `mentesFajlba(String indulas, String erkezes, String datum, String mod, String tavolsag, String koltseg)` | `indulas`: indulási város<br>`erkezes`: érkezési város<br>`datum`: utazás dátuma<br>`mod`: közlekedési mód<br>`tavolsag`: távolság (km)<br>`koltseg`: számított költség (Ft) | `void` | Egyetlen új utazási rekord hozzáfűzése az `utazasok.csv` fájl végéhez pontosvesszővel elválasztva, UTF-8 kódolással. |
| `AdatKezelo` | `betoltesFajlbol()` | *Nincs bemeneti paraméter* | `List<String[]>` | Beolvassa az `utazasok.csv` tartalmát, és 6 elemű `String` tömbök listájaként adja vissza. Ha a fájl még nem létezik, üres listát ad vissza. |
| `AdatKezelo` | `setFajlnev(String ujFajlnev)` | `ujFajlnev`: célfájl elérési útja/neve | `void` | Átállítja a használt CSV fájl nevét (elsősorban unit teszteléshez, alapértelmezetten `"utazasok.csv"`). |
| `KoltsegKalkulator` | `szamol(String mod, double km)` | `mod`: közlekedési mód (`"Auto"`, `"Busz"`, `"Vonat"`)<br>`km`: megtett távolság | `int` (vagy `double`) | A megadott közlekedési mód és távolság alapján kiszámítja az adott utazás költségét Forintban. |
| `KoltsegKalkulator` | `osszesit(int[] koltsegek)` | `koltsegek`: az egyes utazások költségeit tartalmazó tömb | `int` | Összeadja a tömbben található utazási költségeket, és visszaadja a teljes végösszeget. |
| `Main` | `main(String[] args)` | `args`: parancssori argumentumok | `void` | Elindítja a Swing grafikus felületet, betölti a meglévő adatokat az `AdatKezelo` segítségével, és kezeli a felhasználói eseményeket. |[Expense calculator](../RFT_Cost-Calculator-backend/Expense%20calculator)
# Üzleti szabályok (Business Rules)

Az alábbi szabályok határozzák meg az **RFT_Cost-Calculator** utazási költségkalkulátor működését és adatkezelési elveit:

1. **Támogatott közlekedési módok (USZ-01):** A rendszer kizárólag három előre definiált közlekedési módot támogat: `Auto`, `Busz` és `Vonat`.
2. **Dátumformátum (USZ-02):** Minden rögzített utazás dátumát egységesen `ÉÉÉÉ-HH-NN` (pl. `2026-11-10`) formátumban kell kezelni.
3. **Költségszámítási elv (USZ-03):** Az utazás költsége a megtett távolság (`km`) és a választott közlekedési módhoz tartozó egységár vagy fogyasztási paraméter szorzatából adódik, mindig egész Forintra kerekítve.
4. **Adatperzisztencia és formátum (USZ-04):** A rögzített utazásokat a program az `utazasok.csv` fájlban tárolja, pontosvesszővel (`;`) elválasztott formátumban, **UTF-8** karakterkódolással a magyar ékezetes karakterek megőrzése érdekében.
5. **Első indítás és hibatűrés (USZ-05):** Amennyiben az `utazasok.csv` fájl még nem létezik a program indításakor, az alkalmazás nem dob hibát, hanem üres listával indul, és az első utazás rögzítésekor automatikusan létrehozza a fájlt.
6. **Adatintegritás beolvasáskor (USZ-06):** A CSV fájlból történő visszatöltéskor a rendszer kizárólag a pontosan 6 adatmezőt (indulás, érkezés, dátum, közlekedési mód, távolság, költség) tartalmazó sorokat dolgozza fel.
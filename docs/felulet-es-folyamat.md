# Felületi működés és folyamat

## A program célja

Az Utazási költségkalkulátor egy Java Swing alapú asztali alkalmazás, amellyel az utazások adatai rögzíthetők, a közlekedési mód alapján kiszámítható az utazás költsége, majd az adatok CSV-fájlba menthetők és később visszatölthetők.

## A grafikus felület részei

A főablak címe: **Utazási költségkalkulátor**. A felület fő részei:

- **Új utazás adatai:** az indulási hely, az érkezési hely, a dátum és a távolság megadására szolgáló mezők, valamint a közlekedési mód kiválasztása.
- **Költség (Ft):** csak olvasható mező; a program a számítás eredményét jeleníti meg benne.
- **Rögzített utazások:** táblázat, amely az indulási helyet, az érkezési helyet, a dátumot, a közlekedést, a távolságot és a költséget mutatja. A táblázat cellái nem szerkeszthetők.
- **Utazás rögzítése és mentése:** ellenőrzi a kötelező mezőket, kiszámítja a költséget, hozzáadja az utazást a táblázathoz, majd CSV-fájlba menti.
- **Mentett adatok betöltése:** beolvassa a korábban elmentett utazásokat a CSV-fájlból, és megjeleníti őket a táblázatban.
- **Összes költség:** a táblázatban szereplő utazások költségeinek összege.

## Az utazás rögzítésének folyamata

1. A felhasználó megadja az indulási és érkezési helyet, a dátumot és a távolságot.
2. Kiválasztja a közlekedési módot: Autó, Busz vagy Vonat.
3. A felhasználó megnyomja az **Utazás rögzítése és mentése** gombot.
4. A program ellenőrzi, hogy a kötelező mezők ki vannak-e töltve. Hiányos adatok esetén hibaüzenetet jelenít meg.
5. A távolságot számmá alakítja. Ha az érték nem szám, a program hibaüzenetet jelenít meg. A negatív távolságot a költségkalkulátor elutasítja.
6. Érvényes adatok esetén a program kiszámítja a költséget, megjeleníti azt, majd új sort ad a táblázathoz.
7. Az utazás adatai a `utazasok.csv` fájl végére kerülnek.
8. Frissül az összes költség értéke, a beviteli mezők pedig kiürülnek.

## Költségszámítás

A számítás a `KoltsegKalkulator` osztály `szamol` metódusában történik. A programban használt értékek:

- **Autó:** 7 liter / 100 km fogyasztás és 600 Ft/liter benzinár.
- **Busz:** 25 Ft/km.
- **Vonat:** 20 Ft/km.

A számított összeget a program egész forintra kerekíti. Negatív távolság vagy ismeretlen közlekedési mód esetén `IllegalArgumentException` kivételt dob.

Az összesítés a `KoltsegKalkulator.osszesit` metódusával történik. A metódus összeadja a megadott költségeket; negatív költség esetén hibát jelez.

## Adatok mentése és betöltése

Az adatkezelést az `AdatKezelo` osztály végzi. A program az adatokat UTF-8 kódolású `utazasok.csv` fájlba menti. Egy utazás egy sort foglal el, a hat mezőt pontosvessző választja el:

`indulási hely;érkezési hely;dátum;közlekedési mód;távolság;költség`

A mentés a fájl végére fűzi az új sort. Betöltéskor a program a hat mezőt tartalmazó, nem üres sorokat olvassa be. Ha a CSV-fájl még nem létezik, a betöltés üres listát ad vissza.

## Hibaüzenetek és korlátozások

- Hiányzó kötelező adat esetén a program figyelmeztető ablakot jelenít meg.
- Nem numerikus távolság esetén a program jelzi, hogy a távolságot számmal kell megadni.
- Negatív távolság vagy hibás közlekedési mód esetén a számítási hiba jelenik meg.
- A CSV-fájl írási és olvasási hibáit az adatkezelő osztály jelenleg a konzolra írja ki.
- A dátummező jelenlegi megvalósítása kötelező kitöltést ellenőriz, de külön dátumformátum-ellenőrzést nem végez.

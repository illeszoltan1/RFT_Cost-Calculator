# Utazási költségkalkulátor

Java Swing alapú asztali alkalmazás utazások költségének kiszámítására, rögzítésére és CSV-fájlban történő tárolására.

## Követelmények

- Java Development Kit (JDK) 8 vagy újabb.
- IntelliJ IDEA vagy más Java-fejlesztőkörnyezet.
- A JUnit 5 könyvtár a tesztek futtatásához.

A projekt jelenlegi változata nem tartalmaz Maven- vagy Gradle-konfigurációt; a forrásfájlok közvetlenül megnyithatók IntelliJ IDEA-ban.

## Projekt felépítése

A Java-források az `Expense calculator/src` mappában találhatók:

- `Main.java` – a Swing grafikus felület és az eseménykezelés.
- `KoltsegKalkulator.java` – az utazási költségek kiszámítása és összesítése.
- `AdatKezelo.java` – CSV-adatok mentése és betöltése.
- `KoltsegKalkulatorTest.java` – JUnit 5 egységtesztek.

## Futtatás IntelliJ IDEA-ban

1. Csomagold ki a projektet egy tetszőleges mappába.
2. Indítsd el az IntelliJ IDEA-t, majd válaszd az **Open** lehetőséget.
3. Nyisd meg a `RFT_Cost-Calculator-backend-integralt` projektmappát.
4. Ellenőrizd, hogy a projekt egy JDK-t használ (8-as vagy újabb verziót).
5. A projektfában nyisd meg az `Expense calculator/src/Main.java` fájlt.
6. Kattints a `main` metódus melletti zöld indítás ikonra, majd válaszd a **Run 'Main.main()'** lehetőséget.
7. Megnyílik az Utazási költségkalkulátor ablaka. Induláskor a program megpróbálja betölteni a korábban mentett utazásokat.

## Használat

1. Add meg az indulási helyet és az érkezési helyet.
2. Add meg a dátumot és a távolságot kilométerben.
3. Válaszd ki a közlekedési módot (Autó, Busz vagy Vonat).
4. Kattints az **Utazás rögzítése és mentése** gombra.
5. A program kiszámítja a költséget, megjeleníti az utazást a táblázatban, és hozzáfűzi az adatokat a CSV-fájlhoz.
6. A **Mentett adatok betöltése** gombbal újra beolvashatók a mentett utazások.

## Költségszámítási szabályok

- Autó: 7 liter / 100 km fogyasztás, 600 Ft/liter benzinár.
- Busz: 25 Ft/km.
- Vonat: 20 Ft/km.

A program a kiszámított költséget egész forintra kerekíti.

## Adattárolás

A program az utazásokat az `utazasok.csv` nevű, UTF-8 kódolású fájlban tárolja. A fájl hat, pontosvesszővel elválasztott mezőt tartalmaz soronként: indulási hely, érkezési hely, dátum, közlekedési mód, távolság és költség.

A fájl relatív elérési úton nyílik meg, ezért a létrehozásának helye a program indításakor beállított munkakönyvtártól függ. Gondoskodj róla, hogy a programnak legyen írási jogosultsága ebben a mappában.

## JUnit 5 tesztek futtatása

1. Ellenőrizd, hogy a JUnit 5 (JUnit Jupiter) könyvtár elérhető a projekt tesztosztályának osztályútvonalán.
2. Nyisd meg az `Expense calculator/src/KoltsegKalkulatorTest.java` fájlt.
3. Kattints az osztály vagy valamelyik `@Test` metódus melletti zöld indítás ikonra.
4. Válaszd a **Run 'KoltsegKalkulatorTest'** lehetőséget.
5. A tesztfuttató ablakban ellenőrizd, hogy minden teszt sikeresen lefutott-e.

A tesztosztály négy esetet vizsgál: buszköltség számítása, autóköltség számítása, negatív távolság elutasítása és költségek összesítése.

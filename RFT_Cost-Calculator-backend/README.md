Utazási költségkalkulátor

Java Swing alapú asztali alkalmazás utazások költségének kiszámítására, rögzítésére és CSV-fájlban történő tárolására.
Követelmények

    Java Development Kit (JDK) 8 vagy újabb.
    IntelliJ IDEA vagy más Java-fejlesztőkörnyezet.
    A JUnit 5 könyvtár a tesztek futtatásához.

A projekt jelenlegi változata nem tartalmaz Maven- vagy Gradle-konfigurációt; a forrásfájlok közvetlenül megnyithatók IntelliJ IDEA-ban.
Projekt felépítése

A Java-források az RFT_Cost-Calculator-backend/Expense calculator/src/ mappában találhatók:

    Main.java – a Swing grafikus felület és az eseménykezelés.
    KoltsegKalkulator.java – az utazási költségek kiszámítása és összesítése.
    AdatKezelo.java – CSV-adatok mentése és betöltése.
    KoltsegKalkulatorTest.java – JUnit 5 egységtesztek.

Futtatás IntelliJ IDEA-ban

    Csomagold ki a projektet egy tetszőleges mappába.
    Indítsd el az IntelliJ IDEA-t, majd válaszd az Open lehetőséget.
    Nyisd meg az RFT_Cost-Calculator-backend projektmappát.
    Ellenőrizd, hogy a projekt egy JDK-t használ (8-as vagy újabb verziót).
    A projektfában nyisd meg az RFT_Cost-Calculator-backend/Expense calculator/src/Main.java fájlt.
    Kattints a main metódus melletti zöld indítás ikonra, majd válaszd a Run 'Main.main()' lehetőséget.
    Megnyílik az Utazási költségkalkulátor ablaka. Induláskor a program megpróbálja betölteni a korábban mentett utazásokat.

Használat

    Add meg az indulási helyet és az érkezési helyet.
    Add meg a dátumot és a távolságot kilométerben.
    Válaszd ki a közlekedési módot (Autó, Busz vagy Vonat).
    Kattints az Utazás rögzítése és mentése gombra.
    A program kiszámítja a költséget, megjeleníti az utazást a táblázatban, és hozzáfűzi az adatokat a CSV-fájlhoz.
    A Mentett adatok betöltése gombbal újra beolvashatók a mentett utazások.

Költségszámítási szabályok

    Autó: 7 liter / 100 km fogyasztás, 600 Ft/liter benzinár.
    Busz: 25 Ft/km.
    Vonat: 20 Ft/km.

A program a kiszámított költséget egész forintra kerekíti.
Adattárolás

A program az utazásokat az utazasok.csv nevű, UTF-8 kódolású fájlban tárolja. A fájl hat, pontosvesszővel elválasztott mezőt tartalmaz soronként: indulási hely, érkezési hely, dátum, közlekedési mód, távolság és költség.

A fájl relatív elérési úton nyílik meg, ezért a létrehozásának helye a program indításakor beállított munkakönyvtártól függ. Gondoskodj róla, hogy a programnak legyen írási jogosultsága ebben a mappában.
JUnit 5 tesztek futtatása

    Ellenőrizd, hogy a JUnit 5 (JUnit Jupiter) könyvtár elérhető a projekt tesztosztályának osztályútvonalán.
    Nyisd meg az Expense calculator/src/KoltsegKalkulatorTest.java fájlt.
    Kattints az osztály vagy valamelyik @Test metódus melletti zöld indítás ikonra.
    Válaszd a Run 'KoltsegKalkulatorTest' lehetőséget.
    A tesztfuttató ablakban ellenőrizd, hogy minden teszt sikeresen lefutott-e.

A tesztosztály négy esetet vizsgál: buszköltség számítása, autóköltség számítása, negatív távolság elutasítása és költségek összesítése.

# Utazási költségkalkulátor

Java Swing alapú asztali alkalmazás utazások költségének kiszámítására, rögzítésére és CSV-fájlban történő tárolására.

## Követelmények

- Java Development Kit (JDK) 21.
- IntelliJ IDEA vagy más Java-fejlesztőkörnyezet.
- JUnit 5 könyvtár a tesztek futtatásához.

A projekt jelenlegi változata nem tartalmaz Maven- vagy Gradle-konfigurációt; a forrásfájlok közvetlenül megnyithatók IntelliJ IDEA-ban.

## Projekt felépítése

A Java-források az `RFT_Cost-Calculator-backend/Expense calculator/src/` mappában találhatók:

- `Main.java` – a Swing grafikus felület és az eseménykezelés.
- `KoltsegKalkulator.java` – az utazási költségek kiszámítása és összesítése.
- `AdatKezelo.java` – CSV-adatok mentése és betöltése.
- `KoltsegKalkulatorTest.java` – a költségkalkulátor egységtesztjei.
- `MainTest.java` – a grafikus felülethez kapcsolódó segédmetódusok tesztjei.
- `AdatKezeloTest.java` - a CSV fájlkezelés egységtesztjei.

## Futtatás IntelliJ IDEA-ban

1. Csomagold ki a projektet egy tetszőleges mappába.
2. Indítsd el az IntelliJ IDEA-t, majd válaszd az Open lehetőséget.
3. Nyisd meg az `RFT_Cost-Calculator-backend` projektmappát.
4. Ellenőrizd, hogy a projekt JDK 21-et használ.
5. A projektfában nyisd meg az `RFT_Cost-Calculator-backend/Expense calculator/src/Main.java` fájlt.
6. Kattints a `main` metódus melletti zöld indítás ikonra, majd válaszd a Run lehetőséget.
7. Megnyílik az Utazási költségkalkulátor ablaka. Induláskor a program megpróbálja betölteni a korábban mentett utazásokat.

## Használat

1. Add meg az indulási helyet és az érkezési helyet.
2. Add meg a dátumot és a távolságot kilométerben.
3. Válaszd ki a közlekedési módot (Autó, Busz vagy Vonat).
4. Kattints az Utazás rögzítése és mentése gombra.
5. A program kiszámítja a költséget, megjeleníti az utazást a táblázatban, és hozzáfűzi az adatokat a CSV-fájlhoz.
6. A Mentett adatok betöltése gombbal újra beolvashatók a mentett utazások.

## Költségszámítási szabályok

- Autó: 7 liter / 100 km fogyasztás, 600 Ft/liter benzinár.
- Busz: 25 Ft/km.
- Vonat: 20 Ft/km.

A program a kiszámított költséget egész forintra kerekíti.

## Adattárolás

A program az `utazasok.csv` nevű, UTF-8 kódolású fájlban tárolja az utazásokat. A fájl hat, pontosvesszővel elválasztott mezőt tartalmaz soronként: indulási hely, érkezési hely, dátum, közlekedési mód, távolság és költség.

A fájl relatív elérési úton nyílik meg, ezért a létrehozásának helye a program indításakor beállított munkakönyvtártól függ. Gondoskodj róla, hogy a programnak legyen írási jogosultsága ebben a mappában.

## JUnit 5 tesztek futtatása

Ellenőrizd, hogy a JUnit 5 (JUnit Jupiter) könyvtár elérhető a projekt tesztosztályainak osztályútvonalán.

A tesztek futtatása:

1. Nyisd meg az `Expense calculator/src` mappában található tesztosztályt.
2. Kattints az osztály vagy valamelyik `@Test` metódus melletti zöld indítás ikonra.
3. Válaszd a Run lehetőséget.
4. A tesztfuttató ablakban ellenőrizd, hogy minden teszt sikeresen lefutott-e.

A projekt három tesztosztályt tartalmaz:

**KoltsegKalkulatorTest.java - 4 teszteset:**
* Autóköltség helyes számítása.
* Negatív távolság elutasítása.
* Költségek helyes összesítése.
* Negatív költség elutasítása összesítésnél.

**MainTest.java - 3 teszteset:**
* Üres bemenet ellenőrzése.
* Helyes bemenet ellenőrzése.
* Távolság átalakítása.

**AdatKezeloTest.java - 2 teszteset:**
* Utazások mentése CSV fájlba és visszatöltése.
* Üres lista visszaadása nem létező fájl esetén.

Összesen 9 JUnit 5 teszteset ellenőrzi a program működését.

## Opcionális adatbázis-környezet (Docker Compose)

A gyökérkönyvtárban található `compose.yaml` segítségével MySQL 8.4 adatbázis és phpMyAdmin felület is indítható:

1. Környezeti változók másolása: `cp .env.example .env`
2. Konfiguráció ellenőrzése: `docker compose config`
3. Konténerek indítása: `docker compose up -d`
4. Leállítás: `docker compose down`

## Dokumentáció és tervezési anyagok (`docs/`)

* **Követelmények és csapatszabályok:** `docs/requirements.md`, `docs/team-working-agreement.md`
* **Architektúra és ADR:** `docs/architecture/adr/0001-java-architektura-es-csv-tarolas.md`
* **Diagramok (`.drawio` és `.png`):** Use Case, Class, Sequence, ERD (`docs/architecture/`), valamint User Flow és Wireframe (`docs/`)
* **Tervezési leírások:** `docs/uzleti-szabalyok.md`, `docs/interfesz-szerzodes.md`, `docs/felulet-es-folyamat.md`

## Csapattagok és feladatmegosztás

* **Illés Zoltán (`illeszoltan1`):** Swing grafikus felület (`Main.java`), felületi tesztek (`MainTest.java`), User Flow és Wireframe diagramok, felületi leírás.
* **Bíró Krisztina (`Krisztina4`):** CSV fájlkezelés (`AdatKezelo.java`), fájlkezelési tesztek (`AdatKezeloTest.java`), Use Case és ERD diagramok, üzleti szabályok és interfész-szerződés.
* **Rózsa István (`rozsai1`):** Költségszámítási logika (`KoltsegKalkulator.java`), számítási tesztek (`KoltsegKalkulatorTest.java`), Docker Compose konfiguráció, ADR, Class és Sequence diagramok.

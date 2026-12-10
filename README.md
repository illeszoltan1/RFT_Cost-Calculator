# RFT Utazási Költségkalkulátor

## A projekt célja
Ez az alkalmazás a Rendszerfejlesztés technológiája kurzus 3 fős csapatprojektje. Célja, hogy egy egyszerű konzolos felületen keresztül nyilvántartsa az egyetemi bejárás (Hajdúszoboszló, Hajdúnánás, Nyíradony -> Nyíregyháza) utazási adatait.

## Célközönség és funkciók
A programot a csapattagok (Zoli, Krisztina, Pisti) használják a napi egyetemi utazásaik rögzítésére. Az alkalmazás a beépített fix paraméterek (távolság, járművek átlagfogyasztása, buszjegy ára) alapján automatikusan összesíti és táblázatos formában megjeleníti az utazási költségeket.

## Jelenlegi állapot
1. hét: Projekt inicializálása, kezdeti backlog és csapatszabályok rögzítése.

## Futtatás és fejlesztői környezet

### 1. Adatbázis környezet indítása (Docker Compose)
A helyi környezeti változók beállításához másold le a sablonfájlt `.env` néven, majd indítsd el a konténereket:

```bash
cp .env.example .env
docker compose up -d
```

* **phpMyAdmin webes felület:** `http://localhost:8081`
* **Leállítás:** `docker compose down`

### 2. Egységtesztek (Unit tesztek) futtatása
A számítási logika (`KoltsegKalkulator`) JUnit 5 alapú egységtesztjei a `KoltsegKalkulatorTest.java` osztályban találhatók. IntelliJ IDEA környezetben az osztály neve melletti zöld futtatás (**Run**) ikonnal indíthatók.

### 3. Tervezési dokumentáció
Az architektúra döntési rekord (ADR) és az UML diagramok (`.drawio` és `.png` formátumban) a `docs/architecture/` mappában érhetők el.

# 0001. Java asztali (Swing) rétegzett architektúra és CSV-alapú adattárolás

* **Státusz:** Accepted
* **Dátum:** 2026-12-10
* **Döntéshozók:** Illés Zoltán, Bíró Krisztina, Rózsa István

## Kontextus

A Rendszerfejlesztés technológiája kurzus keretében egy 3 fős csapatban fejlesztjük az **Utazási Költségkalkulátor (`RFT_Cost-Calculator`)** alkalmazást, amellyel a csapattagok a napi egyetemi bejárási (pl. Hajdúszoboszló–Nyíregyháza) utazásaikat és azok költségeit tudják rögzíteni és összesíteni. Olyan architektúrára van szükségünk, amely:
* könnyen felosztható 3 külön modulra (felület, költségszámítás, fájlkezelés), így párhuzamosan tudunk fejleszteni,
* külső szerver vagy bonyolult adatbázis-telepítés nélkül, azonnal futtatható bármelyik csapattag és az oktató gépén is,
* tiszta, egységtesztekkel (JUnit 5) egyszerűen ellenőrizhető üzleti logikát biztosít.

## Mérlegelt alternatívák

1. **Webes alkalmazás (Spring Boot + React/HTML + MySQL):**
    * *Előny:* Modern, böngészőből elérhető felület, többfelhasználós működés.
    * *Hátrány:* A csapat méretéhez és a rendelkezésre álló időkerethez képest túl nagy konfigurációs és telepítési többletmunkát igényel.
2. **Java asztali alkalmazás (Swing GUI) + relációs adatbázis (SQLite / MySQL):**
    * *Előny:* Strukturált SQL lekérdezések és relációs integritás.
    * *Hátrány:* Külső JDBC driverek és adatbázis-kapcsolat kezelése bonyolítja a helyi futtatást (bár Docker Compose segítségével opcionálisan előkészítettük).
3. **Java asztali alkalmazás (Swing GUI) + rétegzett felépítés és helyi CSV fájltárolás:**
    * *Előny:* Nulla külső függőség a futtatáshoz, az adatok emberi szemmel és Excelben is olvashatók, a számítási logika (`KoltsegKalkulator`) pedig teljesen leválasztható a felületről és a fájlkezelésről.
    * *Hátrány:* Egyszerre csak egy felhasználó tudja biztonságosan írni a helyi fájlt.

## Döntés

A **3. alternatívát** választjuk: az alkalmazást **Java nyelven, Swing grafikus felülettel** valósítjuk meg, három jól elkülönített felelősségi körre bontva:
* **Megjelenítési réteg (`Main`):** Swing alapú űrlap és táblázat az adatok bevitelére és megjelenítésére.
* **Üzleti logika (`KoltsegKalkulator`):** Független domain osztály a közlekedési módok szerinti költségszámításra, bemeneti validációra és összesítésre.
* **Adatmegőrzési réteg (`file-io` / CSV):** Az utazási rekordok tartós mentése és visszatöltése pontosvesszővel/vesszővel tagolt CSV állományba.

## Következmények

### Pozitív következmények
* **Egyszerű hordozhatóság és futtathatóság:** A program bármilyen szabványos Java futtatókörnyezettel (JDK/JRE) azonnal elindítható külső adatbázis-szerver nélkül.
* **Jó tesztelhetőség és párhuzamos munka:** A számítási logika (`KoltsegKalkulator`) független a grafikus felülettől és a fájlkezeléstől, így külön Git branchen fejleszthető és JUnit 5 unit tesztekkel gyorsan ellenőrizhető.

### Negatív következmények
* **Korlátozott párhuzamos hozzáférés:** A helyi CSV fájl nem támogatja több felhasználó egyidejű írását vagy a tranzakciókezelést (adatbázis-szintű zárolás hiánya).
* **Kézi adatintegritás-ellenőrzés:** Mivel nincs mögötte relációs adatbázis-motor, a formátum- és tartalmi kényszereket (pl. negatív távolság tiltása) teljes egészében az alkalmazáskódban kell kikényszeríteni.
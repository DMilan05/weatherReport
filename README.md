🌦 Weather Dashboard – Projekt Dokumentáció
1. Projekt célja
A Weather Dashboard egy egyszerű, de jól felépített Spring Boot alkalmazás, amely az OpenWeather API segítségével aktuális időjárási adatokat kér le, majd elmenti azokat egy H2 memóriában futó adatbázisba.
A cél az volt, hogy egy könnyen kezelhető, böngészőből használható felület készüljön, ahol különböző városok időjárása gyorsan lekérdezhető és megjeleníthető.
________________________________________
2. Technológiák és eszközök
Technológia / Eszköz	Szerepe
Java 21	A backend alapnyelve
Spring Boot	A keretrendszer az alkalmazás szerkezetéhez
Spring MVC	A vezérlőréteg és a nézetkezelés
Spring Data JPA	Az adatkezelés és ORM megvalósítása
H2 Database	Memóriában futó adatbázis fejlesztési célra
Thymeleaf	A HTML sablonmotor a frontendhez
Bootstrap 5	Reszponzív megjelenés és egyszerű formázás
OpenWeather API	Külső időjárásadat-szolgáltató
RestTemplate	HTTP-kérések küldése az API felé
________________________________________
3. Projekt felépítése
📁 Csomagszerkezet
org.example
 ├── App.java
 ├── controller
 │    └── WeatherController.java
 ├── entity
 │    └── WeatherData.java
 ├── repository
 │    └── WeatherRepository.java
 └── service
      └── WeatherService.java
________________________________________
4. Főbb osztályok és funkciók
🔹 WeatherController
A kontroller felelős a webes kérések kezeléséért:
•	GET /weather/ – megjeleníti az összes eddig lekért időjárási adatot.
•	GET /weather/refresh – egy város nevét paraméterként megkapva új adatokat kér le az API-ból, majd elmenti azokat az adatbázisba.
A frissítés után az oldal automatikusan visszairányít a főoldalra.
________________________________________
🔹 WeatherService
A logikai réteg, ami az adatlekérést és mentést kezeli.
•	A fetchWeather(String city) metódus meghívja az OpenWeather API-t, majd a válaszból kinyeri:
o	hőmérsékletet (temp),
o	páratartalmat (humidity),
o	szélsebességet (windSpeed).
•	Az adatokat WeatherData objektumba csomagolja, majd elmenti az adatbázisba.
•	A getAllWeatherData() metódus az összes korábbi lekért adatot visszaadja listaként.
Hiba esetén a konzolra kiír egy egyszerű figyelmeztetést, de az alkalmazás nem áll le.
________________________________________
🔹 WeatherData (Entity)
Egy JPA entitás, amely az adatbázisban tárolt időjárási adatokat írja le:
Mező	Típus	Leírás
id	Long	Automatikusan generált azonosító
city	String	Város neve
temperature	double	Hőmérséklet Celsiusban
humidity	double	Páratartalom százalékban
windSpeed	double	Szélsebesség m/s-ban
timestamp	LocalDateTime	Mentés ideje
________________________________________
🔹 WeatherRepository
Egyszerű JpaRepository, ami az entitások mentését és lekérdezését kezeli.
Nincs szükség külön lekérdezések írására, mert a Spring Data automatikusan biztosítja az alap CRUD műveleteket.
________________________________________
5. Frontend – index.html
A felhasználói felület Thymeleaf sablonnal készült, amely Bootstrap segítségével formázott.
A főoldalon:
•	Egy keresőmező van, ahová be lehet írni a város nevét.
•	A Fetch gomb megnyomására az adott város friss időjárása lekérésre kerül.
•	Az eredmények egy táblázatban jelennek meg, az alábbi oszlopokkal:
o	Város
o	Hőmérséklet (°C)
o	Páratartalom (%)
o	Szélsebesség (m/s)
o	Lekérdezés ideje
________________________________________
6. Konfiguráció – application.properties
spring.datasource.url=jdbc:h2:mem:weatherdb
spring.datasource.username=Milan
spring.datasource.password=${DB_PASSWORD:FelneTord!}
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
server.port=8080

weather.api.key=12922b5a1bd40508b8c992d3be97b9cb
A H2 adatbázis a memóriában fut, így minden indításkor tiszta állapotból indul.
A weather.api.key mező tartalmazza az OpenWeather API kulcsot.
A H2 konzol a http://localhost:8080/h2-console címen érhető el.
________________________________________
7. Használat
1.	Projekt futtatása:
2.	mvn spring-boot:run
3.	Böngészőben megnyitás:
4.	http://localhost:8080/weather/
5.	Új város lekérdezése:
o	Írd be a város nevét (pl. Budapest), majd kattints a Fetch gombra.
o	Az új adat automatikusan bekerül a táblázatba és az adatbázisba.
________________________________________
8. Összegzés
A Weather Dashboard egy könnyen érthető, kompakt Spring Boot projekt, amely jó alapot ad REST hívások, adatbázis-kezelés és frontend-integráció gyakorlására.
A kód tiszta, jól tagolt, és követi a réteges architektúra elveit.
A fejlesztés során külön hangsúlyt kapott az átláthatóság és az egyszerűség, így oktatási és gyakorlati célokra egyaránt alkalmas.


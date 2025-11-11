# Egy hivatalos Java 17 (vagy amilyet használsz) alap képfájlt használunk
FROM eclipse-temurin:21-jdk

# Létrehozunk egy mappát a konténeren belül az appnak
WORKDIR /app

# Másold be a lefordított .jar fájlodat a konténerbe
# (Cseréld le a 'tavo-appod.jar'-t a te fájlod nevére!)
COPY target/*.jar app.jar

# Ez az a port, amin a Spring Boot appod fut (alapból 8080)
EXPOSE 8080

# Ez a parancs fog elindulni a konténer indításakor
ENTRYPOINT ["java", "-jar", "app.jar"]
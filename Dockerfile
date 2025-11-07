# Étape 1 : construire l'application avec Maven
FROM maven:3.9.4-eclipse-temurin-17 AS build
WORKDIR /app

# Copier les fichiers pom et sources
COPY pom.xml .
COPY application/ ./application/

# Construire le jar sans les tests pour gagner du temps
RUN mvn -f pom.xml clean package -DskipTests

# Étape 2 : image finale pour exécution
FROM eclipse-temurin:17-jdk
WORKDIR /app

# Copier le jar construit depuis l'étape build
COPY --from=build /app/application/target/*.jar app.jar

# Exposer le port utilisé par Spring Boot
EXPOSE 8080

# Commande pour lancer l'application
ENTRYPOINT ["java", "-jar", "app.jar"]



# Multi-stage build pour optimiser la taille de l'image
FROM maven:3.9.5-eclipse-temurin-17 AS build
WORKDIR /app

# Copier le fichier pom.xml et télécharger les dépendances
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copier le code source et construire l'application
COPY src ./src
RUN mvn clean package -DskipTests

# Stage final - image légère avec JRE seulement
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copier le JAR depuis le stage de build
COPY --from=build /app/target/*.jar app.jar

# Exposer le port du service
EXPOSE 8082

# Point d'entrée pour démarrer l'application
ENTRYPOINT ["java", "-jar", "app.jar"]
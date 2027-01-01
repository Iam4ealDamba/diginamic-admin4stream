# Étape 1 : Build du jar avec Maven
FROM maven:3.9.9-eclipse-temurin-17 AS builder
WORKDIR /app

# Copier uniquement le pom.xml pour profiter du cache Docker
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copier le code source
COPY src ./src

# Compiler et packager (sans tests ici, car ils seront déjà faits dans GitHub Actions)
RUN mvn clean package -DskipTests

# Étape 2 : Image finale avec seulement le JRE
FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app

# Copier le jar généré
COPY --from=builder /app/target/*.jar app.jar

# Install curl via apt
RUN apt-get update \
  && apt-get install -y --no-install-recommends curl \
  && rm -rf /var/lib/apt/lists/*

# Port exposé
EXPOSE 8080

# Lancer l'application
ENTRYPOINT ["java", "-jar", "app.jar"]

# ---------- Etapa de build ----------
FROM eclipse-temurin:21-jdk-jammy AS build
WORKDIR /build

# Copiamos primero el wrapper y el pom para aprovechar la cache de capas de Docker
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .
RUN chmod +x mvnw
RUN ./mvnw -B dependency:go-offline -q

# Copiamos el código fuente y compilamos
COPY src src
RUN ./mvnw -B clean package -DskipTests -q

# ---------- Etapa de ejecución ----------
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

COPY --from=build /build/target/*.jar app.jar

# Render inyecta la variable PORT en tiempo de ejecución
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

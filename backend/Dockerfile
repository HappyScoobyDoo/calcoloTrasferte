# =============================================================================
# Stage 1: build (Maven + JDK 21)
# =============================================================================
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copia prima solo i pom per caching delle dipendenze Maven
COPY pom.xml ./
COPY common/pom.xml common/
COPY entity/pom.xml entity/
COPY repository/pom.xml repository/
COPY service/pom.xml service/
COPY configurations/pom.xml configurations/
COPY controller/pom.xml controller/
RUN mvn -B -ntp dependency:go-offline

# Copia del sorgente e build
COPY . .
RUN mvn -B -ntp package -DskipTests

# =============================================================================
# Stage 2: runtime (JRE 21 slimmer)
# =============================================================================
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

RUN addgroup -S app && adduser -S app -G app
USER app

COPY --from=build /app/controller/target/*.jar app.jar

EXPOSE 8080

# Healthcheck sull'endpoint actuator
HEALTHCHECK --interval=15s --timeout=5s --start-period=40s --retries=5 \
  CMD wget -qO- http://localhost:8080/actuator/health || exit 1

ENTRYPOINT ["java", "-jar", "app.jar"]
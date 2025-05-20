# --- Stage 1: Build WAR ---
FROM eclipse-temurin:21-jdk AS builder
WORKDIR /app

# Copy pom and download dependencies
COPY pom.xml .
RUN apt-get update && apt-get install -y maven && mvn dependency:go-offline

COPY src ./src

# Build war
RUN mvn clean package -DskipTests -Phsqldb

ENV TOPJAVA_ROOT=/opt/topjava

# --- Stage 2: Runtime with Tomcat ---
FROM tomcat:9.0-jdk21
WORKDIR /app
COPY --from=builder /app/target/*.war /usr/local/tomcat/webapps/topjava.war
COPY config /config
EXPOSE 8080
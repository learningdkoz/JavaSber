# --- build stage ---
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml ./
RUN mvn -B -e -q dependency:go-offline
COPY src ./src
RUN mvn -B -e -q clean package -DskipTests

# --- runtime stage ---
FROM eclipse-temurin:17-jre
WORKDIR /app
RUN mkdir -p /tmp/javasber && \
    apt-get update && apt-get install -y --no-install-recommends fontconfig && \
    rm -rf /var/lib/apt/lists/*
COPY --from=build /app/target/javasber.jar /app/javasber.jar
EXPOSE 8080
ENV JAVA_OPTS="-Xms128m -Xmx512m -Djavasber.workdir=/tmp/javasber"
ENTRYPOINT ["sh","-c","exec java $JAVA_OPTS -jar /app/javasber.jar"]

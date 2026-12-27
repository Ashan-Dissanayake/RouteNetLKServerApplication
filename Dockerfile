# syntax=docker/dockerfile:1
# ==========================================
# Stage 1: Build JAR using Maven (Cached .m2)
# ==========================================
FROM eclipse-temurin:17-jdk-alpine AS builder
WORKDIR /workspace

# Cache Maven dependencies persistently across builds
COPY mvnw pom.xml ./
COPY .mvn .mvn
RUN --mount=type=cache,target=/root/.m2 chmod +x ./mvnw && ./mvnw dependency:resolve -B

# Copy source code and build final executable Spring Boot JAR
COPY src src
RUN --mount=type=cache,target=/root/.m2 ./mvnw clean package -DskipTests

# Extract layers to optimize Docker caching
RUN java -Djarmode=layertools -jar target/*.jar extract --destination target/extracted

# ==========================================
# Stage 2: Minimal Production Runtime
# ==========================================
FROM eclipse-temurin:17-jre-alpine AS runtime
WORKDIR /app

# Bust cache ONLY for OS security patches when APK_CACHE_BUST changes
ARG APK_CACHE_BUST=default
RUN apk update && apk upgrade --no-cache

# Create a dedicated, non-root user and group
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# Copy extracted layers from builder
COPY --from=builder /workspace/target/extracted/dependencies/ ./
COPY --from=builder /workspace/target/extracted/spring-boot-loader/ ./
COPY --from=builder /workspace/target/extracted/snapshot-dependencies/ ./
COPY --from=builder /workspace/target/extracted/application/ ./

# Change ownership to non-root user
RUN chown -R appuser:appgroup /app
USER appuser

# Container-aware JVM Tuning for ECS Fargate (graceful SIGTERM via exec)
ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:InitialRAMPercentage=50.0 -XX:MaxRAMPercentage=75.0 -XX:+UseG1GC -XX:+ExitOnOutOfMemoryError -Djava.security.egd=file:/dev/./urandom"

EXPOSE 8080

ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS org.springframework.boot.loader.launch.JarLauncher"]

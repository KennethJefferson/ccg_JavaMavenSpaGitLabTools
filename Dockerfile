# =============================================================================
# Dockerfile for Java Maven SPA Application
# =============================================================================
# Base Image: Tomcat 9.0 with OpenJDK 11
# This Dockerfile packages the WAR file and deploys to Tomcat
# =============================================================================

# Use official Tomcat image with JDK 11
FROM tomcat:9.0-jdk11-openjdk

# Maintainer information
LABEL maintainer="GitLab SPA Project"
LABEL description="Java Maven SPA with GitLab CI/CD Tools"
LABEL version="1.0.0"

# Set environment variables
ENV CATALINA_HOME=/usr/local/tomcat
ENV APP_NAME=mywebapp
ENV TOMCAT_PORT=8080

# Remove default Tomcat applications to clean up
# This removes manager, host-manager, docs, examples, and ROOT
RUN rm -rf ${CATALINA_HOME}/webapps/*

# Copy the WAR file to Tomcat webapps directory
# Naming it ROOT.war makes it accessible at the root URL (/)
COPY target/mywebapp.war ${CATALINA_HOME}/webapps/ROOT.war

# Alternative: Keep original name (accessible at /mywebapp)
# COPY target/mywebapp.war ${CATALINA_HOME}/webapps/mywebapp.war

# Create logs directory if it doesn't exist
RUN mkdir -p ${CATALINA_HOME}/logs

# Set proper permissions
RUN chmod -R 755 ${CATALINA_HOME}/webapps

# Expose the Tomcat port
EXPOSE ${TOMCAT_PORT}

# Health check to verify Tomcat is running
HEALTHCHECK --interval=30s --timeout=10s --start-period=60s --retries=3 \
    CMD curl -f http://localhost:${TOMCAT_PORT}/ || exit 1

# Start Tomcat using catalina.sh
# Using 'run' instead of 'start' to keep container in foreground
CMD ["catalina.sh", "run"]

# =============================================================================
# Build Instructions:
# =============================================================================
# 1. Build the Maven project first:
#    mvn clean package
#
# 2. Build the Docker image:
#    docker build -t java-spa:latest .
#
# 3. Run the container:
#    docker run -d -p 8080:8080 --name java-spa java-spa:latest
#
# 4. Access the application:
#    http://localhost:8080
#
# 5. View logs:
#    docker logs java-spa
#
# 6. Stop and remove:
#    docker stop java-spa && docker rm java-spa
# =============================================================================

# =============================================================================
# Multi-Stage Build (Alternative - More Efficient)
# =============================================================================
# Uncomment below for a multi-stage build that compiles in the container
# =============================================================================

# # Stage 1: Build
# FROM maven:3.9-eclipse-temurin-17 AS builder
# WORKDIR /app
# COPY pom.xml .
# COPY src ./src
# RUN mvn clean package -DskipTests

# # Stage 2: Deploy
# FROM tomcat:9.0-jdk11-openjdk
# RUN rm -rf /usr/local/tomcat/webapps/*
# COPY --from=builder /app/target/mywebapp.war /usr/local/tomcat/webapps/ROOT.war
# EXPOSE 8080
# CMD ["catalina.sh", "run"]

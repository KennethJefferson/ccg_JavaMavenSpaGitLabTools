# Project_JavaMavenSpaGitLabTools

A Java Maven-based Single Page Application with comprehensive GitLab CI/CD pipeline utilizing GitLab-specific tools including Package Registry, Container Registry, and Kubernetes Agent for EKS deployment.

## Project Overview

This project demonstrates an end-to-end CI/CD pipeline for a Java web application using exclusively GitLab tools:

- **Build & Test**: Maven-based compilation and JUnit testing
- **Package Registry**: Store Maven artifacts (JAR/WAR files)
- **Container Registry**: Store Docker images
- **Kubernetes Agent**: Deploy to AWS EKS clusters

## Tech Stack

| Component | Technology |
|-----------|------------|
| Language | Java 17 (Amazon Corretto) |
| Build Tool | Apache Maven 3.x |
| Testing | JUnit 5 |
| Web Server | Apache Tomcat 9.0 |
| Containerization | Docker |
| CI/CD | GitLab CI/CD |
| Package Storage | GitLab Package Registry |
| Image Storage | GitLab Container Registry |
| Orchestration | Kubernetes (AWS EKS) |
| Deployment Agent | GitLab Kubernetes Agent |

## Project Structure

```
Project_JavaMavenSpaGitLabTools/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── gitlab/
│   │   │           └── spa/
│   │   │               ├── HelloServlet.java
│   │   │               └── ApiServlet.java
│   │   ├── resources/
│   │   │   └── application.properties
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   └── web.xml
│   │       ├── index.jsp
│   │       ├── css/
│   │       │   └── style.css
│   │       └── js/
│   │           └── app.js
│   └── test/
│       └── java/
│           └── com/
│               └── gitlab/
│                   └── spa/
│                       └── HelloServletTest.java
├── .gitlab/
│   └── agents/
│       └── agent-java/
│           └── config.yaml
├── pom.xml
├── settings.xml
├── Dockerfile
├── application.yml
├── .gitlab-ci.yml
├── .gitignore
├── README.md
├── USAGE.md
├── CHANGELOG.md
└── CLAUDE.md
```

## Features

### 1. Java Web Application
- Simple SPA with JSP frontend
- RESTful API endpoints
- Servlet-based backend

### 2. GitLab CI/CD Pipeline Stages
1. **Build Stage**: Compile and package with Maven
2. **Test Stage**: Run JUnit tests with reports
3. **SAST Stage**: Static Application Security Testing
4. **Package Stage**: Push to GitLab Package Registry
5. **Docker Stage**: Build and push to Container Registry
6. **Deploy Stage**: Deploy to EKS via Kubernetes Agent

### 3. GitLab Tools Integration
- **Package Registry**: Maven artifact storage
- **Container Registry**: Docker image storage
- **Kubernetes Agent**: Secure cluster connectivity

## Prerequisites

### For Local Development
- Java 17 (Amazon Corretto recommended)
- Apache Maven 3.6+
- Apache Tomcat 9.0
- Docker (for containerization)

### For CI/CD Pipeline
- GitLab account with project access
- AWS EKS cluster configured
- GitLab Kubernetes Agent installed on cluster
- GitLab Runner (shared or self-hosted)

## Quick Start

### Local Development

```bash
# Clone the repository
git clone https://gitlab.com/your-username/java-project.git
cd java-project

# Build the project
mvn clean package

# Run tests
mvn test

# Deploy to local Tomcat
cp target/mywebapp.war /path/to/tomcat/webapps/

# Start Tomcat
/path/to/tomcat/bin/startup.sh

# Access application
open http://localhost:8080/mywebapp
```

### Docker Deployment

```bash
# Build Docker image
docker build -t java-spa:latest .

# Run container
docker run -p 8080:8080 java-spa:latest

# Access application
open http://localhost:8080
```

## GitLab Configuration

### Required CI/CD Variables

| Variable | Description |
|----------|-------------|
| `AWS_ACCESS_KEY_ID` | AWS access key for EKS |
| `AWS_SECRET_ACCESS_KEY` | AWS secret key |
| `AWS_DEFAULT_REGION` | AWS region (e.g., us-east-1) |
| `KUBE_CONTEXT` | GitLab Kubernetes Agent context |
| `PROJECT_ID` | GitLab project ID |

### Package Registry Setup

1. Create Personal Access Token with `api` scope
2. Configure `settings.xml` with token
3. Update `pom.xml` with repository URLs

### Kubernetes Agent Setup

1. Register agent in GitLab (Operate > Kubernetes clusters)
2. Install agent on EKS cluster using Helm
3. Configure agent access in `.gitlab/agents/agent-java/config.yaml`

## Pipeline Flow

```
┌─────────┐    ┌─────────┐    ┌─────────┐    ┌─────────┐    ┌─────────┐    ┌─────────┐
│  Build  │───▶│  Test   │───▶│  SAST   │───▶│ Package │───▶│ Docker  │───▶│ Deploy  │
└─────────┘    └─────────┘    └─────────┘    └─────────┘    └─────────┘    └─────────┘
     │              │              │              │              │              │
     ▼              ▼              ▼              ▼              ▼              ▼
  Maven          JUnit         Security       Package        Container       EKS
  Package        Reports       Scan           Registry       Registry        Cluster
```

## Documentation

- [USAGE.md](./USAGE.md) - Detailed usage instructions
- [CHANGELOG.md](./CHANGELOG.md) - Version history
- [CLAUDE.md](./CLAUDE.md) - AI assistant instructions

## License

This project is provided for educational purposes as part of a GitLab CI/CD course.

## Author

Generated from GitLab SPA Project course transcripts.

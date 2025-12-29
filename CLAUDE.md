# CLAUDE.md - AI Assistant Instructions

This file provides context and instructions for AI assistants working on this project.

## Project Overview

**Project Name**: Java Maven SPA with GitLab Tools
**Type**: Java Web Application (WAR)
**Build System**: Apache Maven
**Runtime**: Apache Tomcat 9.0
**CI/CD**: GitLab CI/CD with GitLab-native tools

## Key Architecture Decisions

### Why These Technologies?

1. **Java + Maven**: Enterprise-grade, widely used combination for scalable backend services
2. **Tomcat**: Standard servlet container, mature and stable
3. **GitLab-native tools**: Demonstrates complete GitLab ecosystem without external dependencies
4. **Kubernetes (EKS)**: Production-grade container orchestration

### GitLab Tools Integration

This project exclusively uses GitLab tools for the DevOps pipeline:
- **Package Registry**: Replaces JFrog Artifactory/Nexus for Maven artifacts
- **Container Registry**: Replaces Docker Hub/ECR for Docker images
- **Kubernetes Agent**: Replaces direct kubeconfig for cluster access

## Project Structure

```
Project_JavaMavenSpaGitLabTools/
├── src/
│   ├── main/
│   │   ├── java/com/gitlab/spa/    # Java source files
│   │   │   ├── HelloServlet.java   # Greeting endpoint
│   │   │   ├── ApiServlet.java     # REST API endpoints
│   │   │   └── CharacterEncodingFilter.java
│   │   ├── resources/              # Config files
│   │   └── webapp/                 # Web resources
│   │       ├── WEB-INF/web.xml
│   │       ├── index.jsp
│   │       ├── css/style.css
│   │       └── js/app.js
│   └── test/java/                  # JUnit tests
├── .gitlab/agents/                 # Kubernetes Agent config
├── pom.xml                         # Maven build config
├── settings.xml                    # Maven settings (Package Registry)
├── Dockerfile                      # Container build
├── application.yml                 # Kubernetes manifests
├── .gitlab-ci.yml                  # CI/CD pipeline
└── *.md                            # Documentation
```

## Critical Files

### pom.xml
- Defines dependencies and build configuration
- Contains GitLab Package Registry repository URLs
- Uses `PROJECT_ID` environment variable for dynamic configuration

### settings.xml
- Maven settings for GitLab authentication
- **IMPORTANT**: Contains token placeholder - must be configured before use
- Supports Personal Access Token, Deploy Token, or CI Job Token

### .gitlab-ci.yml
- 5-stage pipeline: build → test → package → docker → deploy
- Uses GitLab shared runners with Docker executor
- Docker-in-Docker (dind) for container builds
- AWS CLI image for EKS deployment

### application.yml
- Kubernetes Deployment with 3 replicas
- LoadBalancer Service (creates AWS ELB)
- Health probes for pod lifecycle
- Resource limits and requests

### .gitlab/agents/agent-java/config.yaml
- Kubernetes Agent configuration
- **MUST UPDATE**: Replace `YOUR_USERNAME/java-project` with actual path

## Common Tasks

### Building Locally

```bash
# Full build with tests
mvn clean package

# Skip tests
mvn clean package -DskipTests

# Run tests only
mvn test
```

### Running Locally

```bash
# With Docker
docker build -t java-spa:latest .
docker run -p 8080:8080 java-spa:latest

# With Tomcat
cp target/mywebapp.war $CATALINA_HOME/webapps/
$CATALINA_HOME/bin/startup.sh
```

### API Endpoints

- `GET /` - Homepage (JSP)
- `GET /hello?name=X` - Greeting servlet
- `GET /api/status` - Application status
- `GET /api/info` - Application info
- `GET /api/health` - Health check
- `GET /api/metrics` - JVM metrics

## Configuration Points

### Environment Variables (CI/CD)

| Variable | Purpose |
|----------|---------|
| `AWS_ACCESS_KEY_ID` | AWS authentication |
| `AWS_SECRET_ACCESS_KEY` | AWS authentication |
| `AWS_DEFAULT_REGION` | AWS region (us-east-1) |
| `PROJECT_ID` | GitLab project ID |
| `KUBE_CONTEXT` | Kubernetes Agent context |

### Files to Update for New Project

1. `pom.xml`: Update groupId, artifactId
2. `settings.xml`: Add your GitLab token
3. `application.yml`: Update image path
4. `.gitlab/agents/*/config.yaml`: Update project path
5. `.gitlab-ci.yml`: Update image registry path

## Testing

### Unit Tests
- Located in `src/test/java/`
- Uses JUnit 5 and Mockito
- Test reports: `target/surefire-reports/`

### Manual Testing
```bash
# Test API endpoints
curl http://localhost:8080/api/status
curl http://localhost:8080/api/health
curl http://localhost:8080/hello?name=Test
```

## Troubleshooting

### Build Issues
- Ensure Java 17 is installed
- Check Maven repository access
- Verify pom.xml syntax

### Pipeline Issues
- Check CI/CD variables are set
- Verify Docker service is available
- Check runner availability

### Kubernetes Issues
- Verify agent is connected in GitLab UI
- Check KUBE_CONTEXT variable format
- Review pod logs: `kubectl logs -l app=java-spa`

## Do's and Don'ts

### Do
- Keep settings.xml token secure (never commit real tokens)
- Update application.yml image path after building
- Run tests before committing
- Follow existing code style

### Don't
- Commit secrets or tokens
- Skip test stage in production pipelines
- Use `latest` tag in production
- Disable SAST scanning without justification

## Related Resources

- [GitLab CI/CD Documentation](https://docs.gitlab.com/ee/ci/)
- [GitLab Package Registry](https://docs.gitlab.com/ee/user/packages/maven_repository/)
- [GitLab Container Registry](https://docs.gitlab.com/ee/user/packages/container_registry/)
- [GitLab Kubernetes Agent](https://docs.gitlab.com/ee/user/clusters/agent/)

# Changelog

All notable changes to the Java Maven SPA GitLab Tools project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0] - 2024-01-15

### Added

#### Application Features
- Java servlet-based web application with JSP frontend
- `HelloServlet` - Greeting endpoint with customizable name parameter
- `ApiServlet` - RESTful API with multiple endpoints:
  - `/api/status` - Application status and server info
  - `/api/info` - Application metadata and build info
  - `/api/health` - Kubernetes health check endpoint
  - `/api/metrics` - JVM and thread metrics
- Modern SPA-style frontend with responsive design
- GitLab-inspired purple/orange color scheme
- Real-time API status widget on homepage
- Character encoding filter for UTF-8 support

#### GitLab CI/CD Pipeline
- 5-stage pipeline: build, test, package, docker, deploy
- Maven build with artifact storage
- JUnit test execution with GitLab test report integration
- SAST (Static Application Security Testing) stage
- GitLab Package Registry integration for Maven artifacts
- GitLab Container Registry integration for Docker images
- AWS EKS deployment via GitLab Kubernetes Agent

#### Infrastructure Configuration
- `pom.xml` - Maven build configuration with:
  - Java 17 compilation target
  - JUnit 5 testing framework
  - Mockito for servlet testing
  - Gson for JSON processing
  - GitLab Package Registry repositories
- `settings.xml` - Maven settings for GitLab authentication
- `Dockerfile` - Tomcat 9.0 + JDK 11 based container
- `application.yml` - Kubernetes deployment and service manifests
- `.gitlab-ci.yml` - Complete CI/CD pipeline configuration
- `.gitlab/agents/agent-java/config.yaml` - Kubernetes Agent configuration

#### Testing
- Comprehensive JUnit 5 test suites for both servlets
- Mockito-based HTTP request/response mocking
- Test coverage for:
  - Greeting generation
  - Timestamp formatting
  - HTML escaping (XSS prevention)
  - API endpoint responses
  - Error handling

#### Documentation
- `README.md` - Project overview and quick start guide
- `USAGE.md` - Detailed usage instructions
- `CHANGELOG.md` - Version history (this file)
- `CLAUDE.md` - AI assistant instructions
- Inline code documentation and comments

### Technical Details

#### Dependencies
```xml
- javax.servlet-api: 4.0.1
- javax.servlet.jsp-api: 2.3.3
- jstl: 1.2
- gson: 2.10.1
- junit-jupiter: 5.10.0
- mockito-core: 5.5.0
```

#### Docker Image
- Base: `tomcat:9.0-jdk11-openjdk`
- Exposes port 8080
- Health check configured

#### Kubernetes Resources
- Deployment with 3 replicas
- LoadBalancer service (AWS ELB)
- Resource limits configured
- Liveness, readiness, and startup probes
- Horizontal Pod Autoscaler (optional)

---

## [Unreleased]

### Planned
- Database integration (PostgreSQL/MySQL)
- User authentication with Spring Security
- Monitoring with Prometheus/Grafana
- Helm chart for Kubernetes deployment
- Multi-environment support (dev/staging/prod)
- OpenAPI/Swagger documentation
- Rate limiting for API endpoints

---

## Version History Summary

| Version | Date | Description |
|---------|------|-------------|
| 1.0.0 | 2024-01-15 | Initial release with full GitLab CI/CD pipeline |

---

## Migration Notes

### Upgrading to Future Versions

When upgrading, pay attention to:
1. Changes in `pom.xml` dependencies
2. Updates to `.gitlab-ci.yml` pipeline structure
3. Kubernetes manifest changes in `application.yml`
4. Agent configuration updates

### Breaking Changes

No breaking changes in 1.0.0 (initial release).

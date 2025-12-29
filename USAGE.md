# Usage Guide - Java Maven SPA with GitLab Tools

This guide provides detailed instructions for using and deploying the Java Maven SPA application with GitLab CI/CD tools.

## Table of Contents

1. [Local Development](#local-development)
2. [GitLab Setup](#gitlab-setup)
3. [Package Registry](#package-registry)
4. [Container Registry](#container-registry)
5. [Kubernetes Agent](#kubernetes-agent)
6. [CI/CD Pipeline](#cicd-pipeline)
7. [Troubleshooting](#troubleshooting)

---

## Local Development

### Prerequisites

```bash
# Install Java 17 (Amazon Corretto recommended)
# On Amazon Linux:
sudo yum install java-17-amazon-corretto

# On Ubuntu/Debian:
sudo apt install openjdk-17-jdk

# Verify installation
java -version
```

```bash
# Install Maven
sudo yum install maven  # Amazon Linux
sudo apt install maven  # Ubuntu/Debian

# Verify installation
mvn -version
```

```bash
# Install Tomcat 9.0
wget https://dlcdn.apache.org/tomcat/tomcat-9/v9.0.83/bin/apache-tomcat-9.0.83.tar.gz
tar xvzf apache-tomcat-9.0.83.tar.gz
```

### Building the Project

```bash
# Clone the repository
git clone https://gitlab.com/your-username/java-project.git
cd java-project

# Build and package
mvn clean package

# Run tests only
mvn test

# Build without tests
mvn clean package -DskipTests

# View project structure
tree target/
```

### Running Locally

```bash
# Start Tomcat
cd /path/to/apache-tomcat-9.0.83/bin
./startup.sh

# Copy WAR file to Tomcat webapps
cp target/mywebapp.war /path/to/apache-tomcat-9.0.83/webapps/

# Access application
# Default Tomcat URL: http://localhost:8080/mywebapp

# For root URL access, rename to ROOT.war:
cp target/mywebapp.war /path/to/apache-tomcat-9.0.83/webapps/ROOT.war
# Access at: http://localhost:8080/

# Stop Tomcat
./shutdown.sh
```

### Running with Docker

```bash
# Build Docker image
docker build -t java-spa:latest .

# Run container
docker run -d -p 8080:8080 --name java-spa java-spa:latest

# View logs
docker logs -f java-spa

# Access application
open http://localhost:8080

# Stop and remove
docker stop java-spa && docker rm java-spa
```

---

## GitLab Setup

### Creating the Project

1. Go to GitLab and create a new project
2. Name it `java-project` (or your preferred name)
3. Set visibility (Public/Private)
4. Initialize with README (optional)

### Pushing Code

```bash
# Initialize git in your local project
git init

# Add all files
git add .

# Initial commit
git commit -m "Initial commit: Java Maven SPA with GitLab Tools"

# Add remote
git remote add origin https://gitlab.com/your-username/java-project.git

# Set main branch
git branch -M main

# Unprotect branch (if needed)
# Go to: Settings > Repository > Protected Branches > Unprotect

# Push
git push -u origin main
```

### CI/CD Variables

Navigate to: **Settings > CI/CD > Variables**

Add these variables:

| Variable | Value | Protected | Masked |
|----------|-------|-----------|--------|
| `AWS_ACCESS_KEY_ID` | Your AWS access key | Yes | Yes |
| `AWS_SECRET_ACCESS_KEY` | Your AWS secret key | Yes | Yes |
| `AWS_DEFAULT_REGION` | `us-east-1` | Yes | No |
| `PROJECT_ID` | Your GitLab project ID | No | No |
| `KUBE_CONTEXT` | `username/java-project:agent-java` | Yes | No |

---

## Package Registry

GitLab Package Registry is an alternative to JFrog Artifactory or Nexus Repository.

### Creating Personal Access Token

1. Go to: **User Settings > Access Tokens**
2. Create token with these scopes:
   - `api` - Full API access
   - `read_repository` - Read repository
   - `write_repository` - Write repository
3. Copy the token (you won't see it again!)

### Configuring settings.xml

Update `settings.xml` with your token:

```xml
<settings>
    <servers>
        <server>
            <id>gitlab-maven</id>
            <configuration>
                <httpHeaders>
                    <property>
                        <name>Private-Token</name>
                        <value>YOUR_PERSONAL_ACCESS_TOKEN</value>
                    </property>
                </httpHeaders>
            </configuration>
        </server>
    </servers>
</settings>
```

### Publishing to Package Registry

```bash
# Deploy to GitLab Package Registry
mvn deploy -s settings.xml

# View packages
# Navigate to: Deploy > Package Registry
```

### Using Packages

To use packages from the registry in other projects:

```xml
<repositories>
    <repository>
        <id>gitlab-maven</id>
        <url>https://gitlab.com/api/v4/projects/PROJECT_ID/packages/maven</url>
    </repository>
</repositories>
```

---

## Container Registry

GitLab Container Registry stores Docker images.

### Manual Push

```bash
# Login to GitLab Container Registry
docker login registry.gitlab.com -u your-username -p YOUR_TOKEN

# Build and tag image
docker build -t registry.gitlab.com/your-username/java-project:latest .

# Push image
docker push registry.gitlab.com/your-username/java-project:latest

# View images
# Navigate to: Deploy > Container Registry
```

### Using CI/CD Variables

In CI/CD pipeline, use these predefined variables:
- `$CI_REGISTRY` - registry.gitlab.com
- `$CI_REGISTRY_USER` - CI job user
- `$CI_REGISTRY_PASSWORD` - CI job token
- `$CI_REGISTRY_IMAGE` - Full image path

---

## Kubernetes Agent

The GitLab Kubernetes Agent provides secure cluster connectivity.

### Prerequisites

```bash
# Install kubectl
curl -LO "https://dl.k8s.io/release/$(curl -L -s https://dl.k8s.io/release/stable.txt)/bin/linux/amd64/kubectl"
chmod +x kubectl
sudo mv kubectl /usr/local/bin/

# Install Helm
curl https://raw.githubusercontent.com/helm/helm/master/scripts/get-helm-3 | bash
```

### Setting Up EKS Cluster

```bash
# Configure AWS CLI
aws configure
# Enter: Access Key, Secret Key, Region (us-east-1), Output format (json)

# Update kubeconfig for EKS
aws eks update-kubeconfig --name java-project --region us-east-1

# Verify connection
kubectl get nodes
```

### Registering the Agent

1. Go to: **Operate > Kubernetes clusters**
2. Click **Connect a cluster**
3. Enter agent name: `agent-java`
4. Click **Register**
5. Copy the Helm installation command
6. Run on your machine (connected to EKS):

```bash
# Example Helm command (from GitLab)
helm repo add gitlab https://charts.gitlab.io
helm repo update
helm upgrade --install agent-java gitlab/gitlab-agent \
    --namespace gitlab-agent \
    --create-namespace \
    --set image.tag=v16.0.0 \
    --set config.token=YOUR_AGENT_TOKEN \
    --set config.kasAddress=wss://kas.gitlab.com
```

### Configuring Agent Access

Update `.gitlab/agents/agent-java/config.yaml`:

```yaml
ci_access:
  projects:
    - id: your-username/java-project
```

Push this file and the agent will be configured.

### Verifying Agent

```bash
# Check agent pods
kubectl get pods -n gitlab-agent

# Check agent logs
kubectl logs -n gitlab-agent -l app=gitlab-agent
```

In GitLab, the agent should show as "Connected".

---

## CI/CD Pipeline

### Pipeline Stages

The `.gitlab-ci.yml` defines these stages:

1. **Build** - Compiles Java code and creates WAR file
2. **Test** - Runs JUnit tests and generates reports
3. **SAST** - Static application security testing
4. **Package** - Pushes to GitLab Package Registry
5. **Docker** - Builds and pushes Docker image
6. **Deploy** - Deploys to Kubernetes (EKS)

### Running Pipeline

Pipelines run automatically on:
- Push to any branch
- Merge request creation
- Manual trigger

### Manual Deployment

The deploy stage requires manual trigger:
1. Go to: **CI/CD > Pipelines**
2. Click on the pipeline
3. Click the play button on the deploy job

### Viewing Results

- **Build artifacts**: Download from job page
- **Test reports**: View in merge requests
- **Package**: Deploy > Package Registry
- **Docker image**: Deploy > Container Registry

---

## Troubleshooting

### Build Failures

```bash
# Clean and rebuild
mvn clean install -U

# Debug mode
mvn clean package -X

# Skip tests
mvn clean package -DskipTests
```

### Docker Issues

```bash
# Check Docker daemon
docker info

# Clean up Docker
docker system prune -a

# Build with no cache
docker build --no-cache -t java-spa:latest .
```

### Kubernetes Issues

```bash
# Check pod status
kubectl get pods -l app=java-spa

# View pod logs
kubectl logs -l app=java-spa

# Describe deployment
kubectl describe deployment java-spa-deployment

# Check service
kubectl get svc java-spa-service

# Check load balancer URL
kubectl get svc java-spa-service -o jsonpath='{.status.loadBalancer.ingress[0].hostname}'
```

### Agent Issues

```bash
# Check agent namespace
kubectl get all -n gitlab-agent

# View agent logs
kubectl logs -n gitlab-agent deployment/agent-java

# Restart agent
kubectl rollout restart deployment/agent-java -n gitlab-agent
```

### Pipeline Issues

- Check job logs in GitLab
- Verify CI/CD variables are set
- Ensure runners are available
- Check `.gitlab-ci.yml` syntax: CI/CD > Editor

---

## Additional Resources

- [GitLab CI/CD Documentation](https://docs.gitlab.com/ee/ci/)
- [GitLab Package Registry](https://docs.gitlab.com/ee/user/packages/maven_repository/)
- [GitLab Container Registry](https://docs.gitlab.com/ee/user/packages/container_registry/)
- [GitLab Kubernetes Agent](https://docs.gitlab.com/ee/user/clusters/agent/)
- [Maven Documentation](https://maven.apache.org/guides/)
- [Kubernetes Documentation](https://kubernetes.io/docs/)

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Java Maven SPA with GitLab CI/CD Tools">
    <title>Java Maven SPA - GitLab Tools</title>
    <link rel="stylesheet" href="css/style.css">
    <link rel="icon" href="data:image/svg+xml,<svg xmlns=%22http://www.w3.org/2000/svg%22 viewBox=%220 0 100 100%22><text y=%22.9em%22 font-size=%2290%22>☕</text></svg>">
</head>
<body>
    <div class="app-container">
        <!-- Header -->
        <header class="header">
            <div class="logo">
                <span class="logo-icon">☕</span>
                <h1>Java Maven SPA</h1>
            </div>
            <nav class="nav">
                <a href="/" class="nav-link active">Home</a>
                <a href="/hello" class="nav-link">Hello</a>
                <a href="/api/status" class="nav-link">API</a>
            </nav>
        </header>

        <!-- Hero Section -->
        <section class="hero">
            <div class="hero-content">
                <h2>GitLab CI/CD Tools Demo</h2>
                <p>A comprehensive Java web application showcasing GitLab's DevOps capabilities</p>
                <div class="hero-buttons">
                    <a href="/hello?name=Developer" class="btn btn-primary">Try Hello API</a>
                    <a href="/api/info" class="btn btn-secondary">View API Info</a>
                </div>
            </div>
        </section>

        <!-- Features Section -->
        <section class="features">
            <h3>GitLab Tools Integration</h3>
            <div class="feature-grid">
                <div class="feature-card">
                    <div class="feature-icon">📦</div>
                    <h4>Package Registry</h4>
                    <p>Maven artifacts stored in GitLab's Package Registry - alternative to JFrog/Nexus</p>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">🐳</div>
                    <h4>Container Registry</h4>
                    <p>Docker images built and pushed to GitLab Container Registry</p>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">☸️</div>
                    <h4>Kubernetes Agent</h4>
                    <p>Secure deployment to AWS EKS via GitLab Kubernetes Agent</p>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">🔄</div>
                    <h4>CI/CD Pipeline</h4>
                    <p>Automated build, test, package, and deploy stages</p>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">🔒</div>
                    <h4>SAST Scanning</h4>
                    <p>Static Application Security Testing in pipeline</p>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">📊</div>
                    <h4>Test Reports</h4>
                    <p>JUnit test results integrated in merge requests</p>
                </div>
            </div>
        </section>

        <!-- Pipeline Overview -->
        <section class="pipeline-section">
            <h3>Pipeline Stages</h3>
            <div class="pipeline">
                <div class="pipeline-stage">
                    <div class="stage-number">1</div>
                    <div class="stage-name">Build</div>
                    <div class="stage-desc">Maven package</div>
                </div>
                <div class="pipeline-arrow">→</div>
                <div class="pipeline-stage">
                    <div class="stage-number">2</div>
                    <div class="stage-name">Test</div>
                    <div class="stage-desc">JUnit + SAST</div>
                </div>
                <div class="pipeline-arrow">→</div>
                <div class="pipeline-stage">
                    <div class="stage-number">3</div>
                    <div class="stage-name">Package</div>
                    <div class="stage-desc">Registry push</div>
                </div>
                <div class="pipeline-arrow">→</div>
                <div class="pipeline-stage">
                    <div class="stage-number">4</div>
                    <div class="stage-name">Docker</div>
                    <div class="stage-desc">Image build</div>
                </div>
                <div class="pipeline-arrow">→</div>
                <div class="pipeline-stage">
                    <div class="stage-number">5</div>
                    <div class="stage-name">Deploy</div>
                    <div class="stage-desc">EKS cluster</div>
                </div>
            </div>
        </section>

        <!-- API Status Widget -->
        <section class="api-status-section">
            <h3>Application Status</h3>
            <div id="api-status" class="api-status loading">
                <p>Loading status...</p>
            </div>
        </section>

        <!-- Tech Stack -->
        <section class="tech-stack">
            <h3>Technology Stack</h3>
            <div class="tech-badges">
                <span class="tech-badge">Java 17</span>
                <span class="tech-badge">Maven</span>
                <span class="tech-badge">JUnit 5</span>
                <span class="tech-badge">Tomcat 9</span>
                <span class="tech-badge">Docker</span>
                <span class="tech-badge">GitLab CI</span>
                <span class="tech-badge">Kubernetes</span>
                <span class="tech-badge">AWS EKS</span>
            </div>
        </section>

        <!-- Footer -->
        <footer class="footer">
            <p>Java Maven SPA &copy; <%= new java.text.SimpleDateFormat("yyyy").format(new java.util.Date()) %> - GitLab CI/CD Tools Demo</p>
            <p class="footer-links">
                <a href="/api/health">Health Check</a> |
                <a href="/api/metrics">Metrics</a> |
                <a href="/api/info">App Info</a>
            </p>
        </footer>
    </div>

    <script src="js/app.js"></script>
</body>
</html>

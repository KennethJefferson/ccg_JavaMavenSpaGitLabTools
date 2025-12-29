package com.gitlab.spa;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.RuntimeMXBean;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * ApiServlet - RESTful API endpoint servlet.
 *
 * Provides JSON API endpoints for:
 * - /api/status  - Application health status
 * - /api/info    - Application information
 * - /api/health  - Kubernetes health check
 * - /api/metrics - Basic metrics (for monitoring)
 *
 * @author GitLab SPA Project
 * @version 1.0.0
 */
@WebServlet(name = "ApiServlet", urlPatterns = {"/api/*"})
public class ApiServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Application metadata
    private static final String APP_NAME = "Java Maven SPA";
    private static final String APP_VERSION = "1.0.0";
    private static final String APP_DESCRIPTION = "GitLab CI/CD Tools Demo Application";

    /**
     * Handles GET requests to API endpoints.
     *
     * @param request  The HTTP request object
     * @param response The HTTP response object
     * @throws ServletException If a servlet-specific error occurs
     * @throws IOException      If an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set JSON response type
        response.setContentType("application/json;charset=UTF-8");
        response.setHeader("Access-Control-Allow-Origin", "*");

        // Get the path info
        String pathInfo = request.getPathInfo();
        if (pathInfo == null) {
            pathInfo = "/";
        }

        // Route to appropriate handler
        Map<String, Object> result;
        switch (pathInfo) {
            case "/status":
                result = getStatus();
                break;
            case "/info":
                result = getInfo();
                break;
            case "/health":
                result = getHealth();
                break;
            case "/metrics":
                result = getMetrics();
                break;
            default:
                result = getApiOverview();
                break;
        }

        // Write JSON response
        try (PrintWriter out = response.getWriter()) {
            out.println(gson.toJson(result));
        }
    }

    /**
     * Returns application status.
     *
     * @return Map containing status information
     */
    private Map<String, Object> getStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("status", "UP");
        status.put("timestamp", getCurrentTimestamp());
        status.put("application", APP_NAME);
        status.put("version", APP_VERSION);

        // Add server info
        Map<String, String> server = new HashMap<>();
        server.put("javaVersion", System.getProperty("java.version"));
        server.put("javaVendor", System.getProperty("java.vendor"));
        server.put("osName", System.getProperty("os.name"));
        server.put("osArch", System.getProperty("os.arch"));
        status.put("server", server);

        return status;
    }

    /**
     * Returns application information.
     *
     * @return Map containing application information
     */
    private Map<String, Object> getInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("name", APP_NAME);
        info.put("version", APP_VERSION);
        info.put("description", APP_DESCRIPTION);
        info.put("timestamp", getCurrentTimestamp());

        // Build info (would be populated by CI/CD)
        Map<String, String> build = new HashMap<>();
        build.put("artifact", "mywebapp");
        build.put("packaging", "war");
        build.put("javaVersion", "17");
        build.put("mavenVersion", "3.9.x");
        info.put("build", build);

        // GitLab info (populated by CI/CD environment variables)
        Map<String, String> gitlab = new HashMap<>();
        gitlab.put("commitSha", getEnvOrDefault("CI_COMMIT_SHORT_SHA", "local"));
        gitlab.put("branch", getEnvOrDefault("CI_COMMIT_BRANCH", "main"));
        gitlab.put("pipelineId", getEnvOrDefault("CI_PIPELINE_ID", "N/A"));
        gitlab.put("jobId", getEnvOrDefault("CI_JOB_ID", "N/A"));
        info.put("gitlab", gitlab);

        // Features
        Map<String, Boolean> features = new HashMap<>();
        features.put("packageRegistry", true);
        features.put("containerRegistry", true);
        features.put("kubernetesAgent", true);
        features.put("sast", true);
        info.put("features", features);

        return info;
    }

    /**
     * Returns health check status (for Kubernetes probes).
     *
     * @return Map containing health information
     */
    private Map<String, Object> getHealth() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "healthy");
        health.put("timestamp", getCurrentTimestamp());

        // Memory check
        MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();
        long usedHeap = memoryBean.getHeapMemoryUsage().getUsed();
        long maxHeap = memoryBean.getHeapMemoryUsage().getMax();
        double memoryUsage = (double) usedHeap / maxHeap * 100;

        Map<String, Object> memory = new HashMap<>();
        memory.put("usedMB", usedHeap / (1024 * 1024));
        memory.put("maxMB", maxHeap / (1024 * 1024));
        memory.put("usagePercent", Math.round(memoryUsage * 100.0) / 100.0);
        memory.put("status", memoryUsage < 90 ? "healthy" : "warning");
        health.put("memory", memory);

        // Uptime
        RuntimeMXBean runtimeBean = ManagementFactory.getRuntimeMXBean();
        long uptimeMs = runtimeBean.getUptime();
        health.put("uptimeSeconds", uptimeMs / 1000);

        return health;
    }

    /**
     * Returns basic metrics (for monitoring).
     *
     * @return Map containing metrics
     */
    private Map<String, Object> getMetrics() {
        Map<String, Object> metrics = new HashMap<>();
        metrics.put("timestamp", getCurrentTimestamp());

        // JVM metrics
        Runtime runtime = Runtime.getRuntime();
        Map<String, Object> jvm = new HashMap<>();
        jvm.put("availableProcessors", runtime.availableProcessors());
        jvm.put("freeMemoryMB", runtime.freeMemory() / (1024 * 1024));
        jvm.put("totalMemoryMB", runtime.totalMemory() / (1024 * 1024));
        jvm.put("maxMemoryMB", runtime.maxMemory() / (1024 * 1024));
        metrics.put("jvm", jvm);

        // Thread metrics
        Map<String, Object> threads = new HashMap<>();
        threads.put("active", Thread.activeCount());
        threads.put("peakCount", ManagementFactory.getThreadMXBean().getPeakThreadCount());
        threads.put("totalStarted", ManagementFactory.getThreadMXBean().getTotalStartedThreadCount());
        metrics.put("threads", threads);

        // System metrics
        Map<String, Object> system = new HashMap<>();
        system.put("loadAverage", ManagementFactory.getOperatingSystemMXBean().getSystemLoadAverage());
        metrics.put("system", system);

        return metrics;
    }

    /**
     * Returns API overview with available endpoints.
     *
     * @return Map containing API overview
     */
    private Map<String, Object> getApiOverview() {
        Map<String, Object> overview = new HashMap<>();
        overview.put("api", APP_NAME + " API");
        overview.put("version", "v1");
        overview.put("timestamp", getCurrentTimestamp());

        // Available endpoints
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("GET /api/status", "Application status");
        endpoints.put("GET /api/info", "Application information");
        endpoints.put("GET /api/health", "Health check (for Kubernetes)");
        endpoints.put("GET /api/metrics", "Basic metrics");
        overview.put("endpoints", endpoints);

        return overview;
    }

    /**
     * Gets the current timestamp as a formatted string.
     *
     * @return The formatted current timestamp
     */
    private String getCurrentTimestamp() {
        return LocalDateTime.now().format(formatter);
    }

    /**
     * Gets an environment variable or returns a default value.
     *
     * @param name         The environment variable name
     * @param defaultValue The default value if not found
     * @return The environment variable value or default
     */
    private String getEnvOrDefault(String name, String defaultValue) {
        String value = System.getenv(name);
        return (value != null && !value.isEmpty()) ? value : defaultValue;
    }

    /**
     * Returns servlet information.
     *
     * @return A string describing the servlet
     */
    @Override
    public String getServletInfo() {
        return "ApiServlet - REST API for Java SPA GitLab Project";
    }
}

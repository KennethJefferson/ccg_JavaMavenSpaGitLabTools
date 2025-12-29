package com.gitlab.spa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.io.StringWriter;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for ApiServlet.
 *
 * Tests the RESTful API endpoints provided by the servlet.
 * Results are integrated into GitLab CI/CD pipeline test reports.
 *
 * @author GitLab SPA Project
 * @version 1.0.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("ApiServlet Tests")
class ApiServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    private ApiServlet servlet;
    private StringWriter stringWriter;
    private PrintWriter printWriter;

    @BeforeEach
    void setUp() throws Exception {
        servlet = new ApiServlet();
        stringWriter = new StringWriter();
        printWriter = new PrintWriter(stringWriter);
    }

    // =========================================================================
    // /api/status Endpoint Tests
    // =========================================================================

    @Test
    @DisplayName("GET /api/status returns JSON with UP status")
    void testGetStatusEndpoint() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/status");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"status\""));
        assertTrue(output.contains("\"UP\""));
        assertTrue(output.contains("\"timestamp\""));
    }

    @Test
    @DisplayName("GET /api/status sets correct content type")
    void testStatusEndpointContentType() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/status");

        servlet.doGet(request, response);

        verify(response).setContentType("application/json;charset=UTF-8");
    }

    @Test
    @DisplayName("GET /api/status includes server information")
    void testStatusEndpointIncludesServerInfo() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/status");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"server\""));
        assertTrue(output.contains("\"javaVersion\""));
    }

    // =========================================================================
    // /api/info Endpoint Tests
    // =========================================================================

    @Test
    @DisplayName("GET /api/info returns application information")
    void testGetInfoEndpoint() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/info");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"name\""));
        assertTrue(output.contains("\"version\""));
        assertTrue(output.contains("\"description\""));
    }

    @Test
    @DisplayName("GET /api/info includes build information")
    void testInfoEndpointIncludesBuildInfo() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/info");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"build\""));
        assertTrue(output.contains("\"artifact\""));
    }

    @Test
    @DisplayName("GET /api/info includes GitLab CI information")
    void testInfoEndpointIncludesGitLabInfo() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/info");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"gitlab\""));
    }

    @Test
    @DisplayName("GET /api/info includes features list")
    void testInfoEndpointIncludesFeatures() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/info");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"features\""));
        assertTrue(output.contains("\"packageRegistry\""));
        assertTrue(output.contains("\"containerRegistry\""));
        assertTrue(output.contains("\"kubernetesAgent\""));
    }

    // =========================================================================
    // /api/health Endpoint Tests
    // =========================================================================

    @Test
    @DisplayName("GET /api/health returns healthy status")
    void testGetHealthEndpoint() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/health");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"status\""));
        assertTrue(output.contains("\"healthy\""));
    }

    @Test
    @DisplayName("GET /api/health includes memory information")
    void testHealthEndpointIncludesMemoryInfo() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/health");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"memory\""));
        assertTrue(output.contains("\"usedMB\""));
        assertTrue(output.contains("\"maxMB\""));
    }

    @Test
    @DisplayName("GET /api/health includes uptime")
    void testHealthEndpointIncludesUptime() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/health");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"uptimeSeconds\""));
    }

    // =========================================================================
    // /api/metrics Endpoint Tests
    // =========================================================================

    @Test
    @DisplayName("GET /api/metrics returns JVM metrics")
    void testGetMetricsEndpoint() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/metrics");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"jvm\""));
        assertTrue(output.contains("\"availableProcessors\""));
    }

    @Test
    @DisplayName("GET /api/metrics includes thread information")
    void testMetricsEndpointIncludesThreadInfo() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/metrics");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"threads\""));
        assertTrue(output.contains("\"active\""));
    }

    // =========================================================================
    // Default/Root Endpoint Tests
    // =========================================================================

    @Test
    @DisplayName("GET /api/ returns API overview")
    void testGetApiOverview() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"api\""));
        assertTrue(output.contains("\"endpoints\""));
    }

    @Test
    @DisplayName("GET /api (null pathInfo) returns API overview")
    void testGetApiOverviewNullPath() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn(null);

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"api\""));
    }

    @Test
    @DisplayName("GET /api/unknown returns API overview (fallback)")
    void testUnknownEndpointFallback() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/unknown");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("\"api\""));
        assertTrue(output.contains("\"endpoints\""));
    }

    // =========================================================================
    // CORS and Headers Tests
    // =========================================================================

    @Test
    @DisplayName("API responses include CORS header")
    void testCorsHeader() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getPathInfo()).thenReturn("/status");

        servlet.doGet(request, response);

        verify(response).setHeader("Access-Control-Allow-Origin", "*");
    }

    // =========================================================================
    // Servlet Info Test
    // =========================================================================

    @Test
    @DisplayName("getServletInfo returns descriptive string")
    void testGetServletInfo() {
        String info = servlet.getServletInfo();
        assertNotNull(info);
        assertTrue(info.contains("ApiServlet"));
    }
}

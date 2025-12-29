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
 * Unit tests for HelloServlet.
 *
 * These tests verify the servlet's behavior and are executed
 * during the CI/CD pipeline's test stage.
 *
 * Test results are reported in GitLab merge requests via JUnit XML reports.
 *
 * @author GitLab SPA Project
 * @version 1.0.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("HelloServlet Tests")
class HelloServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    private HelloServlet servlet;
    private StringWriter stringWriter;
    private PrintWriter printWriter;

    @BeforeEach
    void setUp() throws Exception {
        servlet = new HelloServlet();
        stringWriter = new StringWriter();
        printWriter = new PrintWriter(stringWriter);
    }

    // =========================================================================
    // generateGreeting() Tests
    // =========================================================================

    @Test
    @DisplayName("generateGreeting returns 'Hello, World!' for null name")
    void testGenerateGreetingWithNullName() {
        String result = servlet.generateGreeting(null);
        assertEquals("Hello, World!", result);
    }

    @Test
    @DisplayName("generateGreeting returns 'Hello, World!' for empty name")
    void testGenerateGreetingWithEmptyName() {
        String result = servlet.generateGreeting("");
        assertEquals("Hello, World!", result);
    }

    @Test
    @DisplayName("generateGreeting returns 'Hello, World!' for whitespace name")
    void testGenerateGreetingWithWhitespaceName() {
        String result = servlet.generateGreeting("   ");
        assertEquals("Hello, World!", result);
    }

    @Test
    @DisplayName("generateGreeting returns personalized greeting for valid name")
    void testGenerateGreetingWithValidName() {
        String result = servlet.generateGreeting("Developer");
        assertEquals("Hello, Developer!", result);
    }

    @Test
    @DisplayName("generateGreeting handles special characters in name")
    void testGenerateGreetingWithSpecialCharacters() {
        String result = servlet.generateGreeting("John Doe");
        assertEquals("Hello, John Doe!", result);
    }

    // =========================================================================
    // getCurrentTimestamp() Tests
    // =========================================================================

    @Test
    @DisplayName("getCurrentTimestamp returns non-null value")
    void testGetCurrentTimestampNotNull() {
        String timestamp = servlet.getCurrentTimestamp();
        assertNotNull(timestamp);
    }

    @Test
    @DisplayName("getCurrentTimestamp returns correctly formatted timestamp")
    void testGetCurrentTimestampFormat() {
        String timestamp = servlet.getCurrentTimestamp();
        // Format: yyyy-MM-dd HH:mm:ss
        assertTrue(timestamp.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}"),
                "Timestamp should match format yyyy-MM-dd HH:mm:ss");
    }

    // =========================================================================
    // getServletInfo() Tests
    // =========================================================================

    @Test
    @DisplayName("getServletInfo returns descriptive string")
    void testGetServletInfo() {
        String info = servlet.getServletInfo();
        assertNotNull(info);
        assertTrue(info.contains("HelloServlet"));
    }

    // =========================================================================
    // doGet() Tests
    // =========================================================================

    @Test
    @DisplayName("doGet sets correct content type")
    void testDoGetSetsContentType() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getParameter("name")).thenReturn(null);

        servlet.doGet(request, response);

        verify(response).setContentType("text/html;charset=UTF-8");
    }

    @Test
    @DisplayName("doGet generates HTML response without name parameter")
    void testDoGetWithoutNameParameter() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getParameter("name")).thenReturn(null);

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("<!DOCTYPE html>"));
        assertTrue(output.contains("Hello, World!"));
    }

    @Test
    @DisplayName("doGet generates personalized HTML response with name parameter")
    void testDoGetWithNameParameter() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getParameter("name")).thenReturn("GitLab");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("Hello, GitLab!"));
    }

    @Test
    @DisplayName("doGet escapes HTML special characters in name")
    void testDoGetEscapesHtml() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getParameter("name")).thenReturn("<script>alert('xss')</script>");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertFalse(output.contains("<script>"), "Script tags should be escaped");
        assertTrue(output.contains("&lt;script&gt;"), "Script tags should be HTML encoded");
    }

    // =========================================================================
    // doPost() Tests
    // =========================================================================

    @Test
    @DisplayName("doPost delegates to doGet")
    void testDoPostDelegatesToDoGet() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getParameter("name")).thenReturn("PostTest");

        servlet.doPost(request, response);
        printWriter.flush();

        String output = stringWriter.toString();
        assertTrue(output.contains("Hello, PostTest!"));
    }

    // =========================================================================
    // Integration-style Tests
    // =========================================================================

    @Test
    @DisplayName("Complete request-response cycle works correctly")
    void testCompleteRequestResponseCycle() throws Exception {
        when(response.getWriter()).thenReturn(printWriter);
        when(request.getParameter("name")).thenReturn("Integration");

        servlet.doGet(request, response);
        printWriter.flush();

        String output = stringWriter.toString();

        // Verify HTML structure
        assertTrue(output.contains("<!DOCTYPE html>"));
        assertTrue(output.contains("<html"));
        assertTrue(output.contains("</html>"));

        // Verify content
        assertTrue(output.contains("Hello, Integration!"));
        assertTrue(output.contains("Server Time:"));

        // Verify CSS reference
        assertTrue(output.contains("css/style.css"));
    }
}

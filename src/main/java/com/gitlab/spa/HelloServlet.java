package com.gitlab.spa;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * HelloServlet - Main servlet for the Java SPA application.
 *
 * This servlet handles requests to the /hello endpoint and returns
 * a simple greeting message. It demonstrates basic servlet functionality
 * for the GitLab CI/CD pipeline project.
 *
 * @author GitLab SPA Project
 * @version 1.0.0
 */
@WebServlet(name = "HelloServlet", urlPatterns = {"/hello", "/greeting"})
public class HelloServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Handles GET requests to the servlet.
     * Returns a greeting message with the current timestamp.
     *
     * @param request  The HTTP request object
     * @param response The HTTP response object
     * @throws ServletException If a servlet-specific error occurs
     * @throws IOException      If an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set response content type
        response.setContentType("text/html;charset=UTF-8");

        // Get optional name parameter
        String name = request.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            name = "World";
        }

        // Generate response
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("    <meta charset='UTF-8'>");
            out.println("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("    <title>Hello from Java SPA</title>");
            out.println("    <link rel='stylesheet' href='css/style.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println("    <div class='container'>");
            out.println("        <h1>Hello, " + escapeHtml(name) + "!</h1>");
            out.println("        <p class='timestamp'>Server Time: " + getCurrentTimestamp() + "</p>");
            out.println("        <p class='info'>This response is from the HelloServlet.</p>");
            out.println("        <div class='links'>");
            out.println("            <a href='/'>Home</a>");
            out.println("            <a href='/api/status'>API Status</a>");
            out.println("            <a href='/api/info'>API Info</a>");
            out.println("        </div>");
            out.println("    </div>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    /**
     * Handles POST requests to the servlet.
     * Delegates to doGet for simplicity.
     *
     * @param request  The HTTP request object
     * @param response The HTTP response object
     * @throws ServletException If a servlet-specific error occurs
     * @throws IOException      If an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    /**
     * Returns servlet information.
     *
     * @return A string describing the servlet
     */
    @Override
    public String getServletInfo() {
        return "HelloServlet - Java SPA GitLab Project";
    }

    /**
     * Gets the current timestamp as a formatted string.
     *
     * @return The formatted current timestamp
     */
    public String getCurrentTimestamp() {
        return LocalDateTime.now().format(formatter);
    }

    /**
     * Escapes HTML special characters to prevent XSS attacks.
     *
     * @param input The input string to escape
     * @return The escaped string
     */
    private String escapeHtml(String input) {
        if (input == null) {
            return "";
        }
        return input
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }

    /**
     * Generates a greeting message.
     * This method is public for testing purposes.
     *
     * @param name The name to greet
     * @return The greeting message
     */
    public String generateGreeting(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Hello, World!";
        }
        return "Hello, " + name + "!";
    }
}

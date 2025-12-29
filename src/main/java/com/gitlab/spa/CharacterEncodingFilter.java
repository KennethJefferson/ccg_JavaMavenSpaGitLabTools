package com.gitlab.spa;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import java.io.IOException;

/**
 * CharacterEncodingFilter - Sets UTF-8 encoding for all requests and responses.
 *
 * This filter ensures consistent character encoding across the application,
 * preventing character encoding issues with international characters.
 *
 * @author GitLab SPA Project
 * @version 1.0.0
 */
@WebFilter(filterName = "CharacterEncodingFilter", urlPatterns = {"/*"})
public class CharacterEncodingFilter implements Filter {

    private String encoding = "UTF-8";

    /**
     * Initializes the filter with configuration parameters.
     *
     * @param filterConfig The filter configuration
     * @throws ServletException If initialization fails
     */
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        String configuredEncoding = filterConfig.getInitParameter("encoding");
        if (configuredEncoding != null && !configuredEncoding.isEmpty()) {
            this.encoding = configuredEncoding;
        }
    }

    /**
     * Filters requests to set character encoding.
     *
     * @param request  The servlet request
     * @param response The servlet response
     * @param chain    The filter chain
     * @throws IOException      If an I/O error occurs
     * @throws ServletException If a servlet error occurs
     */
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        // Set request encoding
        if (request.getCharacterEncoding() == null) {
            request.setCharacterEncoding(encoding);
        }

        // Set response encoding
        response.setCharacterEncoding(encoding);

        // Continue the filter chain
        chain.doFilter(request, response);
    }

    /**
     * Cleans up filter resources.
     */
    @Override
    public void destroy() {
        // No cleanup required
    }
}

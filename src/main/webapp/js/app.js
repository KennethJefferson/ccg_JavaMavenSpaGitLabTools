/**
 * Java Maven SPA - GitLab Tools Demo
 * Main JavaScript Application
 *
 * This script handles:
 * - API status widget updates
 * - Dynamic content loading
 * - User interactions
 */

// =============================================================================
// Configuration
// =============================================================================
const CONFIG = {
    apiBaseUrl: '/api',
    refreshInterval: 30000, // 30 seconds
    animationDuration: 300
};

// =============================================================================
// DOM Ready Handler
// =============================================================================
document.addEventListener('DOMContentLoaded', function() {
    console.log('Java Maven SPA initialized');

    // Initialize components
    initApiStatusWidget();
    initNavigation();

    // Set up periodic refresh
    setInterval(refreshApiStatus, CONFIG.refreshInterval);
});

// =============================================================================
// API Status Widget
// =============================================================================
function initApiStatusWidget() {
    const statusContainer = document.getElementById('api-status');
    if (statusContainer) {
        fetchApiStatus();
    }
}

async function fetchApiStatus() {
    const statusContainer = document.getElementById('api-status');
    if (!statusContainer) return;

    try {
        const response = await fetch(`${CONFIG.apiBaseUrl}/status`);
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }
        const data = await response.json();
        renderApiStatus(data);
    } catch (error) {
        console.error('Failed to fetch API status:', error);
        renderApiError(error);
    }
}

function renderApiStatus(data) {
    const statusContainer = document.getElementById('api-status');
    if (!statusContainer) return;

    statusContainer.classList.remove('loading');

    const statusHtml = `
        <div class="status-item">
            <span class="status-label">Status</span>
            <span class="status-value">
                <span class="status-badge ${data.status === 'UP' ? 'up' : 'down'}">
                    ${data.status}
                </span>
            </span>
        </div>
        <div class="status-item">
            <span class="status-label">Application</span>
            <span class="status-value">${data.application || 'N/A'}</span>
        </div>
        <div class="status-item">
            <span class="status-label">Version</span>
            <span class="status-value">${data.version || 'N/A'}</span>
        </div>
        <div class="status-item">
            <span class="status-label">Server Time</span>
            <span class="status-value">${data.timestamp || 'N/A'}</span>
        </div>
        ${data.server ? `
        <div class="status-item">
            <span class="status-label">Java Version</span>
            <span class="status-value">${data.server.javaVersion || 'N/A'}</span>
        </div>
        <div class="status-item">
            <span class="status-label">OS</span>
            <span class="status-value">${data.server.osName || 'N/A'} (${data.server.osArch || ''})</span>
        </div>
        ` : ''}
    `;

    statusContainer.innerHTML = statusHtml;
}

function renderApiError(error) {
    const statusContainer = document.getElementById('api-status');
    if (!statusContainer) return;

    statusContainer.classList.remove('loading');
    statusContainer.innerHTML = `
        <div class="status-item">
            <span class="status-label">Status</span>
            <span class="status-value">
                <span class="status-badge down">ERROR</span>
            </span>
        </div>
        <div class="status-item">
            <span class="status-label">Message</span>
            <span class="status-value">${error.message || 'Failed to connect to API'}</span>
        </div>
    `;
}

function refreshApiStatus() {
    console.log('Refreshing API status...');
    fetchApiStatus();
}

// =============================================================================
// Navigation
// =============================================================================
function initNavigation() {
    const navLinks = document.querySelectorAll('.nav-link');
    navLinks.forEach(link => {
        link.addEventListener('click', function(e) {
            // Allow default navigation for now
            // Can be enhanced for SPA routing
        });
    });
}

// =============================================================================
// Utility Functions
// =============================================================================

/**
 * Formats a date string for display
 * @param {string} dateString - ISO date string
 * @returns {string} Formatted date
 */
function formatDate(dateString) {
    const date = new Date(dateString);
    return date.toLocaleString();
}

/**
 * Debounces a function call
 * @param {Function} func - Function to debounce
 * @param {number} wait - Wait time in ms
 * @returns {Function} Debounced function
 */
function debounce(func, wait) {
    let timeout;
    return function executedFunction(...args) {
        const later = () => {
            clearTimeout(timeout);
            func(...args);
        };
        clearTimeout(timeout);
        timeout = setTimeout(later, wait);
    };
}

/**
 * Makes an API request with error handling
 * @param {string} endpoint - API endpoint
 * @param {Object} options - Fetch options
 * @returns {Promise} Response data
 */
async function apiRequest(endpoint, options = {}) {
    const url = `${CONFIG.apiBaseUrl}${endpoint}`;

    const defaultOptions = {
        headers: {
            'Content-Type': 'application/json',
            'Accept': 'application/json'
        }
    };

    const mergedOptions = { ...defaultOptions, ...options };

    try {
        const response = await fetch(url, mergedOptions);

        if (!response.ok) {
            throw new Error(`API error: ${response.status} ${response.statusText}`);
        }

        return await response.json();
    } catch (error) {
        console.error(`API request failed: ${endpoint}`, error);
        throw error;
    }
}

// =============================================================================
// Health Check (for Kubernetes)
// =============================================================================

/**
 * Performs a health check against the API
 * @returns {Promise<boolean>} True if healthy
 */
async function healthCheck() {
    try {
        const data = await apiRequest('/health');
        return data.status === 'healthy';
    } catch {
        return false;
    }
}

// =============================================================================
// Export for testing (if using modules)
// =============================================================================
if (typeof module !== 'undefined' && module.exports) {
    module.exports = {
        fetchApiStatus,
        healthCheck,
        apiRequest,
        formatDate,
        debounce
    };
}

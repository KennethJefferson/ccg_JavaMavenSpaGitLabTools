<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error</title>
    <link rel="stylesheet" href="/css/style.css">
    <style>
        .error-container {
            min-height: 80vh;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            text-align: center;
            padding: 2rem;
        }
        .error-icon {
            font-size: 6rem;
            margin-bottom: 1rem;
        }
        .error-title {
            font-size: 2rem;
            color: #24292f;
            margin: 0 0 1rem;
        }
        .error-message {
            font-size: 1.1rem;
            color: #57606a;
            margin: 0 0 2rem;
            max-width: 500px;
        }
        .error-details {
            background-color: #f6f8fa;
            border: 1px solid #d0d7de;
            border-radius: 8px;
            padding: 1rem;
            max-width: 600px;
            text-align: left;
            font-family: monospace;
            font-size: 0.9rem;
            margin-bottom: 2rem;
            overflow-x: auto;
        }
        .error-actions {
            display: flex;
            gap: 1rem;
        }
    </style>
</head>
<body>
    <div class="error-container">
        <div class="error-icon">⚠️</div>
        <h1 class="error-title">An Error Occurred</h1>
        <p class="error-message">
            We apologize for the inconvenience. An unexpected error has occurred while processing your request.
        </p>

        <c:if test="${pageContext.errorData.statusCode != null}">
            <div class="error-details">
                <strong>Status Code:</strong> ${pageContext.errorData.statusCode}<br>
                <strong>Request URI:</strong> ${pageContext.errorData.requestURI}<br>
                <c:if test="${exception != null}">
                    <strong>Exception:</strong> ${exception.class.name}<br>
                    <strong>Message:</strong> ${exception.message}
                </c:if>
            </div>
        </c:if>

        <div class="error-actions">
            <a href="/" class="btn btn-primary">Go Home</a>
            <a href="javascript:history.back()" class="btn btn-secondary">Go Back</a>
        </div>
    </div>
</body>
</html>

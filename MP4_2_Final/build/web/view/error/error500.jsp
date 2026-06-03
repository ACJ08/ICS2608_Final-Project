<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>500 Internal Server Error - EDUGRADE</title>
     <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/view/error-pages.css">
    <style>
        .error-container {
            border-left: 4px solid #e74c3c;
        }
        
    </style>
</head>
<body>
    <!-- Header Section -->
    <header>
        <div class="container">
            <p class = "header-text"><%=application.getInitParameter("subject")%> | <%=application.getInitParameter("section")%> | <%=application.getInitParameter("member1_lastName")%>, <%=application.getInitParameter("member1_firstName")%> & <%=application.getInitParameter("member2_lastName")%>, <%=application.getInitParameter("member2_firstName")%></p>
        </div>
    </header>
    <div class="error-container">
        <div class="error-content">
            <h1>500 Internal Server Error</h1>
            <p class = "text">Our servers are experiencing some technical difficulties. We're working on fixing the issue. Please try again later.</p>
            <button onclick="window.history.back()" class="back-button">Back</button>
        </div>
        <div class="error-image">
            <img src="https://i.imgur.com/AiOtJrb.png" alt="Dizzy Owl">
        </div>
    </div>
    <!-- Footer Section -->
    <footer>
        <div class="container">
            <p>MP4 | <span id="current-date-time"><%= application.getAttribute("date") %></span></p>
        </div>
    </footer>
</body>
</html>


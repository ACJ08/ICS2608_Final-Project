<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>404 Not Found - EDUGRADE</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/view/error-pages.css">

    <style>  
        .error-container {
            border-left: 4px solid #3498db;
        }
    </style>
</head>
<body>
    
     <!-- Header Section -->
    <header>
        <div class="container">
            <p class><%=application.getInitParameter("subject")%> | <%=application.getInitParameter("section")%> | <%=application.getInitParameter("member1_lastName")%>, <%=application.getInitParameter("member1_firstName")%> & <%=application.getInitParameter("member2_lastName")%>, <%=application.getInitParameter("member2_firstName")%></p>
        </div>
    </header>
    
    <div class="error-container">
        <div class="error-content">
            <h1>404 Page Not Found</h1>
            <p class ="text">The page you're looking for doesn't exist or has been moved. Let's get you back on track.</p>
            <button onclick="window.history.back()" class="back-button">Back</button>
        </div>
        <div class="error-image">
            <img src="https://imgur.com/8410pMf.png" alt="Searching Owl">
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


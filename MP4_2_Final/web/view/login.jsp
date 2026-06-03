<%-- 
    Document   : login
    Created on : Nov 30, 2024, 11:26:48 AM
    Author     : Predetor
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<% 
        response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate, max-age=0");
        response.setHeader("Pragma", "no-cache");
        response.setHeader("Expires", "0");
        
        session = request.getSession(false);
        if (session != null) session.invalidate();
%>
<!DOCTYPE html>
<html lang="en" id = "login-page">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>EDUGRADE - Login</title>
    <link rel="stylesheet" href="tech-theme.css">
</head>
<body>
    <header class="sticky-nav">
        <div class="container nav-container">
            <p><%=application.getInitParameter("subject")%> | <%=application.getInitParameter("section")%> | <%=application.getInitParameter("member1_lastName")%>, <%=application.getInitParameter("member1_firstName")%> & <%=application.getInitParameter("member2_lastName")%>, <%=application.getInitParameter("member2_firstName")%></p>
        </div>
    </header>
    
    <div class="login-wrapper">
       <div class="login-left">
            <div class="logo-title-container">
                <img src="https://i.imgur.com/pVlDFd4.png" alt="EDUGRADE Logo" class="login-logo">
                <div class="login-text">
                    <h1 class="login-title">EDUGRADE</h1>
                    <p class="login-subtitle">Log in to your account</p>
                </div>
            </div>
        </div>
        <div class="login-right">
            <form method="post" action="${pageContext.request.contextPath}/LogInServlet" class="login-form">
                <div class="form-group">
                    <label for="username">Username:</label>
                    <input type="text" id="username" name="username" placeholder="Enter your username" required>
                </div>
                <div class="form-group">
                    <label for="password">Password:</label>
                    <input type="password" id="password" name="password" placeholder="Enter your password" required>
                </div>
                <input type="submit" value="Log In" class="login_btn">
            </form>
            <a href="landingPage.jsp" class="return-home">Return Home</a>
        </div>
    </div>
    
    <footer class="footer">
        <div class="container">
            <p>MP4 | <span id="current-date-time"><%= application.getAttribute("date") %></span></p>
        </div>
    </footer>
</body>
</html>
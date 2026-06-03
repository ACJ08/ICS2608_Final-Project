<%-- 
    Document   : student-dashboard
    Created on : Nov 30, 2024, 1:00:32 PM
    Author     : Predetor
--%>

<%-- File: student-dashboard.jsp --%>
<%-- Description: Updated student dashboard with modified color scheme and universal header/footer --%>

<%@ page import="java.util.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Dashboard - EDUGRADE</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/view/tech-theme.css">
</head>
<body>
    <%
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("../error/error403.jsp");
            return;
        }
    %>

    <header>
        <div class="container">
            <div class="header-container">
                <div class="logo-title-container">
                    <img src="https://static.wixstatic.com/media/adbc13_20979e92edf842849a787d22afdef6c9~mv2.png/v1/fill/w_104,h_112,al_c,q_85,usm_0.66_1.00_0.01,enc_auto/adbc13_20979e92edf842849a787d22afdef6c9~mv2.png" alt="EDUGRADE Logo" class="logo">
                    <h1 class="site-title">EDUGRADE</h1>
                </div>
                <p class="course-info"><%=application.getInitParameter("subject")%> | <%=application.getInitParameter("section")%> | <%=application.getInitParameter("member1_lastName")%>, <%=application.getInitParameter("member1_firstName")%> & <%=application.getInitParameter("member2_lastName")%>, <%=application.getInitParameter("member2_firstName")%></p>
            <form action="LogoutServlet" method="post" style="display: inline;">
                <button type="submit" class="button">Logout</button>
            </form>
            </div>
        </div>
    </header>

    <main class="container">
        <h1 class="section-title">Student Dashboard</h1>
        <h2 class="subsection-title">Welcome, ${username}!</h2>

        <section class="card">
            <h3 class="subsection-title">Your Grades</h3>
            <c:choose>
                <c:when test="${not empty grades}">
                    <table>
                        <thead>
                            <tr>
                                <th>Subject Name</th>
                                <th>Description</th>
                                <th>Lec Units</th>
                                <th>Lab Units</th>
                                <th>Prelims</th>
                                <th>Finals</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="grade" items="${grades}">
                                <tr>
                                    <td>${grade.subjectName}</td>
                                    <td>${grade.description}</td>
                                    <td>${grade.lecUnits}</td>
                                    <td>${grade.labUnits}</td>
                                    <td>${grade.prelims}</td>
                                    <td>${grade.finals}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:when>
                <c:otherwise>
                    <p>No grades available for you at this time.</p>
                </c:otherwise>
            </c:choose>
        </section>
    </main>

    <footer class="footer">
        <div class="container">
            <p>MP4 | <span id="current-date-time"><%= application.getAttribute("date") %></span></p>
        </div>
    </footer>

</body>
</html>

<%-- File: professor-dashboard.jsp --%>
<%-- Description: Updated professor dashboard with modified layout and color scheme --%>

<%@page import="java.util.Map"%>
<%@page import="java.util.List"%>
<%@page import="model.GradeManager.GradeEntry"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Professor Dashboard - EDUGRADE</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/view/tech-theme.css">
    <style>
    </style>
    <script>
        // Store the scroll position before submitting the form
        document.addEventListener("submit", function() {
            sessionStorage.setItem("scrollPos", window.scrollY);
        });

        // Restore the scroll position after page reload
        window.onload = function() {
            var scrollPos = sessionStorage.getItem("scrollPos");
            if (scrollPos) {
                window.scrollTo(0, scrollPos);
            }
        };
    </script>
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
<header class="sticky-nav">
    <div class="container nav-container">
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
        <h1 class="professor-header">Professor's Dashboard</h1>
        <h2 class="subsection-title">Welcome, Professor ${username}!</h2>

        <section class="card">
            <h3 class="subsection-title">Subjects You Teach</h3>
            <ul class="subject-list">
                <c:forEach var="subject" items="${subjects}">
                    <li>${subject}</li>
                </c:forEach>
            </ul>
        </section>

        <section class="card">
            <h3 class="subsection-title">Student Grades Grouped by Subject</h3>

            <%
                Map<String, List<GradeEntry>> gradesGroupedBySubject = (Map<String, List<GradeEntry>>) request.getAttribute("gradesGroupedBySubject");
                if (gradesGroupedBySubject != null) {
                    for (Map.Entry<String, List<GradeEntry>> subjectEntry : gradesGroupedBySubject.entrySet()) {
                        String subjectName = subjectEntry.getKey();
                        List<GradeEntry> gradeEntries = subjectEntry.getValue();
            %>
                <h4 class="subject-heading">Grades for Subject: <%= subjectName %></h4>
                <div class="table-responsive">
                    <table class="grade-table">
                        <thead>
                            <tr>
                                <th>Student Username</th>
                                <th>Prelims</th>
                                <th>Finals</th>
                                <th class ="modify-column">Modify</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                for (GradeEntry grade : gradeEntries) {
                            %>
                            <tr>
                                <td><%= grade.getStudentUsername() %></td>
                                <td><%= grade.getPrelims() %></td>
                                <td><%= grade.getFinals() %></td>
                                <td>
                                    <form action="ProfessorDashboardServlet" method="post" class="grade-form">
                                        <input type="hidden" name="studentUsername" value="<%= grade.getStudentUsername() %>">
                                        <input type="hidden" name="subjectName" value="<%= grade.getSubjectName() %>">
                                        <div class="grade-inputs">
                                            <input type="number" name="prelims" value="<%= grade.getPrelims() %>" required>
                                            <input type="number" name="finals" value="<%= grade.getFinals() %>" required>
                                        </div>
                                        <button type="submit" class="button update-button">Update</button>
                                    </form>
                                </td>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            <%      }
                } else {
            %>
                <p>No grades available for your students at this time.</p>
            <% } %>
        </section>
    </main>

    <footer class="footer">
        <div class="container">
            <p>MP4 | <span id="current-date-time"><%= application.getAttribute("date") %></span></p>
        </div>
    </footer>
</body>
</html>
<%-- File: landingPage.jsp --%>
<%-- Description: Updated landing page with modified header, footer, and color scheme --%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="javax.servlet.http.HttpSession" %>
<%
    session = request.getSession(false);
    if (session != null && session.getAttribute("role") != null) {
        String userRole = (String) session.getAttribute("role");

        if ("student".equals(userRole)) {
            response.sendRedirect("StudentDashboardServlet");
            return;
        } else if ("professor".equals(userRole)) {
            response.sendRedirect("ProfessorDashboardServlet");
            return;
        }
    } 
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>EDUGRADE - Empowering Education</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/view/tech-theme.css">
    <link href="https://fonts.googleapis.com/css2?family=Fahkwang:wght@300;400;700&display=swap" rel="stylesheet">
</head>
<body>
    <header class="sticky-nav">
    <div class="container nav-container">
        <div class="header-container">
            <div class="logo-title-container">
                <img src= "https://i.imgur.com/pVlDFd4.png" alt="EDUGRADE Logo" class="logo">
                <h1 class="site-title">EDUGRADE</h1>
            </div>
            <p class="course-info"><%=application.getInitParameter("subject")%> | <%=application.getInitParameter("section")%> | <%=application.getInitParameter("member1_lastName")%>, <%=application.getInitParameter("member1_firstName")%> & <%=application.getInitParameter("member2_lastName")%>, <%=application.getInitParameter("member2_firstName")%></p>
            <a href="/MP4_2_Final/view/login.jsp" class="button login-button">Log In</a>
        </div>
    </div>
</header>
        
    <main>
        <section id="home" class="hero">
            <div class="container">
                <p class="hero-subtitle">Empowering Education</p>
                <h1 class="hero-title">Grading Made Easy</h1>
                <img src="https://static.wixstatic.com/media/11062b_15539e28290544d39fb7dc96607c2fcc~mv2_d_5400_3601_s_4_2.jpg/v1/fill/w_1751,h_812,al_c,q_85,usm_0.66_1.00_0.01,enc_auto/11062b_15539e28290544d39fb7dc96607c2fcc~mv2_d_5400_3601_s_4_2.jpg" alt="Grading System Illustration" class="hero-image">
            </div>
        </section>

        <section id="how-it-works" class="how-it-works">
            <div class="container">
                <h2 class="section-title">How It Works</h2>
                <div class="flex-container">
                    <div class="text-container">
                        <h3 class="subsection-title">Simple Process</h3>
                        <p>EDUGRADE is a user-friendly grading system that enables teachers to efficiently compute and manage student grades. Students can conveniently access the platform to view their grades, ensuring transparency and ease of use for both educators and learners.</p>
                    </div>
                    <div class="video-container">
                        <video width="100%" autoplay loop muted playsinline>
                            <source src="https://video.wixstatic.com/video/11062b_1cc774bf94324bc3a7ecd1c154047cc3/1080p/mp4/file.mp4" type="video/mp4">
                            Your browser does not support the video tag.
                        </video>
                    </div>
                </div>
            </div>
        </section>

        <section id="testimonials" class="testimonials">
            <div class="container">
                <h2 class="section-title">Testimonials</h2>
                <div class="testimonial">
                    <img src="https://static.wixstatic.com/media/adbc13_e89f11b382184d1ab544c87f491e3f65~mv2.jpg/v1/fill/w_369,h_553,al_c,q_80,usm_0.66_1.00_0.01,enc_auto/adbc13_e89f11b382184d1ab544c87f491e3f65~mv2.jpg" alt="Mathematics Professor" class="testimonial-image">
                    <div class="testimonial-content">
                        <h3>Dr. Max Fincher, College Mathematics Professor</h3>
                        <p>"EDUGRADE has revolutionized the way I manage grades. It's efficient and user-friendly!"</p>
                    </div>
                </div>
                <div class="testimonial">
                    <img src="https://static.wixstatic.com/media/adbc13_71934e267c4b4ef6809bf40edcfe5b06~mv2.jpg/v1/crop/x_445,y_0,w_1371,h_1996/fill/w_356,h_517,al_c,q_80,usm_0.66_1.00_0.01,enc_auto/student_edited.jpg" alt="Computer Science Student" class="testimonial-image">
                    <div class="testimonial-content">
                        <h3>Carlo Reyes, Computer Science Student</h3>
                        <p>"I love how easy it is to check my grades. EDUGRADE has made my academic life much more organized."</p>
                    </div>
                </div>
                <div class="testimonial">
                    <img src="https://static.wixstatic.com/media/adbc13_f59876eef32b4044b5404bfeabbb5cda~mv2.jpg/v1/fill/w_356,h_502,al_c,q_80,usm_0.66_1.00_0.01,enc_auto/adbc13_f59876eef32b4044b5404bfeabbb5cda~mv2.jpg" alt="College Dean" class="testimonial-image">
                    <div class="testimonial-content">
                        <h3>Prof. Carla Dela Cruz, College Dean</h3>
                        <p>"EDUGRADE has improved the overall grading process in our college. It's a game-changer!"</p>
                    </div>
                </div>
            </div>
        </section>

        <section id="about-us" class="about-us">
            <div class="container">
                <h2 class="section-title">About Us</h2>
                 <p class="about-description">We are inspired to create a Grading System Web App to improve efficiency, transparency, and accessibility for students and teachers.</p>
                <div class="about-content">
                    <div class="team-member">
                        <img src="https://static.wixstatic.com/media/adbc13_5fe071b3d92d4f05ab65ec6ddf0559fb~mv2.jpg/v1/fill/w_540,h_720,al_c,lg_1,q_85,enc_auto/adbc13_5fe071b3d92d4f05ab65ec6ddf0559fb~mv2.jpg" alt="Carol" class="team-member-image">
                        <h3>Carol</h3>
                        <p>2nd-year Computer Science student with a focus on user experience and interface design.</p>
                    </div>
                    <div class="team-member">
                        <img src="https://static.wixstatic.com/media/adbc13_6cc1d8df17354278be46924cd7ab1327~mv2.jpg/v1/fill/w_587,h_720,al_c,lg_1,q_85,enc_auto/adbc13_6cc1d8df17354278be46924cd7ab1327~mv2.jpg" alt="Josh" class="team-member-image">
                        <h3>Josh</h3>
                        <p>2nd-year Computer Science student with a focus on back-end development and a passion for gaming.</p>
                    </div>
                </div>
               
            </div>
        </section>

        <section id="contact-us" class="contact-us">
            <div class="container">
                <h2 class="section-title">Contact Us</h2>
                <p>Have questions or feedback? We'd love to hear from you! </p>
                <p>annecarol.jonson.cics@ust.edu.ph </p>
                <p>joshuauriel.udal.cics@ust.edu.ph </p>
                <a href="mailto:info@edugrade.com" class="button">Email Us</a>
            </div>
        </section>
    </main>

    <footer class="footer">
        <div class="container">
            <p>MP4 | <span id="current-date-time"><%= application.getAttribute("date") %></span></p>
        </div>
    </footer>

</body>
</html>
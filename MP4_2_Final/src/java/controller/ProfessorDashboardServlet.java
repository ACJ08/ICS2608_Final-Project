/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import model.GradeManager;
/**
 *
 * @author Predetor
 */
@WebServlet(name = "ProfessorDashboardServlet", urlPatterns = {"/ProfessorDashboardServlet"})
public class ProfessorDashboardServlet extends HttpServlet {
    private GradeManager gradeManager;
    
    @Override
    public void init() throws ServletException {
        // Retrieve the GradeManager from the ServletContext
        gradeManager = (GradeManager) getServletContext().getAttribute("gradeManager");
        
        if (gradeManager == null) {
            // If for some reason it's null, you can reinitialize it
            gradeManager = new GradeManager();
            gradeManager.initializeData();
        
        }
    }
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ProfessorDashboardServlet</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ProfessorDashboardServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            // Redirect to login page if session is invalid
            response.sendRedirect("view/error/error403.jsp");
            return;
        }
        
        // Get professor data from session, get their subjects, grades, etc.
        session = request.getSession(false);
        String professorUsername = (String) session.getAttribute("username");

        // Get the subjects taught by the professor
        List<String> subjects = gradeManager.subjectsByProfessor.getOrDefault(professorUsername, Collections.emptyList());
        
        // Group grades by subject for the professor's subjects
        Map<String, List<GradeManager.GradeEntry>> gradesGroupedBySubject = new HashMap<>();
        
        // Populate the map with grades grouped by subject
        for (String subject : subjects) {
            for (GradeManager.GradeEntry grade : gradeManager.getGradesForSubject(professorUsername, subject)) {
                gradesGroupedBySubject.putIfAbsent(subject, new ArrayList<>());
                gradesGroupedBySubject.get(subject).add(grade);
            }
        }

        // Get grades for each student in the professor's subjects
        Map<String, List<GradeManager.GradeEntry>> gradesByStudent = new HashMap<>();
        for (String subject : subjects) {
            for (GradeManager.GradeEntry grade : gradeManager.getGradesForSubject(professorUsername, subject)) {
                gradesByStudent.putIfAbsent(grade.getStudentUsername(), new ArrayList<>());
                gradesByStudent.get(grade.getStudentUsername()).add(grade);
            }
        }


        request.setAttribute("subjects", subjects);
        request.setAttribute("gradesByStudent", gradesByStudent);
        request.setAttribute("gradesGroupedBySubject", gradesGroupedBySubject);
        
        
        // Forward the request to the JSP page
        request.getRequestDispatcher("view/professor/professorDashboard.jsp").forward(request, response);
        
        /////////////////////////////////////////////////////////
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("error/error403.jsp");
            return;
        }

        String professorUsername = (String) session.getAttribute("username");
        String studentUsername = request.getParameter("studentUsername");
        String subjectName = request.getParameter("subjectName");
        int prelims = Integer.parseInt(request.getParameter("prelims"));
        int finals = Integer.parseInt(request.getParameter("finals"));
        
        // Update the grade in the GradeManager
        gradeManager.updateGrade(studentUsername, subjectName, prelims, finals);

        // Redirect back to GET method to refresh the data in the JSP
        response.sendRedirect("ProfessorDashboardServlet");
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>
    
}

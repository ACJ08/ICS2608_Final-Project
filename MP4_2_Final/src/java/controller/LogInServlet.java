/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.UserAuthenticator;
/**
 *
 * @author Predetor
 */
public class LogInServlet extends HttpServlet {
    private UserAuthenticator userAuthenticator;
    
    @Override
    public void init() throws ServletException {
        super.init();
        userAuthenticator = new UserAuthenticator();
        try {
            userAuthenticator.loadUsersFromCSV(getServletContext().getRealPath("/WEB-INF/users.csv"));
        } catch (IOException e) {
            throw new ServletException("Error loading users", e);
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
            out.println("<title>Servlet LogInServlet</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet LogInServlet at " + request.getContextPath() + "</h1>");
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
        

        processRequest(request, response);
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
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (userAuthenticator.authenticate(username, password)) {
            String role = userAuthenticator.getRole(username);
            
            HttpSession session = request.getSession(true);
            session.setAttribute("username", username);
            session.setAttribute("role", role);
            
            if ("student".equals(role)) {
                response.sendRedirect("StudentDashboardServlet");
            } else if ("professor".equals(role)) {
                response.sendRedirect("ProfessorDashboardServlet");
            }
        } else {
            
            int statusCode = userAuthenticator.validateCredentials(username, password);
            String errorMsg = "";
            switch (statusCode) {
                case 1: 
                    errorMsg = "Invalid username";
                    break;
                case 2:
                    errorMsg = "Invalid password";
                    break;
                default:
                    break;
            }
            request.setAttribute("errorMsg", errorMsg);
            request.getRequestDispatcher("view/error/loginError.jsp").forward(request, response);
        }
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

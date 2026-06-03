/**
 *
 * @author Predetor
 */

package controller.listeners;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.util.Date;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import model.GradeManager;

@WebListener
public class WebServletContextListener implements ServletContextListener {

    private ScheduledExecutorService scheduler;
    
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        
        // Access the ServletContext
        ServletContext context = sce.getServletContext();
        
        // Initialize the GradeManager
        GradeManager gradeManager = new GradeManager();
        gradeManager.initializeData(); // Populate data
        
        // Store it in ServletContext for global access
        context.setAttribute("gradeManager", gradeManager);
        System.out.println("GradeManager initialized.");
        
        scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.scheduleAtFixedRate(() ->
                {context.setAttribute("date", new Date());}, 
                0, 
                1, 
                TimeUnit.SECONDS);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
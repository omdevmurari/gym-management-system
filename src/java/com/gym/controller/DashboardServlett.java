package com.gym.controller;

import com.gym.dao.MemberDAO;
import com.gym.dao.TrainerDAO;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet that serves as the main application dashboard.
 * Fetches total counts and forwards to index.jsp.
 */
@WebServlet({"/dashboard", "/index"})
public class DashboardServlett extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private MemberDAO memberDAO;
    private TrainerDAO trainerDAO;
    
    // --- Configuration for Retry Logic ---
    private static final int MAX_RETRIES = 3;
    private static final long RETRY_DELAY_MS = 2000; // 2 seconds

    @Override
    public void init() throws ServletException {
        this.memberDAO = new MemberDAO();
        this.trainerDAO = new TrainerDAO();
    }
    
    /**
     * Helper method to fetch counts with a retry mechanism.
     */
    private void fetchCountsWithRetry(HttpServletRequest request) throws SQLException {
        int totalMembers = 0;
        int totalTrainers = 0;
        String errorMessage = null;
        boolean success = false;
        
        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                // Attempt to fetch data
                totalMembers = memberDAO.getTotalMemberCount();
                totalTrainers = trainerDAO.getTotalTrainerCount();
                success = true;
                break; // Exit loop on success
            } catch (SQLException e) {
                errorMessage = "Database Error: Could not retrieve counts. Attempt " + attempt + " failed.";
                System.err.println("Dashboard DB Error: " + errorMessage + " - " + e.getMessage());
                
                if (attempt < MAX_RETRIES) {
                    try {
                        // Wait before retrying
                        Thread.sleep(RETRY_DELAY_MS);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                } else {
                    // Last attempt failed
                    throw e; 
                }
            }
        }
        
        // Set attributes regardless of success (0 for count on failure)
        request.setAttribute("totalMembers", totalMembers);
        request.setAttribute("totalTrainers", totalTrainers);
        if (!success) {
            request.setAttribute("errorMessage", "Database Error: Failed after multiple connection attempts.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // Use the retry mechanism before forwarding
            fetchCountsWithRetry(request);

        } catch (SQLException e) {
            // Catches error after all retries fail
            request.setAttribute("errorMessage", "FATAL Database Error: Cannot establish initial connection.");
            System.err.println("Dashboard FATAL Error: " + e.getMessage());
        }

        // Forward to the dashboard view
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
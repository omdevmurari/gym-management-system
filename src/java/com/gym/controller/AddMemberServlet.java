package com.gym.controller;

import com.gym.dao.MemberDAO;
import java.io.IOException;
import java.sql.SQLException; 
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AddMember")
public class AddMemberServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private MemberDAO memberDAO;

    @Override
    public void init() throws ServletException {
        this.memberDAO = new MemberDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Get form parameters
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String plan = request.getParameter("plan");
        
        // *** NEW: Retrieve trainer ID. It comes as a String, so we handle conversion/null. ***
        String trainerIdStr = request.getParameter("trainerId");
        Integer trainerId = null;
        if (trainerIdStr != null && !trainerIdStr.isEmpty() && !trainerIdStr.equals("0")) {
            try {
                trainerId = Integer.parseInt(trainerIdStr);
            } catch (NumberFormatException e) {
                // Ignore if not a number; it will remain null/0
            }
        }
        
        String message = "";
        
        try {
            // 2. Call the DAO method to insert data (now passing trainerId)
            boolean success = memberDAO.addMember(name, email, phone, plan, trainerId);
            
            if (success) {
                message = "Success! Member " + name + " added.";
            } else {
                message = "Error: Failed to insert member.";
            }
        } catch (SQLException e) {
            System.err.println("SQL Error during member addition: " + e.getMessage());
            e.printStackTrace();
            // Specific check for duplicate email constraint
            if (e.getMessage().contains("Duplicate entry") || e.getMessage().contains("UNIQUE constraint failed")) {
                 message = "Database Error: A member with the email '" + email + "' already exists.";
            } else {
                 message = "Database Error: Could not add member.";
            }
        }
        
        // 3. Forward back to the list page to show the result
        request.setAttribute("message", message);
        
        // Use the centralized controller URL to reload the list
        request.getRequestDispatcher("/members").forward(request, response);
    }
}
// Note: This file requires the User.java and UserDAO.java files from the previous plan
package com.gym.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controller to handle user login and authentication requests.
 * Mapped to /login in web.xml.
 */
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // NOTE: You would typically inject/instantiate UserDAO here.

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Just forward to the login form initially
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // This is where you would process the username and password from the form.
        
        String username = request.getParameter("username");
        // String password = request.getParameter("password"); // Not used in this placeholder

        // --- Authentication Placeholder Logic ---
        if ("admin".equals(username)) {
            // Success: In a real app, this would check UserDAO and set a session.
            request.getSession().setAttribute("user", username);
            response.sendRedirect(request.getContextPath() + "/dashboard");
        } else {
            // Failure
            request.setAttribute("message", "Invalid username or password.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
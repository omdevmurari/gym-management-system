package com.gym.controller;

import com.gym.dao.TrainerDAO;
import com.gym.model.Trainer;
import java.io.IOException;
import java.sql.SQLException; 
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Main controller servlet for Trainer operations (CRUD).
 * It is mapped to the base URL "/trainers"
 */
@WebServlet("/trainers") 
public class TrainerControllerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private TrainerDAO trainerDAO;

    @Override
    public void init() throws ServletException {
        this.trainerDAO = new TrainerDAO();
    }
    
    // --- MAIN ROUTING METHODS ---

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        try {
            if ("insert".equals(action)) {
                 insertTrainer(request, response);
            } else if ("update".equals(action)) {
                 updateTrainer(request, response);
            } else {
                 listTrainers(request, response, null);
            }
        } catch (SQLException ex) {
            System.err.println("SQL Error during POST: " + ex.getMessage());
            request.setAttribute("message", "Database Error processing POST request.");
            listTrainers(request, response, ex); 
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        if (action == null) {
            action = "list"; // Default action
        }

        try {
            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "delete":
                    deleteTrainer(request, response);
                    break;
                case "list":
                default:
                    listTrainers(request, response, null);
                    break;
            }
        } catch (SQLException ex) {
            System.err.println("Controller SQL Error (GET): " + ex.getMessage());
            request.setAttribute("message", "A database error occurred.");
            listTrainers(request, response, ex); 
        }
    }
    
// Handles listing and showing the view
    private void listTrainers(HttpServletRequest request, HttpServletResponse response, Exception e)
            throws IOException, ServletException {
        
        if (e != null) {
             request.setAttribute("message", "Error: " + e.getMessage());
        }
        
        try {
            List<Trainer> trainerList = trainerDAO.getAllTrainers();
            request.setAttribute("trainerList", trainerList);
            request.getRequestDispatcher("/listTrainers.jsp").forward(request, response);
            
        } catch (SQLException sqlEx) {
             System.err.println("SQL Error in listTrainers(): " + sqlEx.getMessage());
             request.setAttribute("message", "FATAL: Could not retrieve trainer list.");
             request.getRequestDispatcher("/listTrainers.jsp").forward(request, response);
        }
    }
    
    // Shows the empty form for adding a new trainer
    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/addTrainer.jsp").forward(request, response);
    }
    
    // Shows the pre-filled form for editing an existing trainer
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Trainer existingTrainer = trainerDAO.getTrainerById(id);
            
            if (existingTrainer != null) {
                request.setAttribute("trainer", existingTrainer);
                request.getRequestDispatcher("/editTrainer.jsp").forward(request, response);
            } else {
                 request.setAttribute("message", "Error: Trainer ID " + id + " not found!");
                 listTrainers(request, response, null);
            }
        } catch (NumberFormatException e) {
             request.setAttribute("message", "Error: Invalid Trainer ID format for edit.");
             listTrainers(request, response, e);
        }
    }

    // Handles the INSERT logic
    private void insertTrainer(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        
        String name = request.getParameter("name");
        String specialization = request.getParameter("specialization");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        
        Trainer newTrainer = new Trainer(0, name, specialization, email, phone); // ID 0 is ignored
        
        if (trainerDAO.addTrainer(newTrainer)) {
            request.setAttribute("message", "Success! Trainer " + name + " added.");
        } else {
            request.setAttribute("message", "Error: Failed to add trainer.");
        }
        listTrainers(request, response, null);
    }
    
// Handles the UPDATE logic
    private void updateTrainer(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String specialization = request.getParameter("specialization");
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");
            
            Trainer trainer = new Trainer(id, name, specialization, email, phone); 

            if (trainerDAO.updateTrainer(trainer)) {
                 request.setAttribute("message", "Success! Trainer " + name + " updated.");
            } else {
                 request.setAttribute("message", "Error: Failed to update trainer ID " + id + ".");
            }
        } catch (NumberFormatException e) {
             request.setAttribute("message", "Error: Update failed. Invalid ID or missing form data.");
        }
        
        listTrainers(request, response, null);
    }
    
    // Handles the DELETE logic
    private void deleteTrainer(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            
            if (trainerDAO.deleteTrainer(id)) {
                request.setAttribute("message", "Success! Trainer ID " + id + " deleted.");
            } else {
                request.setAttribute("message", "Error: Failed to delete trainer ID " + id + ".");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("message", "Error: Delete failed. Invalid Trainer ID format.");
        }
        
        listTrainers(request, response, null);
    }
}
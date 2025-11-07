package com.gym.controller;

import com.gym.dao.TrainerDAO;
import com.gym.dao.TrainerAttendanceDAO;
import com.gym.model.Trainer;
import com.gym.model.TrainerAttendance;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controller for handling trainer check-in and check-out logic.
 * Mapped to /trainer-attendance.
 */
@WebServlet("/trainer-attendance")
public class TrainerAttendanceServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private TrainerAttendanceDAO trainerAttendanceDAO;
    private TrainerDAO trainerDAO; // Used to verify trainer ID and get name

    @Override
    public void init() throws ServletException {
        this.trainerAttendanceDAO = new TrainerAttendanceDAO();
        this.trainerDAO = new TrainerDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Forward to the status/check-in page
        request.getRequestDispatcher("/trainerAttendance.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        String trainerIdStr = request.getParameter("trainerId");
        int trainerId = 0;
        String message = null;

        try {
            if (trainerIdStr != null && !trainerIdStr.isEmpty()) {
                trainerId = Integer.parseInt(trainerIdStr);
                Trainer trainer = trainerDAO.getTrainerById(trainerId);

                if (trainer == null) {
                    message = "Error: Trainer ID " + trainerId + " not found.";
                } else if ("checkIn".equals(action)) {
                    message = handleCheckIn(trainerId, trainer.getName());
                } else if ("checkOut".equals(action)) {
                    message = handleCheckOut(trainerId, trainer.getName());
                } else {
                    message = "Error: Invalid action.";
                }
            } else {
                message = "Error: Trainer ID is required.";
            }

        } catch (NumberFormatException | SQLException e) {
            System.err.println("Trainer Attendance Error: " + e.getMessage());
            e.printStackTrace();
            message = "Database Error: Could not process request. Please check logs.";
        }

        request.setAttribute("message", message);
        request.getRequestDispatcher("/trainerAttendance.jsp").forward(request, response);
    }
    
    // --- Helper Methods ---

    private String handleCheckIn(int trainerId, String trainerName) throws SQLException {
        TrainerAttendance latest = trainerAttendanceDAO.getLatestUncheckedOutAttendance(trainerId);

        if (latest != null) {
            return "Error: " + trainerName + " is already clocked in since " + latest.getCheckInTime().toLocalTime() + ".";
        }

        int attendanceId = trainerAttendanceDAO.checkInTrainer(trainerId);
        if (attendanceId > 0) {
            return "Success! " + trainerName + " clocked in at " + LocalDateTime.now().toLocalTime() + ".";
        } else {
            return "Error: Failed to record clock-in.";
        }
    }

    private String handleCheckOut(int trainerId, String trainerName) throws SQLException {
        TrainerAttendance latest = trainerAttendanceDAO.getLatestUncheckedOutAttendance(trainerId);

        if (latest == null) {
            return "Error: " + trainerName + " is not currently clocked in.";
        }

        if (trainerAttendanceDAO.checkOutTrainer(trainerId)) {
            return "Success! " + trainerName + " clocked out at " + LocalDateTime.now().toLocalTime() + ".";
        } else {
            return "Error: Failed to record clock-out.";
        }
    }
}
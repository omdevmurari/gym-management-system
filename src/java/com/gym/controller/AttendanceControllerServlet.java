package com.gym.controller;

import com.gym.dao.AttendanceDAO;
import com.gym.dao.MemberDAO;
import com.gym.model.Attendance;
import com.gym.model.Member;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controller for handling member check-in and check-out logic.
 * Mapped to /attendance.
 */
@WebServlet("/attendance")
public class AttendanceControllerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private AttendanceDAO attendanceDAO;
    private MemberDAO memberDAO;

    @Override
    public void init() throws ServletException {
        this.attendanceDAO = new AttendanceDAO();
        this.memberDAO = new MemberDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Forward to the status/check-in page
        request.getRequestDispatcher("/memberAttendance.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        String memberIdStr = request.getParameter("memberId");
        int memberId = 0;
        String message = null;

        try {
            if (memberIdStr != null) {
                memberId = Integer.parseInt(memberIdStr);
                Member member = memberDAO.getMemberById(memberId);

                if (member == null) {
                    message = "Error: Member ID " + memberId + " not found.";
                } else if ("checkIn".equals(action)) {
                    message = handleCheckIn(memberId, member.getName());
                } else if ("checkOut".equals(action)) {
                    message = handleCheckOut(memberId, member.getName());
                } else {
                    message = "Error: Invalid action.";
                }
            } else {
                message = "Error: Member ID is required.";
            }

        } catch (NumberFormatException | SQLException e) {
            message = "Database Error: Could not process request. Please check logs.";
            e.printStackTrace();
        }

        request.setAttribute("message", message);
        request.getRequestDispatcher("/memberAttendance.jsp").forward(request, response);
    }
    
    // --- Helper Methods ---

    private String handleCheckIn(int memberId, String memberName) throws SQLException {
        Attendance latest = attendanceDAO.getLatestUncheckedOutAttendance(memberId);

        if (latest != null) {
            return "Error: " + memberName + " is already checked in since " + latest.getCheckInTime().toLocalTime() + ".";
        }

        int attendanceId = attendanceDAO.checkInMember(memberId);
        if (attendanceId > 0) {
            return "Success! " + memberName + " checked in at " + LocalDateTime.now().toLocalTime() + ".";
        } else {
            return "Error: Failed to record check-in.";
        }
    }

    private String handleCheckOut(int memberId, String memberName) throws SQLException {
        Attendance latest = attendanceDAO.getLatestUncheckedOutAttendance(memberId);

        if (latest == null) {
            return "Error: " + memberName + " is not currently checked in.";
        }

        if (attendanceDAO.checkOutMember(memberId)) {
            return "Success! " + memberName + " checked out at " + LocalDateTime.now().toLocalTime() + ".";
        } else {
            return "Error: Failed to record check-out.";
        }
    }
}
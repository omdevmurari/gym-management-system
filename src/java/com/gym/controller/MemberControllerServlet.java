package com.gym.controller;

import com.gym.dao.MemberDAO;
import com.gym.dao.TrainerDAO; 
import com.gym.model.Member;
import com.gym.model.Trainer; 
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/members") 
public class MemberControllerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private MemberDAO memberDAO;
    private TrainerDAO trainerDAO; 

    @Override
    public void init() throws ServletException {
        this.memberDAO = new MemberDAO();
        this.trainerDAO = new TrainerDAO(); 
    }
    
    // --- Trainer List Fetch Helper ---
    private void setTrainerListAttribute(HttpServletRequest request) throws SQLException {
        List<Trainer> trainerList = trainerDAO.getAllTrainers();
        request.setAttribute("trainerList", trainerList);
    }
    
    // --- MAIN ROUTING METHODS ---

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        try {
            if ("update".equals(action)) {
                updateMember(request, response);
            } else {
                 listMembers(request, response, null);
            }
        } catch (SQLException ex) {
            request.setAttribute("message", "Database Error processing POST request.");
            listMembers(request, response, ex); 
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
                case "profile": // <<< NEW PROFILE ACTION ROUTING
                    showProfile(request, response); 
                    break;
                case "delete":
                    deleteMember(request, response);
                    break;
                case "list":
                default:
                    listMembers(request, response, null);
                    break;
            }
        } catch (SQLException ex) {
            request.setAttribute("message", "A database error occurred.");
            listMembers(request, response, ex); 
        }
    }
    
    // --- ACTION METHODS ---
    
    // Displays the empty Add Member form
    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        setTrainerListAttribute(request);
        request.getRequestDispatcher("/addMember.jsp").forward(request, response);
    }

    // Displays the Edit Member form
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Member existingMember = memberDAO.getMemberById(id);
            
            if (existingMember != null) {
                setTrainerListAttribute(request); 
                request.setAttribute("member", existingMember);
                request.getRequestDispatcher("/editMember.jsp").forward(request, response);
            } else {
                 request.setAttribute("message", "Error: Member ID " + id + " not found!");
                 listMembers(request, response, null);
            }
        } catch (NumberFormatException e) {
             request.setAttribute("message", "Error: Invalid Member ID format for edit.");
             listMembers(request, response, e);
        }
    }
    
    // <<< NEW METHOD: Show Member Profile >>>
    private void showProfile(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Member member = memberDAO.getMemberById(id); 
            
            if (member != null) {
                request.setAttribute("member", member);
                request.getRequestDispatcher("/memberProfile.jsp").forward(request, response);
            } else {
                 request.setAttribute("message", "Error: Member ID " + id + " not found!");
                 listMembers(request, response, null);
            }
        } catch (NumberFormatException e) {
             request.setAttribute("message", "Error: Invalid Member ID format for profile view.");
             listMembers(request, response, e);
        }
    }


    // Lists all members
    private void listMembers(HttpServletRequest request, HttpServletResponse response, Exception e)
            throws IOException, ServletException {
        
        if (e != null) {
             request.setAttribute("message", "Error: " + e.getMessage());
        }
        
        try {
            List<Member> memberList = memberDAO.getAllMembers();
            request.setAttribute("memberList", memberList);
            request.getRequestDispatcher("/listMembers.jsp").forward(request, response);
            
        } catch (SQLException sqlEx) {
             request.setAttribute("message", "FATAL: Could not retrieve member list from database.");
             request.getRequestDispatcher("/listMembers.jsp").forward(request, response);
        }
    }
    
    // Updates a member
    private void updateMember(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");
            String plan = request.getParameter("plan");
            
            String trainerIdStr = request.getParameter("trainerId");
            int trainerId = (trainerIdStr != null && !trainerIdStr.isEmpty() && !trainerIdStr.equals("0")) ? Integer.parseInt(trainerIdStr) : 0;
            
            // FIX: Use default constructor and setters to avoid argument mismatch
            Member member = new Member();
            member.setMemberId(id);
            member.setName(name);
            member.setEmail(email);
            member.setPhone(phone);
            member.setMembershipPlan(plan);
            member.setTrainerId(trainerId);

            if (memberDAO.updateMember(member)) {
                 request.setAttribute("message", "Success! Member " + name + " has been updated.");
            } else {
                 request.setAttribute("message", "Error: Failed to update member ID " + id + ".");
            }
        } catch (NumberFormatException e) {
             request.setAttribute("message", "Error: Update failed. Invalid Member ID or missing form data.");
        }
        
        listMembers(request, response, null);
    }
    
    // Deletes a member
    private void deleteMember(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            if (memberDAO.deleteMember(id)) {
                request.setAttribute("message", "Success! Member ID " + id + " has been deleted.");
            } else {
                request.setAttribute("message", "Error: Failed to delete member ID " + id + ".");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("message", "Error: Delete failed. Invalid Member ID format.");
        }
        
        listMembers(request, response, null);
    }
}
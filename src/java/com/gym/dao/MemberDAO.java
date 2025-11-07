package com.gym.dao;

import com.gym.model.Member;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {
    

    // --- JDBC Configuration (Set for XAMPP MySQL) ---
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/gym_db";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASSWORD = ""; 
    
    static {
        try {
            // Explicitly load the MySQL JDBC Driver class
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("FATAL: MySQL JDBC Driver not found during static initialization.");
            e.printStackTrace();
            // In a real application, you might throw a runtime exception here
        }
    }

    private Connection getConnection() throws SQLException {
    return java.sql.DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
    }

    
    // --- New Method for Dashboard ---
    public int getTotalMemberCount() throws SQLException {
        String COUNT_SQL = "SELECT COUNT(member_id) FROM Members";
        try (Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(COUNT_SQL);
            ResultSet rs = preparedStatement.executeQuery()) {
        
            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        }
    }
    
    
    // --- C - Create (Add) ---
    public boolean addMember(String name, String email, String phone, String plan, Integer trainerId) throws SQLException {
        String INSERT_MEMBER_SQL = "INSERT INTO Members (name, email, phone, membership_plan, join_date, trainer_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_MEMBER_SQL)) {
            
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, phone);
            preparedStatement.setString(4, plan);
            preparedStatement.setDate(5, java.sql.Date.valueOf(LocalDate.now()));
            
            if (trainerId != null && trainerId > 0) {
                preparedStatement.setInt(6, trainerId);
            } else {
                preparedStatement.setNull(6, java.sql.Types.INTEGER);
            }
            
            return preparedStatement.executeUpdate() > 0;
        }
    }

    // --- R - Read (List All) ---
    public List<Member> getAllMembers() throws SQLException {
        List<Member> members = new ArrayList<>();
        // *** CRITICAL FIX: LEFT JOIN to get the trainer's name ***
        String SELECT_ALL_MEMBERS = "SELECT m.member_id, m.name, m.email, m.phone, m.membership_plan, m.join_date, m.trainer_id, t.name AS trainer_name "
                                  + "FROM Members m LEFT JOIN Trainers t ON m.trainer_id = t.trainer_id ORDER BY m.join_date DESC";
        
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_MEMBERS);
             ResultSet rs = preparedStatement.executeQuery()) {
            while (rs.next()) {
                members.add(mapResultSetToMember(rs));
            }
        }
        return members;
    }

    // --- R - Read (Get by ID) ---
    public Member getMemberById(int memberId) throws SQLException {
        // *** CRITICAL FIX: LEFT JOIN to get the trainer's name ***
        String SELECT_BY_ID = "SELECT m.member_id, m.name, m.email, m.phone, m.membership_plan, m.join_date, m.trainer_id, t.name AS trainer_name "
                            + "FROM Members m LEFT JOIN Trainers t ON m.trainer_id = t.trainer_id WHERE m.member_id = ?";
        Member member = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_ID)) {
            preparedStatement.setInt(1, memberId);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    member = mapResultSetToMember(rs);
                }
            }
        }
        return member;
    }

    // --- U - Update ---
    public boolean updateMember(Member member) throws SQLException {
        String UPDATE_MEMBER_SQL = "UPDATE Members SET name = ?, email = ?, phone = ?, membership_plan = ?, trainer_id = ? WHERE member_id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_MEMBER_SQL)) {

            preparedStatement.setString(1, member.getName());
            preparedStatement.setString(2, member.getEmail());
            preparedStatement.setString(3, member.getPhone());
            preparedStatement.setString(4, member.getMembershipPlan());
            
            if (member.getTrainerId() > 0) {
                 preparedStatement.setInt(5, member.getTrainerId());
            } else {
                 preparedStatement.setNull(5, java.sql.Types.INTEGER);
            }
            
            preparedStatement.setInt(6, member.getMemberId());

            return preparedStatement.executeUpdate() > 0;
        }
    }

    // --- D - Delete ---
    public boolean deleteMember(int memberId) throws SQLException {
        String DELETE_MEMBER_SQL = "DELETE FROM Members WHERE member_id = ?";
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_MEMBER_SQL)) {
            preparedStatement.setInt(1, memberId);
            return preparedStatement.executeUpdate() > 0;
        }
    }

    // Helper method to map a ResultSet row to a Member object
    private Member mapResultSetToMember(ResultSet rs) throws SQLException {
        Member member = new Member();
        member.setMemberId(rs.getInt("member_id"));
        member.setName(rs.getString("name"));
        member.setEmail(rs.getString("email"));
        member.setPhone(rs.getString("phone"));
        member.setMembershipPlan(rs.getString("membership_plan"));
        
        // Convert SQL DATE to Java 8 LocalDate
        if (rs.getDate("join_date") != null) {
             member.setJoinDate(rs.getDate("join_date").toLocalDate());
        }
        
        // Retrieve the trainer_id and the trainer_name (aliased as trainer_name in the query)
        Object trainerIdObject = rs.getObject("trainer_id");
        if (trainerIdObject != null) {
            member.setTrainerId(rs.getInt("trainer_id"));
        } else {
            member.setTrainerId(0); // 0 means no trainer assigned
        }
        
        // *** NEW: Set the trainer name for display on the JSP ***
        member.setTrainerName(rs.getString("trainer_name"));
        
        return member;
    }
}
package com.gym.dao;

import com.gym.model.Attendance;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

/**
 * Data Access Object (DAO) for handling Member Attendance operations.
 */
public class AttendanceDAO {

    // --- JDBC Configuration (Assumed from previous setup) ---
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/gym_db";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASSWORD = ""; 
    // --------------------------------------------------------
    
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

    /**
     * Checks a member into the gym by creating a new attendance record.
     * @param memberId The ID of the member checking in.
     * @return The attendance ID if successful, or -1 otherwise.
     */
    public int checkInMember(int memberId) throws SQLException {
        // Use LAST_INSERT_ID() to retrieve the auto-generated ID after insertion
        String INSERT_SQL = "INSERT INTO Attendance (member_id, check_in_time) VALUES (?, NOW())";
        String SELECT_ID_SQL = "SELECT LAST_INSERT_ID()";
        int attendanceId = -1;
        
        try (Connection connection = getConnection();
             PreparedStatement insertStmt = connection.prepareStatement(INSERT_SQL);
             PreparedStatement selectStmt = connection.prepareStatement(SELECT_ID_SQL)) {
            
            insertStmt.setInt(1, memberId);
            int rowsAffected = insertStmt.executeUpdate();

            if (rowsAffected > 0) {
                try (ResultSet rs = selectStmt.executeQuery()) {
                    if (rs.next()) {
                        attendanceId = rs.getInt(1);
                    }
                }
            }
        }
        return attendanceId;
    }

    /**
     * Checks a member out of the gym by updating their most recent check-in record.
     * Finds the last record for the member that has a NULL check_out_time.
     * @param memberId The ID of the member checking out.
     * @return true if the checkout was successful.
     */
    public boolean checkOutMember(int memberId) throws SQLException {
        String UPDATE_SQL = "UPDATE Attendance SET check_out_time = NOW() "
                          + "WHERE member_id = ? AND check_out_time IS NULL "
                          + "ORDER BY check_in_time DESC LIMIT 1";
        
        try (Connection connection = getConnection();
             PreparedStatement updateStmt = connection.prepareStatement(UPDATE_SQL)) {
            
            updateStmt.setInt(1, memberId);
            int rowsAffected = updateStmt.executeUpdate();
            
            return rowsAffected > 0;
        }
    }
    
    /**
     * Retrieves the most recent UNCHECKED-OUT attendance record for a member.
     */
    public Attendance getLatestUncheckedOutAttendance(int memberId) throws SQLException {
        String SELECT_SQL = "SELECT attendance_id, member_id, check_in_time FROM Attendance "
                          + "WHERE member_id = ? AND check_out_time IS NULL "
                          + "ORDER BY check_in_time DESC LIMIT 1";
        
        try (Connection connection = getConnection();
             PreparedStatement selectStmt = connection.prepareStatement(SELECT_SQL)) {
            
            selectStmt.setInt(1, memberId);
            
            try (ResultSet rs = selectStmt.executeQuery()) {
                if (rs.next()) {
                    Attendance attendance = new Attendance();
                    attendance.setAttendanceId(rs.getInt("attendance_id"));
                    attendance.setMemberId(rs.getInt("member_id"));
                    
                    Timestamp checkInTimestamp = rs.getTimestamp("check_in_time");
                    if (checkInTimestamp != null) {
                        attendance.setCheckInTime(checkInTimestamp.toLocalDateTime());
                    }
                    return attendance;
                }
            }
        }
        return null;
    }
}
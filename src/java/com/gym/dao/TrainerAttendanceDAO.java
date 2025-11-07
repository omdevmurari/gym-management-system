package com.gym.dao;

import com.gym.model.TrainerAttendance;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

/**
 * Data Access Object (DAO) for handling Trainer Attendance operations.
 */
public class TrainerAttendanceDAO {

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
     * Checks a trainer into the gym by creating a new attendance record.
     * @param trainerId The ID of the trainer checking in.
     * @return The attendance ID if successful, or -1 otherwise.
     */
    public int checkInTrainer(int trainerId) throws SQLException {
        String INSERT_SQL = "INSERT INTO TrainerAttendance (trainer_id, check_in_time) VALUES (?, NOW())";
        String SELECT_ID_SQL = "SELECT LAST_INSERT_ID()";
        int attendanceId = -1;
        
        try (Connection connection = getConnection();
             PreparedStatement insertStmt = connection.prepareStatement(INSERT_SQL)) {
            
            insertStmt.setInt(1, trainerId);
            int rowsAffected = insertStmt.executeUpdate();

            if (rowsAffected > 0) {
                // Retrieve the auto-generated ID
                try (PreparedStatement selectStmt = connection.prepareStatement(SELECT_ID_SQL);
                     ResultSet rs = selectStmt.executeQuery()) {
                    if (rs.next()) {
                        attendanceId = rs.getInt(1);
                    }
                }
            }
        }
        return attendanceId;
    }

    /**
     * Checks a trainer out by updating their most recent check-in record.
     * Finds the last record for the trainer that has a NULL check_out_time.
     * @param trainerId The ID of the trainer checking out.
     * @return true if the checkout was successful.
     */
    public boolean checkOutTrainer(int trainerId) throws SQLException {
        String UPDATE_SQL = "UPDATE TrainerAttendance SET check_out_time = NOW() "
                          + "WHERE trainer_id = ? AND check_out_time IS NULL "
                          + "ORDER BY check_in_time DESC LIMIT 1";
        
        try (Connection connection = getConnection();
             PreparedStatement updateStmt = connection.prepareStatement(UPDATE_SQL)) {
            
            updateStmt.setInt(1, trainerId);
            int rowsAffected = updateStmt.executeUpdate();
            
            return rowsAffected > 0;
        }
    }
    
    /**
     * Retrieves the most recent UNCHECKED-OUT attendance record for a trainer.
     */
    public TrainerAttendance getLatestUncheckedOutAttendance(int trainerId) throws SQLException {
        String SELECT_SQL = "SELECT trainer_attendance_id, trainer_id, check_in_time FROM TrainerAttendance "
                          + "WHERE trainer_id = ? AND check_out_time IS NULL "
                          + "ORDER BY check_in_time DESC LIMIT 1";
        
        try (Connection connection = getConnection();
             PreparedStatement selectStmt = connection.prepareStatement(SELECT_SQL)) {
            
            selectStmt.setInt(1, trainerId);
            
            try (ResultSet rs = selectStmt.executeQuery()) {
                if (rs.next()) {
                    TrainerAttendance attendance = new TrainerAttendance();
                    attendance.setTrainerAttendanceId(rs.getInt("trainer_attendance_id"));
                    attendance.setTrainerId(rs.getInt("trainer_id"));
                    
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
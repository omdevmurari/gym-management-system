package com.gym.dao;

import com.gym.model.Trainer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for managing Trainer database operations.
 */
public class TrainerDAO {

    // --- JDBC Configuration (Set for XAMPP MySQL) ---
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/gym_db";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASSWORD = "";
    // -------------------------------------------------
    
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
    public int getTotalTrainerCount() throws SQLException {
        String COUNT_SQL = "SELECT COUNT(trainer_id) FROM Trainers";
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
    public boolean addTrainer(Trainer trainer) throws SQLException {
        String INSERT_TRAINER_SQL = "INSERT INTO Trainers (name, specialization, email, phone) VALUES (?, ?, ?, ?)";
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_TRAINER_SQL)) {

            preparedStatement.setString(1, trainer.getName());
            preparedStatement.setString(2, trainer.getSpecialization());
            preparedStatement.setString(3, trainer.getEmail());
            preparedStatement.setString(4, trainer.getPhone());
            
            return preparedStatement.executeUpdate() > 0;
        }
    }

    // --- R - Read (List All) and Get by ID ---
    public List<Trainer> getAllTrainers() throws SQLException {
        List<Trainer> trainers = new ArrayList<>();
        String SELECT_ALL_TRAINERS = "SELECT trainer_id, name, specialization, email, phone FROM Trainers ORDER BY name";
        
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_TRAINERS);
             ResultSet rs = preparedStatement.executeQuery()) {
            
            while (rs.next()) {
                trainers.add(mapResultSetToTrainer(rs));
            }
        }
        return trainers;
    }
    
    public Trainer getTrainerById(int trainerId) throws SQLException {
        String SELECT_BY_ID = "SELECT trainer_id, name, specialization, email, phone FROM Trainers WHERE trainer_id = ?";
        Trainer trainer = null;
        
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_ID)) {
            
            preparedStatement.setInt(1, trainerId);
            
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    trainer = mapResultSetToTrainer(rs);
                }
            }
        }
        return trainer;
    }
    
// --- U - Update ---
    public boolean updateTrainer(Trainer trainer) throws SQLException {
        String UPDATE_TRAINER_SQL = "UPDATE Trainers SET name = ?, specialization = ?, email = ?, phone = ? WHERE trainer_id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_TRAINER_SQL)) {

            preparedStatement.setString(1, trainer.getName());
            preparedStatement.setString(2, trainer.getSpecialization());
            preparedStatement.setString(3, trainer.getEmail());
            preparedStatement.setString(4, trainer.getPhone());
            preparedStatement.setInt(5, trainer.getTrainerId());

            return preparedStatement.executeUpdate() > 0;
        }
    }

    // --- D - Delete ---
    public boolean deleteTrainer(int trainerId) throws SQLException {
        String DELETE_TRAINER_SQL = "DELETE FROM Trainers WHERE trainer_id = ?";
        
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_TRAINER_SQL)) {
            
            preparedStatement.setInt(1, trainerId);
            return preparedStatement.executeUpdate() > 0;
        }
    }
    
/**
     * Helper method to map a ResultSet row to a Trainer object.
     */
    private Trainer mapResultSetToTrainer(ResultSet rs) throws SQLException {
        Trainer trainer = new Trainer();
        trainer.setTrainerId(rs.getInt("trainer_id"));
        trainer.setName(rs.getString("name"));
        trainer.setSpecialization(rs.getString("specialization"));
        trainer.setEmail(rs.getString("email"));
        trainer.setPhone(rs.getString("phone"));
        return trainer;
    }
}
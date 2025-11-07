package com.gym.model;

import java.time.LocalDateTime;

/**
 * Model class for tracking trainer/staff attendance (check-in/check-out times).
 */
public class TrainerAttendance {
    private int trainerAttendanceId;
    private int trainerId;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime; // Nullable in database

    // Default Constructor
    public TrainerAttendance() {
    }
    
    // --- Getters and Setters ---

    public int getTrainerAttendanceId() {
        return trainerAttendanceId;
    }

    public void setTrainerAttendanceId(int trainerAttendanceId) {
        this.trainerAttendanceId = trainerAttendanceId;
    }

    public int getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(int trainerId) {
        this.trainerId = trainerId;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(LocalDateTime checkInTime) {
        this.checkInTime = checkInTime;
    }

    public LocalDateTime getCheckOutTime() {
        return checkOutTime;
    }

    public void setCheckOutTime(LocalDateTime checkOutTime) {
        this.checkOutTime = checkOutTime;
    }
}
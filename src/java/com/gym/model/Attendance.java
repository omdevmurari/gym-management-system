package com.gym.model;

import java.time.LocalDateTime;

/**
 * Model class for tracking member attendance (check-in/check-out times).
 */
public class Attendance {
    private int attendanceId;
    private int memberId;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime; // Nullable in database

    // Default Constructor
    public Attendance() {
    }

    // --- Getters and Setters ---

    public int getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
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
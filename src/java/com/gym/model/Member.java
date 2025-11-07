package com.gym.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Member POJO (Plain Old Java Object) / Bean
 * Represents a row in the Members database table.
 */
public class Member {
    private int memberId;
    private String name;
    private String email;
    private String phone;
    private String membershipPlan;
    private LocalDate joinDate;
    private int trainerId; 
    
    // *** NEW FIELD ADDED TO FIX DAO CRASH ***
    private String trainerName; 

    // Default Constructor
    public Member() {
    }

    // --- Getters and Setters ---

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMembershipPlan() {
        return membershipPlan;
    }

    public void setMembershipPlan(String membershipPlan) {
        this.membershipPlan = membershipPlan;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }
    
    public int getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(int trainerId) {
        this.trainerId = trainerId;
    }

    // *** CRITICAL GETTER/SETTER FOR TRAINER NAME (USED BY DAO) ***
    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    // --- Helper Method for JSP Date Display (Fixes fmt:formatDate error) ---
    public String getFormattedJoinDate() {
        if (this.joinDate == null) {
            return "N/A";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM d, yyyy");
        return this.joinDate.format(formatter);
    }
}
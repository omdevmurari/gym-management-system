package com.gym.model;

/**
 * This is the Java Bean (or Model) class for a Gym Trainer.
 * It holds the data for a single trainer record.
 */
public class Trainer {

    // --- Fields ---
    private int trainerId;
    private String name;
    private String specialization;
    private String email;
    private String phone;
    
    // --- Constructors ---

    public Trainer() {
    }

    public Trainer(int trainerId, String name, String specialization, String email, String phone) {
        this.trainerId = trainerId;
        this.name = name;
        this.specialization = specialization;
        this.email = email;
        this.phone = phone;
    }
    
    // --- Getters and Setters ---

    public int getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(int trainerId) {
        this.trainerId = trainerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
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
}
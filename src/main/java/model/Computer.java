package model;

import java.util.Date;

public class Computer {
    private String id;
    private String name;
    private String status;
    private String currentUser;
    private String currentUserName;
    private Date startTime;
    private double usedTime;
    private String maKhu;
    private double hourlyRate;

    public Computer() {
    }

    public Computer(String id, String name, String status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(String currentUser) {
        this.currentUser = currentUser;
    }

    public String getCurrentUserName() {
        return currentUserName;
    }

    public void setCurrentUserName(String currentUserName) {
        this.currentUserName = currentUserName;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public double getUsedTime() {
        return usedTime;
    }

    public void setUsedTime(double usedTime) {
        this.usedTime = usedTime;
    }

    public String getMaKhu() {
        return maKhu;
    }

    public void setMaKhu(String maKhu) {
        this.maKhu = maKhu;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    // Helper method to calculate current usage time
    public double calculateCurrentUsageTime() {
        if (startTime == null) {
            return 0;
        }
        long diffInMillies = new Date().getTime() - startTime.getTime();
        return diffInMillies / (1000.0 * 60 * 60); // Convert to hours
    }

    // Helper method to calculate current cost
    public double calculateCurrentCost() {
        return calculateCurrentUsageTime() * hourlyRate;
    }
} 
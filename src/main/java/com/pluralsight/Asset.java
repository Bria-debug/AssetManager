package com.pluralsight;

public class Asset {
    //things that are common to all assets
    private String description;
    private String dateAcquired;
    private double originalCost;

    //Constructor to initialize asset objects
    public Asset(String description, String dateAcquired, double originalCost){
        this.description = description;
        this.dateAcquired = dateAcquired;
        this.originalCost = originalCost;
    }
//getter and setters

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDateAcquired() {
        return dateAcquired;
    }

    public void setDateAcquired(String dateAcquired) {
        this.dateAcquired = dateAcquired;
    }

    public double getOriginalCost() {
        return originalCost;
    }

    public void setOriginalCost(double originalCost) {
        this.originalCost = originalCost;
    }
    public double getValue(){
        return originalCost;
    }
}


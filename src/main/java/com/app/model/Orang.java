package com.app.model;

public class Orang { 
    private String firstName;
    private String lastName;
    private String idNumber;

    
    public Orang(String firstName, String lastName, String idNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.idNumber = idNumber;
    }

    // Getters dan Setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getIdNumber() { return idNumber; }
    public void setIdNumber(String idNumber) { this.idNumber = idNumber; }
    
    // Method Overloading (Contoh polymorphism static)
    public String getInfo() {
        return firstName + " " + lastName;
    }
    
    public String getInfo(String prefix) {
        return prefix + ": " + firstName + " " + lastName;
    }
}
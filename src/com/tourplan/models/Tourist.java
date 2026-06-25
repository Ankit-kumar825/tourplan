
package com.tourplan.models;

public class Tourist {
    private String touristID;
    private String name;
    private String phone;
    private String email;
    private String gender;
    private int age;
    private String country;
    
    public Tourist(String touristID, String name, String phone, String email,
                  String gender, int age, String country) {
        this.touristID = touristID;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.age = age;
        this.country = country;
    }
    
    // Getters
    public String getTouristID() { return touristID; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getGender() { return gender; }
    public int getAge() { return age; }
    public String getCountry() { return country; }
    
    @Override
    public String toString() {
        return String.format("%s (%s) - %s", name, touristID, phone);
    }
}
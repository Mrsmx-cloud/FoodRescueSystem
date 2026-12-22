/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.foodrescueapp1;

/**
 * Project: Food Rescue System (Group 7)
 * Author: Mubarak Meteab Mubarak Bazyad
 * Matric No: 2514565
 */
public class Donor extends User {
    private String organizationName;

    public Donor(String userId, String name, String email, String organizationName) {
        super(userId, name, email);
        this.organizationName = organizationName;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public void addFoodListing(FoodListing listing) {
        System.out.println("Donor [" + organizationName + "] added: " + listing.getFoodName());
    }
}
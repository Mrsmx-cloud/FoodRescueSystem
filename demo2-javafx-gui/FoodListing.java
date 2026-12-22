/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.foodrescueapp1;

/**
 * Author: Mubarak Meteab Mubarak Bazyad
 * Matric No: 2514565
 * Group: Group 7 (Food Rescue System)
 */
public class FoodListing {
    private String foodId;
    private String foodName;
    private int quantity;
    private String pickupLocation;
    private String collectionDeadline;

    public FoodListing(String foodId, String foodName, int quantity, String pickupLocation, String collectionDeadline) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.quantity = quantity;
        this.pickupLocation = pickupLocation;
        this.collectionDeadline = collectionDeadline;
    }

    public String getFoodId() { return foodId; }
    public void setFoodId(String foodId) { this.foodId = foodId; }

    public String getFoodName() { return foodName; }
    public void setFoodName(String foodName) { this.foodName = foodName; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getPickupLocation() { return pickupLocation; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }

    public String getCollectionDeadline() { return collectionDeadline; }
    public void setCollectionDeadline(String collectionDeadline) { this.collectionDeadline = collectionDeadline; }
}

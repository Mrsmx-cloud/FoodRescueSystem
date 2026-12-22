# Food Rescue System — Practical Demo Part 2 (JavaFX GUI Prototype)

- **Course:** BICS 1304 Object-Oriented Programming (Semester 1, 2026/2027)
- **Group:** Group 7
- **Author:** Mubarak Meteab Mubarak Bazyad (Matric No: 2514565)
- **Assigned Class (Part 1):** `Donor` (extends `User`)
- **JavaFX GUI Class (Part 2):** `DonorProfileView`
- **Package:** `com.mycompany.foodrescueapp1`

## Files in this Folder
- `User.java` — Logic superclass from Part 1 (`userId`, `name`, `email`).
- `FoodListing.java` — Referenced by `Donor.addFoodListing(FoodListing)`.
- `Donor.java` — Logic subclass extending `User` with `organizationName`, getters/setters, and `addFoodListing()`.
- `DonorProfileView.java` — JavaFX GUI for registering, viewing, validating, and updating donor profiles.
- `Food Rescue System - Demo 2.drawio` — Editable UML class diagram for the Donor module.

## How to Run (NetBeans Maven JavaFX Project)
1. Open the Maven JavaFX project (`FoodRescueApp1`) in Apache NetBeans.
2. Place `User.java`, `FoodListing.java`, `Donor.java`, and `DonorProfileView.java` inside package `com.mycompany.foodrescueapp1`.
3. In `pom.xml`, set `<mainClass>` under the `javafx-maven-plugin` configuration to:
   ```xml
   <mainClass>com.mycompany.foodrescueapp1.DonorProfileView</mainClass>

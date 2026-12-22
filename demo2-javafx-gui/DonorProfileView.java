package com.mycompany.foodrescueapp1;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/**
 * Project: Food Rescue System (Group 7)
 * Author: Mubarak Meteab Mubarak Bazyad
 * Matric No: 2514565
 * Course: BICS 1304 - Practical Demo Part 2
 */
public class DonorProfileView extends Application {

    private final ObservableList<Donor> donors = FXCollections.observableArrayList();

    private TextField idField;
    private TextField nameField;
    private TextField emailField;
    private TextField orgField;

    private Button registerButton;
    private Button updateButton;
    private Button clearButton;

    private TableView<Donor> donorTable;
    private Label statusLabel;
    private Label countLabel;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setTop(buildHeader());

        HBox content = new HBox(20, buildForm(), buildTablePanel());
        content.setPadding(new Insets(20));
        HBox.setHgrow(content.getChildren().get(1), Priority.ALWAYS);
        root.setCenter(content);

        showUpdateMode(false);
        updateCount();

        Scene scene = new Scene(root, 880, 480);
        stage.setTitle("Food Rescue System - Donor Management");
        stage.setScene(scene);
        stage.show();
    }

    private VBox buildHeader() {
        Label title = new Label("Food Rescue System");
        title.setFont(Font.font("Tahoma", FontWeight.BOLD, 24));
        title.setTextFill(Color.WHITE);

        Label subtitle = new Label("Donor Registration and Profile Management");
        subtitle.setFont(Font.font("Tahoma", FontWeight.NORMAL, 14));
        subtitle.setTextFill(Color.web("#e8f5e9"));

        VBox header = new VBox(4, title, subtitle);
        header.setPadding(new Insets(16, 20, 16, 20));
        header.setStyle("-fx-background-color: #1b7a46;");
        return header;
    }

    private VBox buildForm() {
        Label formTitle = new Label("Donor Details");
        formTitle.setFont(Font.font("Tahoma", FontWeight.BOLD, 16));

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);

        idField = new TextField();
        idField.setPromptText("e.g. D001");

        nameField = new TextField();
        nameField.setPromptText("e.g. Mubarak Bazyad");

        emailField = new TextField();
        emailField.setPromptText("e.g. mubarak@iium.edu.my");

        orgField = new TextField();
        orgField.setPromptText("e.g. Mahallah Al-Faruq Cafe");

        grid.add(new Label("Donor ID:"), 0, 0);
        grid.add(idField, 1, 0);
        grid.add(new Label("Name:"), 0, 1);
        grid.add(nameField, 1, 1);
        grid.add(new Label("Email:"), 0, 2);
        grid.add(emailField, 1, 2);
        grid.add(new Label("Organization:"), 0, 3);
        grid.add(orgField, 1, 3);

        registerButton = new Button("Register");
        registerButton.setDefaultButton(true);
        styleButton(registerButton, "#1b7a46");
        registerButton.setOnAction(e -> handleRegister());

        updateButton = new Button("Update");
        styleButton(updateButton, "#1f6fb2");
        updateButton.setOnAction(e -> handleUpdate());

        clearButton = new Button("Clear");
        styleButton(clearButton, "#5c6670");
        clearButton.setOnAction(e -> clearForm());

        HBox buttons = new HBox(10, registerButton, updateButton, clearButton);
        buttons.setAlignment(Pos.CENTER_LEFT);

        statusLabel = new Label("Fill in the form to register a donor.");
        statusLabel.setWrapText(true);
        statusLabel.setTextFill(Color.web("#555555"));

        VBox form = new VBox(14, formTitle, grid, buttons, statusLabel);
        form.setPrefWidth(320);
        form.setPadding(new Insets(10));
        return form;
    }

    private VBox buildTablePanel() {
        Label tableTitle = new Label("Registered Donors (click a row to edit)");
        tableTitle.setFont(Font.font("Tahoma", FontWeight.BOLD, 16));

        donorTable = new TableView<>();
        donorTable.setItems(donors);
        donorTable.setPlaceholder(new Label("No donors registered yet."));
        donorTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Donor, String> idCol = new TableColumn<>("Donor ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("userId"));

        TableColumn<Donor, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Donor, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Donor, String> orgCol = new TableColumn<>("Organization");
        orgCol.setCellValueFactory(new PropertyValueFactory<>("organizationName"));

        donorTable.getColumns().addAll(idCol, nameCol, emailCol, orgCol);

        donorTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                loadDonor(newVal);
            }
        });

        countLabel = new Label();
        countLabel.setTextFill(Color.web("#555555"));

        VBox panel = new VBox(10, tableTitle, donorTable, countLabel);
        VBox.setVgrow(donorTable, Priority.ALWAYS);
        panel.setPadding(new Insets(10));
        return panel;
    }

    private void handleRegister() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String org = orgField.getText().trim();

        if (id.isEmpty() || name.isEmpty() || email.isEmpty() || org.isEmpty()) {
            showError("Please fill in Donor ID, Name, Email and Organization.");
            return;
        }
        if (findDonor(id) != null) {
            showError("Donor ID " + id + " is already registered.");
            return;
        }
        if (!isValidEmail(email)) {
            showError("Please enter a valid email address.");
            return;
        }

        Donor newDonor = new Donor(id, name, email, org);
        donors.add(newDonor);
        clearForm();
        updateCount();
        showSuccess("Donor " + id + " (" + name + ") registered.");
    }

    private void handleUpdate() {
        Donor selected = donorTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }

        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String org = orgField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || org.isEmpty()) {
            showError("Please fill in Name, Email and Organization.");
            return;
        }
        if (!isValidEmail(email)) {
            showError("Please enter a valid email address.");
            return;
        }

        selected.setName(name);
        selected.setEmail(email);
        selected.setOrganizationName(org);
        donorTable.refresh();

        showSuccess("Donor " + selected.getUserId() + " updated. The Donor ID stays the same.");
    }

    private void loadDonor(Donor donor) {
        idField.setText(donor.getUserId());
        nameField.setText(donor.getName());
        emailField.setText(donor.getEmail());
        orgField.setText(donor.getOrganizationName());
        showUpdateMode(true);
        showInfo("Editing " + donor.getUserId() + ". Change details, then click Update.");
    }

    private void clearForm() {
        idField.clear();
        nameField.clear();
        emailField.clear();
        orgField.clear();
        donorTable.getSelectionModel().clearSelection();
        showUpdateMode(false);
        showInfo("Fill in the form to register a donor.");
    }

    private void showUpdateMode(boolean editing) {
        idField.setDisable(editing);
        registerButton.setDisable(editing);
        updateButton.setDisable(!editing);
    }

    private Donor findDonor(String id) {
        for (Donor d : donors) {
            if (d.getUserId().equalsIgnoreCase(id)) {
                return d;
            }
        }
        return null;
    }

    private boolean isValidEmail(String email) {
        int at = email.indexOf('@');
        return at > 0 && email.indexOf('.', at) > at + 1 && at == email.lastIndexOf('@');
    }

    private void updateCount() {
        countLabel.setText("Total registered donors: " + donors.size());
    }

    private void showSuccess(String msg) {
        statusLabel.setText(msg);
        statusLabel.setTextFill(Color.web("#1b7a46"));
    }

    private void showError(String msg) {
        statusLabel.setText(msg);
        statusLabel.setTextFill(Color.FIREBRICK);
    }

    private void showInfo(String msg) {
        statusLabel.setText(msg);
        statusLabel.setTextFill(Color.web("#555555"));
    }

    private void styleButton(Button btn, String hexColor) {
        btn.setStyle("-fx-background-color: " + hexColor + "; -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-padding: 7 14 7 14; -fx-background-radius: 4;");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
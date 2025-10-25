package com.example.demo1;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;

public class HelloController {

    // Input fields
    @FXML
    private TextField nameField;

    @FXML
    private TextField priceField;

    @FXML
    private TextField quantityField;

    // Button
    @FXML
    private Button addButton;

    // Label to show status or total
    @FXML
    private Label statusLabel;

    // Action for Add to Cart button
    @FXML
    private void handleAddButton(ActionEvent event) {
        String name = nameField.getText();
        String price = priceField.getText();
        String quantity = quantityField.getText();

        if(name.isEmpty() || price.isEmpty() || quantity.isEmpty()) {
            statusLabel.setText("Please fill all fields!");
        } else {
            statusLabel.setText("Added: " + name + " | Price: " + price + " | Qty: " + quantity);
        }

        // Clear fields after adding
        nameField.clear();
        priceField.clear();
        quantityField.clear();
    }
}

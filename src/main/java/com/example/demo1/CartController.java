package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;

public class CartController {

    @FXML
    private TextField nameField;

    @FXML
    private TextField priceField;

    @FXML
    private TextField quantityField;

    @FXML
    private Button addButton;

    @FXML
    private Button displayButton;

    @FXML
    private Button checkoutButton;

    // Add to Cart
    @FXML
    private void handleAddButtonAction(ActionEvent event) {
        String name = nameField.getText();
        String price = priceField.getText();
        String quantity = quantityField.getText();
        System.out.println("Added: " + name + ", " + price + ", " + quantity);
    }

    // Display Button
    @FXML
    private void handleDisplayButtonAction(ActionEvent event) {
        System.out.println("Display clicked");
    }

    // Checkout Button
    @FXML
    private void handleCheckoutButtonAction(ActionEvent event) {
        System.out.println("Checkout clicked");
    }
}

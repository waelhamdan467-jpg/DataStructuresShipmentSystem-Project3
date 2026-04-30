package application;

import java.util.Calendar;

import javafx.scene.control.Alert;

public class Inventory {

	private String shipmentID;
	private int quantity;
	private Calendar date;

	public Inventory(String shipmentID, int quantity, Calendar date) {
		setShipmentID(shipmentID);
		setQuantity(quantity);
		setDate(date);
	}

	public String getShipmentID() {
		return shipmentID;
	}

	public void setShipmentID(String shipmentID) {
		this.shipmentID = shipmentID;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		if (quantity > 0) {
			this.quantity = quantity;
		} else if (quantity <= 0) {
			displayAlert("Invalid Quantity", "Quantity cannot be negative or Zero");
			throw new IllegalArgumentException("Quantity cannot be negative or Zero");
		} else {
			displayAlert("Invalid Quantity", "Quantity cannot be empty");
			throw new IllegalArgumentException("Quantity cannot be empty");
		}
	}

	public Calendar getDate() {
		return date;
	}

	public void setDate(Calendar date) {
		if (date == null) {
			displayAlert("Invalid Date", "the Date cannot be empty");
			throw new IllegalArgumentException("the Date cannot be empty");
		} else {
			this.date = date;
		}
	}

	@Override
	public String toString() {
		return shipmentID + "," + quantity + "," + date;
	}

	// method to display an alert with error
	public void displayAlert(String title, String content) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(null); // النص الموجود في العنوان الفرعي (Header)
		alert.setContentText(content);
		alert.showAndWait();
	}

}

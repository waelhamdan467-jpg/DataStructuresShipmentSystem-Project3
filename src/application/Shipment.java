package application;

import java.util.Calendar;

import javafx.scene.control.Alert;

public class Shipment implements Comparable<Shipment> {

	private static int countshipment = 1;
	private String shipmentID;
	private String productID;
	private int quantity;
	private Calendar date;

	public Shipment() {

	}

	public Shipment(String shipmentID, String productID, int quantity, Calendar date) {
		setShipmentID(shipmentID);
		setProductID(productID);
		setQuantity(quantity);
		setDate(date);
	}

	public String PrevShipmentIDMazhar() {
		return "SHP" + (countshipment);
	}

	public String IncremantIfAddShipmentID() {
		return "SHP" + (countshipment++);
	}

	public static int getCountshipment() {
		return countshipment;
	}

	public static void setCountshipment(int countshipment) {
		Shipment.countshipment = countshipment;
	}

	public String getShipmentID() {
		return shipmentID;
	}

//	public void setShipmentID(String shipmentID) {
//		if (shipmentID == null || shipmentID.trim().isEmpty() || !shipmentID.matches("\\d+")) {
//			displayAlert("Invalid Shipment ID", "Please Enter a correct Shipment ID");
//			throw new IllegalArgumentException("Please Enter a correct ID");
//		} else if (Integer.parseInt(shipmentID) < 0) {
//			displayAlert("Invalid Shipment ID",
//					"The Category ID number cannot be negative or Zero, Please Enter a correct Shipment ID");
//			throw new IllegalArgumentException(
//					"The Shipment ID number cannot be negative or Zero, Please Enter a correct Shipment ID");
//		} else {
//			this.shipmentID = shipmentID;
//		}
//	}

	public void setShipmentID(String shipmentID) {
		this.shipmentID = shipmentID;
	}

	public String getProductID() {
		return productID;
	}

	public void setProductID(String productID) {
		this.productID = productID;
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
		return shipmentID + "," + productID + "," + quantity + "," + date;
	}

	// method to display an alert with error
	public void displayAlert(String title, String content) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(null); // النص الموجود في العنوان الفرعي (Header)
		alert.setContentText(content);
		alert.showAndWait();
	}

	@Override
	public int compareTo(Shipment o) {
		return this.date.compareTo(o.date);
	}

}

package application;

import javafx.scene.control.Alert;

public class Product implements Comparable<Product> {

	public static int countproduct = 1;
	private String productID;
	private String name;
	private Category category;
	private String status; // Active or in Active
	private LinkQueue<Shipment> pendingShipment;

	private LinkStack<LogStock> Undo;
	private LinkStack<LogStock> Redo;
	private int listaprove;
	private int listcancel;
	private CursorApprovedShipment<Shipment> approvedShipment;
	private CursorCanceledShipment<Shipment> canceledShipment;

	public Product() {

	}

	public Product(String productID, String name, Category category, String status) {
		setProductID(productID);
		setName(name);
		setCategory(category);
		setStatus(status);

		this.Undo = new LinkStack<>();
		this.Redo = new LinkStack<>();
		this.pendingShipment = new LinkQueue<>();
		this.approvedShipment = new CursorApprovedShipment<>();
		this.canceledShipment = new CursorCanceledShipment<>();
		this.listaprove = this.approvedShipment.createList();
		this.listcancel = this.canceledShipment.createList();

	}

	public String PrevProductIDMazhar() {
		return "P" + (countproduct);
	}

	public String IncremantIfAddProductID() {
		return "P" + (countproduct++);
	}

	public static int getCountproduct() {
		return countproduct;
	}

	public static void setCountproduct(int countproduct) {
		Product.countproduct = countproduct;
	}

	public String getCategoryName() {
		if (category != null) {
			return category.getName();
		} else {
			displayAlert("Invalid Category", "Category Name is Not found");
			return null;
		}

	}

	public String getProductID() {
		return productID;
	}

	public void setProductID(String productID) {
		this.productID = productID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if (name == null || name.trim().isEmpty()) {
			displayAlert("Invalid Product Name", "Product Name cannot be empty");
			throw new IllegalArgumentException("Product Name cannot be empty");
		} else {
			this.name = name;
		}
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		if (category == null) {
			displayAlert("Invalid Category", "The Category is empty");
			throw new IllegalArgumentException("The Category is empty");
		} else {
			this.category = category;
		}
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		if (status == null || status.trim().isEmpty()) {
			displayAlert("Invalid Status", "Status cannot be empty");
			throw new IllegalArgumentException("Status cannot be empty");
		} else {
			this.status = status;
		}
	}

	public int getListaprove() {
		return listaprove;
	}

	public void setListaprove(int listaprove) {
		this.listaprove = listaprove;
	}

	public int getListcancel() {
		return listcancel;
	}

	public void setListcancel(int listcancel) {
		this.listcancel = listcancel;
	}

	public LinkStack<LogStock> getUndo() {
		return Undo;
	}

	public void setUndo(LinkStack<LogStock> undo) {
		Undo = undo;
	}

	public LinkStack<LogStock> getRedo() {
		return Redo;
	}

	public void setRedo(LinkStack<LogStock> redo) {
		Redo = redo;
	}

	public LinkQueue<Shipment> getPendingShipment() {
		return pendingShipment;
	}

	public void setPendingShipment(LinkQueue<Shipment> pendingShipment) {
		this.pendingShipment = pendingShipment;
	}

	public CursorApprovedShipment<Shipment> getApprovedShipment() {
		return approvedShipment;
	}

	public void setApprovedShipment(CursorApprovedShipment<Shipment> approvedShipment) {
		this.approvedShipment = approvedShipment;
	}

	public CursorCanceledShipment<Shipment> getCanceledShipment() {
		return canceledShipment;
	}

	public void setCanceledShipment(CursorCanceledShipment<Shipment> canceledShipment) {
		this.canceledShipment = canceledShipment;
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
	public String toString() {
		return productID + "," + name + "," + category.getName() + "," + status;
	}

	@Override
	public int compareTo(Product o) {
		return this.productID.compareToIgnoreCase(o.productID);
	}

}

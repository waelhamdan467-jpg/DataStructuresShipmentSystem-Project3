package application;

import javafx.scene.control.Alert;

public class Category implements Comparable<Category> {

	private static int countCategory = 1;
	private String categoryID;
	private String name;
	private String description;
	private DoubleLinkedList<Product> DoubleProductList;

	public Category() {
	}

	public Category(String categoryID, String name, String description) {
		setCategoryID(categoryID);
		setName(name);
		setDescription(description);
		this.DoubleProductList = new DoubleLinkedList<>();
	}

	public String PrevCategoryIDMazhar() {
		return String.valueOf(countCategory);
	}

	public String IncremantIfAddCategoryID() {
		return String.valueOf(countCategory++);
	}

	public static int getCountCategory() {
		return countCategory;
	}

	public static void setCountCategory(int countCategory) {
		Category.countCategory = countCategory;
	}

	public String getCategoryID() {
		return categoryID;
	}

	public void setCategoryID(String categoryID) {
		if (categoryID == null || categoryID.trim().isEmpty() || !categoryID.matches("\\d+")) {
			displayAlert("Invalid Category ID", "Please Enter a correct Category ID");
			throw new IllegalArgumentException("Please Enter a correct ID");
		} else if (Integer.parseInt(categoryID) < 0) {
			displayAlert("Invalid Category ID",
					"The Category ID number cannot be negative or Zero, Please Enter a correct Category ID");
			throw new IllegalArgumentException(
					"The Category ID number cannot be negative or Zero, Please Enter a correct Category ID");
		} else {
			this.categoryID = categoryID;
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if (name == null || name.trim().isEmpty()) {
			displayAlert("Invalid Name", "Name cannot be empty");
			throw new IllegalArgumentException("Name cannot be empty");
		} else {
			this.name = name;
		}
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		if (description == null || description.trim().isEmpty()) {
			displayAlert("Invalid Description", "Description cannot be empty");
			throw new IllegalArgumentException("Description cannot be empty");
		} else {
			this.description = description;
		}
	}

	DoubleLinkedList<Product> getDoubleProductList() {
		return DoubleProductList;
	}

	public void setDoubleProductList(DoubleLinkedList<Product> doubleProductList) {
		DoubleProductList = doubleProductList;
	}

	@Override
	public String toString() {
		return categoryID + "," + name + "," + description;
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
	public int compareTo(Category o) {
		return this.categoryID.compareTo(o.categoryID);
	}

}

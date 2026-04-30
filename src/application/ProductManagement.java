package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.Scanner;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class ProductManagement extends BorderPane {

	private ButtonStyle style;
	public static TableView<Product> tableViewProduct = new TableView<Product>();
	public static ObservableList<Product> Productlist = FXCollections.observableArrayList();
	private Color color1 = Color.web("#FFFFFF");
	private TextField tsearchProductUpdate, tenterdelete, tentersearchid, tentersearchname, tentersearchCategory;
	private CategoryManagement categorymang;

	public ProductManagement(CategoryManagement categorymang) {
		this.categorymang = categorymang;

		Button addProduct = new Button();
		style = new ButtonStyle(addProduct, "Add Product", 150, 20, 14, "#013063", "#0264D0");
		HBox hsearch = new HBox(10);

		// Action to add a new Product
		addProduct.setOnAction(e -> {
			hsearch.getChildren().clear();
			AddProduct();
		});

		Button updateProduct = new Button();
		style = new ButtonStyle(updateProduct, "Update Product", 150, 20, 14, "#013063", "#0264D0");

		// Action to Update a Product
		updateProduct.setOnAction(e -> {
			hsearch.getChildren().clear();
			Label lenterupdate = new Label("Enter the Product ID to Update it: ");
			lenterupdate.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

			tsearchProductUpdate = new TextField();

			Button buttonclickdelet = new Button();
			buttonclickdelet.setPrefWidth(20);
			buttonclickdelet.setPrefHeight(20);
			style = new ButtonStyle(buttonclickdelet, "tap.png", 20, 20);
			Label lclickdelete = new Label(" Click");
			lclickdelete.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
			VBox vclickdelete = new VBox(5, buttonclickdelet, lclickdelete);

			hsearch.getChildren().addAll(lenterupdate, tsearchProductUpdate, vclickdelete);
			hsearch.setPadding(new Insets(20));

			// Action Update Product
			buttonclickdelet.setOnAction(ee -> {
				UpdateProduct();
			});

		});

		Button deleteProduct = new Button();
		style = new ButtonStyle(deleteProduct, "Delete Product", 150, 20, 14, "#013063", "#0264D0");

		// Action to Delete a Product
		deleteProduct.setOnAction(e -> {
			hsearch.getChildren().clear();
			Label lenterdelete = new Label("Enter the Product ID to Delete it: ");
			lenterdelete.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

			tenterdelete = new TextField();

			Button buttonclickdelet = new Button();
			buttonclickdelet.setPrefWidth(20);
			buttonclickdelet.setPrefHeight(20);
			style = new ButtonStyle(buttonclickdelet, "tap.png", 20, 20);
			Label lclickdelete = new Label(" Click");
			lclickdelete.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
			VBox vclickdelete = new VBox(5, buttonclickdelet, lclickdelete);

			hsearch.getChildren().addAll(lenterdelete, tenterdelete, vclickdelete);
			hsearch.setPadding(new Insets(20));

			// Action Delete Product
			buttonclickdelet.setOnAction(ee -> {
				DeleteProduct();
			});
		});

		// View All Product
		Label lview = new Label("View all Product by: ");
		lview.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 15px;");
		ComboBox<String> comboview = new ComboBox<String>();
		comboview.getItems().addAll("Status (Active)", "Status(Inactive)", "Category");
		style = new ButtonStyle(comboview, 160, 35, 160, 35, 13);
		VBox vview = new VBox(5);
		vview.setPadding(new Insets(5));
		vview.getChildren().addAll(lview, comboview);

		// Action to view all product
		comboview.setOnAction(e -> {
			String choose = comboview.getValue().trim();

			if (choose != null) {
				switch (choose) {
				case "Status (Active)": {
					hsearch.getChildren().clear();
					ActiveProduct();
					break;
				}

				case "Status(Inactive)": {
					hsearch.getChildren().clear();
					InActiveProduct();
					break;
				}

				case "Category": {
					hsearch.getChildren().clear();
					showAllProductsInTable();
					Label lsearchCategory = new Label("Enter the category name to view all its products: ");
					lsearchCategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

					tentersearchCategory = new TextField();

					Button buttonclick = new Button();
					buttonclick.setPrefWidth(20);
					buttonclick.setPrefHeight(20);
					style = new ButtonStyle(buttonclick, "tap.png", 20, 20);
					Label lclick = new Label(" Click");
					lclick.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
					VBox vclick = new VBox(5, buttonclick, lclick);

					hsearch.getChildren().addAll(lsearchCategory, tentersearchCategory, vclick);
					hsearch.setPadding(new Insets(20));

					tentersearchCategory.textProperty().addListener((observable, olde, Wael) -> {
						String searchname = Wael.trim().toLowerCase();

						if (searchname.isEmpty()) {
							showAllProductsInTable();
							return;
						}

						ObservableList<Product> matchCategory = FXCollections.observableArrayList();

						DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
						while (currCategory != categorymang.getDoublecategorylist().getHead()) {
							Category category = currCategory.getData();
							if (category.getName() != null && category.getName().toLowerCase().contains(searchname)) {
								DNode<Product> currProduct = category.getDoubleProductList().getHead().getNext();
								while (currProduct != category.getDoubleProductList().getHead()) {
									matchCategory.add(currProduct.getData());
									currProduct = currProduct.getNext();
								}
							}
							currCategory = currCategory.getNext();
						}

						tableViewProduct.setItems(matchCategory);
					});

					buttonclick.setOnAction(ee -> {
						String searchname = tentersearchCategory.getText().trim().toLowerCase();
						if (searchname.isEmpty()) {
							displayAlert("Input Error", "The Category Name fields are empty, please enter a value !!!");
							return;
						}

						ObservableList<Product> matchCategory = FXCollections.observableArrayList();

						DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
						while (currCategory != categorymang.getDoublecategorylist().getHead()) {
							Category category = currCategory.getData();
							if (category.getName() != null && category.getName().toLowerCase().contains(searchname)) {
								DNode<Product> currProduct = category.getDoubleProductList().getHead().getNext();
								while (currProduct != category.getDoubleProductList().getHead()) {
									matchCategory.add(currProduct.getData());
									currProduct = currProduct.getNext();
								}
							}
							currCategory = currCategory.getNext();
						}

						if (matchCategory.isEmpty()) {
							displayAlert("Not Found", "No Category matches the entered value.");
						} else {
							tableViewProduct.setItems(matchCategory);
						}
					});

					break;
				}

				default:
					throw new IllegalArgumentException("Unexpected value: " + choose);
				}

			} else {
				throw new IllegalArgumentException("Exception Invalid choose ");
			}

		});

		// Search by ID or name
		Label lsearch = new Label("Search by :");
		lsearch.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 15px;");
		ComboBox<String> combosearch = new ComboBox<String>();
		combosearch.getItems().addAll("Product ID", "Product Name");
		style = new ButtonStyle(combosearch, 160, 35, 160, 35, 13);
		VBox vsearch = new VBox(5);
		vsearch.setPadding(new Insets(5));
		vsearch.getChildren().addAll(lsearch, combosearch);

		// Action to Search by ID or name
		combosearch.setOnAction(e -> {
			switch (combosearch.getValue()) {
			case "Product ID": {
				showAllProductsInTable();
				hsearch.getChildren().clear();
				Label lsearchproductid = new Label("Enter the Product ID to Search it: ");
				lsearchproductid.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

				tentersearchid = new TextField();

				Button buttonclick = new Button();
				buttonclick.setPrefWidth(20);
				buttonclick.setPrefHeight(20);
				style = new ButtonStyle(buttonclick, "tap.png", 20, 20);
				Label lclick = new Label(" Click");
				lclick.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
				VBox vclick = new VBox(5, buttonclick, lclick);

				hsearch.getChildren().addAll(lsearchproductid, tentersearchid, vclick);
				hsearch.setPadding(new Insets(20));

				// Action Search Product ID
				buttonclick.setOnAction(ee -> {
					SearchProductID();
				});

				break;
			}
			case "Product Name": {
				hsearch.getChildren().clear();
				showAllProductsInTable();
				Label lsearchproductName = new Label("Enter the Product Name to Search it: ");
				lsearchproductName.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

				tentersearchname = new TextField();

				Button buttonclick = new Button();
				buttonclick.setPrefWidth(20);
				buttonclick.setPrefHeight(20);
				style = new ButtonStyle(buttonclick, "tap.png", 20, 20);
				Label lclick = new Label(" Click");
				lclick.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
				VBox vclick = new VBox(5, buttonclick, lclick);

				hsearch.getChildren().addAll(lsearchproductName, tentersearchname, vclick);
				hsearch.setPadding(new Insets(20));

				tentersearchname.textProperty().addListener((observable, olde, wael) -> {
					String NameProduct = wael.trim().toLowerCase();

					if (NameProduct.isEmpty()) {
						tableViewProduct.setItems(Productlist);
						return;
					}

					ObservableList<Product> matchProduct = FXCollections.observableArrayList();

					DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
					while (currCategory != categorymang.getDoublecategorylist().getHead()) {
						DNode<Product> currProduct = currCategory.getData().getDoubleProductList().getHead().getNext();
						while (currProduct != currCategory.getData().getDoubleProductList().getHead()) {
							Product product = currProduct.getData();
							if (product.getName() != null && product.getName().toLowerCase().contains(NameProduct)) {
								matchProduct.add(product);
							}
							currProduct = currProduct.getNext();
						}
						currCategory = currCategory.getNext();
					}

					tableViewProduct.setItems(matchProduct);
				});

				buttonclick.setOnAction(ee -> {
					String productName = tentersearchname.getText().trim().toLowerCase();

					if (productName.isEmpty()) {
						displayAlert("Input Error", "The Product Name fields are empty, please enter a value !!!");
						return;
					}

					ObservableList<Product> matchProduct = FXCollections.observableArrayList();

					DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
					while (currCategory != categorymang.getDoublecategorylist().getHead()) {
						DNode<Product> currProduct = currCategory.getData().getDoubleProductList().getHead().getNext();
						while (currProduct != currCategory.getData().getDoubleProductList().getHead()) {
							Product product = currProduct.getData();
							if (product.getName() != null && product.getName().toLowerCase().contains(productName)) {
								matchProduct.add(product);
							}
							currProduct = currProduct.getNext();
						}
						currCategory = currCategory.getNext();
					}

					if (matchProduct.isEmpty()) {
						displayAlert("Not Found", "No Product Name matches your search it.");
					} else {
						tableViewProduct.setItems(matchProduct);
					}
				});

				break;
			}

			default:
				throw new IllegalArgumentException("Unexpected value: ");
			}
		});

		// Sort product
		Label lsort = new Label("Sort by :");
		lsort.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 15px;");
		ComboBox<String> combosort = new ComboBox<String>();
		combosort.getItems().addAll("ID", "Name", "Category", "Status");
		style = new ButtonStyle(combosort, 140, 35, 140, 35, 14);
		VBox vsort = new VBox(5);
		vsort.setPadding(new Insets(5));
		vsort.getChildren().addAll(lsort, combosort);

		// Action to sort product
		combosort.setOnAction(e -> {
			String choose = combosort.getValue().trim();

			ObservableList<Product> allProduct = FXCollections.observableArrayList();

			DNode<Category> currentCategory = categorymang.getDoublecategorylist().getHead().getNext();
			while (currentCategory != categorymang.getDoublecategorylist().getHead()) {
				Category category = currentCategory.getData();
				DNode<Product> currentProduct = category.getDoubleProductList().getHead().getNext();

				while (currentProduct != category.getDoubleProductList().getHead()) {
					allProduct.add(currentProduct.getData());
					currentProduct = currentProduct.getNext();
				}

				currentCategory = currentCategory.getNext();
			}

			tableViewProduct.setItems(allProduct);
			tableViewProduct.refresh();

			Comparator<Product> comparator = new Comparator<Product>() {

				@Override
				public int compare(Product o1, Product o2) {
					if (choose != null && !choose.trim().isEmpty()) {
						switch (choose.trim()) {
						case "ID": {
							return o1.getProductID().compareToIgnoreCase(o2.getProductID());
						}
						case "Name": {
							return o1.getName().compareToIgnoreCase(o2.getName());
						}
						case "Category": {
							return o1.getCategory().getName().compareToIgnoreCase(o2.getCategory().getName());
						}
						case "Status": {
							return o1.getStatus().compareToIgnoreCase(o2.getStatus());
						}
						default:
							throw new IllegalArgumentException("Unexpected value: ");
						}

					} else {
						throw new IllegalArgumentException("Exception Invalid choose ");
					}

				}
			};

			FXCollections.sort(allProduct, comparator);
			tableViewProduct.setItems(allProduct);
		});

		HBox hbutton = new HBox(10);
		hbutton.getChildren().addAll(addProduct, updateProduct, deleteProduct);
		hbutton.setPadding(new Insets(20));

		HBox hfinal = new HBox(10, hbutton, vview, vsearch, vsort);

		VBox vmove = new VBox();
		vmove.getChildren().addAll(hfinal, hsearch, ProductTable());

		setCenter(vmove);

	}

	// method to show all InActive Product in the System
	public void InActiveProduct() {
		ObservableList<Product> inactiveProduct = FXCollections.observableArrayList();

		DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
		while (currCategory != categorymang.getDoublecategorylist().getHead()) {
			Category category = currCategory.getData();
			DNode<Product> currProduct = category.getDoubleProductList().getHead().getNext();
			while (currProduct != category.getDoubleProductList().getHead()) {
				Product product = currProduct.getData();
				if (product.getStatus().equalsIgnoreCase("InActive")) {
					inactiveProduct.add(product);
				}
				currProduct = currProduct.getNext();
			}
			currCategory = currCategory.getNext();
		}

		tableViewProduct.setItems(inactiveProduct);
	}

	// method to show all Active Product in the System
	public void ActiveProduct() {
		ObservableList<Product> activeProduct = FXCollections.observableArrayList();

		DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
		while (currCategory != categorymang.getDoublecategorylist().getHead()) {
			Category category = currCategory.getData();
			DNode<Product> currProduct = category.getDoubleProductList().getHead().getNext();
			while (currProduct != category.getDoubleProductList().getHead()) {
				Product product = currProduct.getData();
				if (product.getStatus().equalsIgnoreCase("Active")) {
					activeProduct.add(product);
				}
				currProduct = currProduct.getNext();
			}
			currCategory = currCategory.getNext();
		}

		tableViewProduct.setItems(activeProduct);
	}

	// method to show all product in the table
	public void showAllProductsInTable() {
		ObservableList<Product> allProduct = FXCollections.observableArrayList();

		DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
		while (currCategory != categorymang.getDoublecategorylist().getHead()) {
			Category category = currCategory.getData();
			DNode<Product> currProduct = category.getDoubleProductList().getHead().getNext();

			while (currProduct != category.getDoubleProductList().getHead()) {
				allProduct.add(currProduct.getData());
				currProduct = currProduct.getNext();
			}

			currCategory = currCategory.getNext();
		}

		tableViewProduct.setItems(allProduct);
		tableViewProduct.refresh();
	}

	// method to Search Product ID
	public void SearchProductID() {
		String idproduct = tentersearchid.getText().trim();
		if (idproduct.isEmpty()) {
			displayAlert("Input Error", "The Product ID fields are empty, please enter a value !!!");
			return;
		}
		Product product = null;
		DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
		while (currCategory != categorymang.getDoublecategorylist().getHead()) {
			Category category = currCategory.getData();
			DNode<Product> currProduct = category.getDoubleProductList().getHead().getNext();

			while (currProduct != category.getDoubleProductList().getHead()) {
				if (currProduct.getData().getProductID().equalsIgnoreCase(idproduct)) {
					product = currProduct.getData();
					break;

				}
				currProduct = currProduct.getNext();
			}

			if (product != null) {
				break;
			}

			currCategory = currCategory.getNext();
		}

		if (product == null) {
			displayAlert("Input Error", "The product ID number entered does not exist.");
			return;
		}

		Productlist.clear();
		Productlist.add(product);
		tableViewProduct.setItems(Productlist);
		tableViewProduct.refresh();

		displayAlert1("Success", "The Product ID has been found successfully.");

	}

	// method to Delete a Product
	public void DeleteProduct() {

		String productidsearch = tenterdelete.getText().trim();

		if (productidsearch.isEmpty()) {
			displayAlert("Input Error", "The Product ID fields are empty, please enter a value !!!");
			return;
		}

		Product product = null;

		DNode<Category> currCat = categorymang.getDoublecategorylist().getHead().getNext();

		while (currCat != categorymang.getDoublecategorylist().getHead()) {
			Category currCategory = currCat.getData();
			DNode<Product> currProd = currCategory.getDoubleProductList().getHead().getNext();

			while (currProd != currCategory.getDoubleProductList().getHead()) {
				if (currProd.getData().getProductID().equalsIgnoreCase(productidsearch)) {
					product = currProd.getData();
					break;
				}
				currProd = currProd.getNext();
			}

			if (product != null)
				break;
			currCat = currCat.getNext();
		}

		if (product == null) {
			displayAlert("Search Failed", "The Product ID you entered was not found.");
			return;
		}

		displayAlert1("Success", "The ID has been found successfully.");

		Stage stage = new Stage();
		BorderPane DeleteProductstage = new BorderPane();

		Label lidproduct = new Label("The Product ID :                 ");
		lidproduct.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tidproduct = new TextField(product.getProductID());
		tidproduct.setEditable(false);
		tidproduct.setPrefColumnCount(12);
		HBox h1 = new HBox(10, lidproduct, tidproduct);

		Label lnameproduct = new Label("The Product Name is :       ");
		lnameproduct.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tproductname = new TextField(product.getName());
		tproductname.setEditable(false);
		tproductname.setPrefColumnCount(12);
		HBox h2 = new HBox(10, lnameproduct, tproductname);

		Label lnamecategory = new Label("The Category Name is :     ");
		lnamecategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tcategoryname = new TextField(product.getCategory().getName());
		tcategoryname.setEditable(false);
		tcategoryname.setPrefColumnCount(12);
		HBox h3 = new HBox(10, lnamecategory, tcategoryname);

		Label lstatus = new Label("Enter Status :");
		lstatus.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		ComboBox<String> combostatus = new ComboBox<String>();
		combostatus.getItems().addAll("Active", "InActive");
		combostatus.setEditable(false);
		combostatus.setValue(product.getStatus());
		style = new ButtonStyle(combostatus, 130, 20, 130, 20, 15);
		VBox vstatus = new VBox(5);
		vstatus.setPadding(new Insets(5));
		vstatus.getChildren().addAll(lstatus, combostatus);

		VBox vdeleteProduct = new VBox(20);
		vdeleteProduct.getChildren().addAll(h1, h2, h3);
		vdeleteProduct.setPadding(new Insets(20));

		HBox hdeleteProduct = new HBox(20);
		hdeleteProduct.getChildren().addAll(vdeleteProduct, vstatus);

		Button buttonDeleteProduct = new Button();
		style = new ButtonStyle(buttonDeleteProduct, "Delete", 20, 5, 14, "#013063", "#0264D0");

		Button cancel = new Button();
		style = new ButtonStyle(cancel, "Cancel", 20, 5, 14, "#B00000", "#FF0505");

		HBox hbuttondown = new HBox(10, buttonDeleteProduct, cancel);
		hbuttondown.setAlignment(Pos.CENTER);
		hbuttondown.setPadding(new Insets(0, 0, 10, 0));

		cancel.setOnAction(e -> {
			stage.close();
		});

		final Product finalproduct = product;

		// Action Delete Product data
		buttonDeleteProduct.setOnAction(e -> {
			String productid = tidproduct.getText().trim();
			String productname = tproductname.getText().trim();
			String categoryname = tcategoryname.getText().trim();
			String status = combostatus.getValue().trim();

			try {
				if (productid.isEmpty()) {
					displayAlert("Input Error", "The Product ID fields are empty, please enter a value !!!");
					return;
				}
				if (productname.isEmpty()) {
					displayAlert("Input Error", "The Product Name fields are empty, please enter a value !!!");
					return;
				}

				if (categoryname.isEmpty()) {
					displayAlert("Input Error", "The Category Name fields are empty, please enter a value !!!");
					return;
				}

				if (status.isEmpty()) {
					displayAlert("Input Error", "The status ComboBox are empty, please enter a value !!!");
					return;
				}

				Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
				confirmAlert.setTitle("Confirm Delete");
				confirmAlert.setHeaderText(null);
				confirmAlert.setContentText("Are you sure you want to Delete this product's data?");

				confirmAlert.showAndWait().ifPresent(response -> {
					if (response == ButtonType.OK) {

						DNode<Category> currCategorydelete = categorymang.getDoublecategorylist().getHead().getNext();
						while (currCategorydelete != categorymang.getDoublecategorylist().getHead()) {
							Category catdelete = currCategorydelete.getData();
							DNode<Product> currProductdelete = catdelete.getDoubleProductList().getHead().getNext();
							while (currProductdelete != catdelete.getDoubleProductList().getHead()) {
								if (currProductdelete.getData().getProductID().equalsIgnoreCase(productidsearch)) {
									catdelete.getDoubleProductList().delete(finalproduct);
								}
								currProductdelete = currProductdelete.getNext();
							}
							currCategorydelete = currCategorydelete.getNext();
						}

						tableViewProduct.refresh();
						Productlist.clear();
						DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
						while (currCategory != categorymang.getDoublecategorylist().getHead()) {
							Category category = currCategory.getData();
							DNode<Product> currProduct = category.getDoubleProductList().getHead().getNext();
							while (currProduct != category.getDoubleProductList().getHead()) {
								Productlist.add(currProduct.getData());
								currProduct = currProduct.getNext();
							}
							currCategory = currCategory.getNext();
						}

						tableViewProduct.setItems(Productlist);
						tableViewProduct.refresh();
						saveProducttoFile(Productlist);
						stage.close();

					}
				});

			} catch (Exception exp) {
				displayAlert("Input Error", "Error with Deleted Product !!!!");
			}
		});

		DeleteProductstage.setBackground(new Background(new BackgroundFill(color1, null, null)));
		DeleteProductstage.setLeft(hdeleteProduct);
		DeleteProductstage.setBottom(hbuttondown);

		Scene scene = new Scene(DeleteProductstage, 620, 330);
		stage.setScene(scene);
		stage.setTitle("Delete Product");
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
	}

	// method to Update a Product
	public void UpdateProduct() {

		String productidsearch = tsearchProductUpdate.getText().trim();

		if (productidsearch.isEmpty()) {
			displayAlert("Input Error", "The Product ID fields are empty, please enter a value !!!");
			return;
		}

		Product product = null;

		DNode<Category> currCat = categorymang.getDoublecategorylist().getHead().getNext();

		while (currCat != categorymang.getDoublecategorylist().getHead()) {
			Category currCategory = currCat.getData();
			DNode<Product> currProd = currCategory.getDoubleProductList().getHead().getNext();

			while (currProd != currCategory.getDoubleProductList().getHead()) {
				if (currProd.getData().getProductID().equalsIgnoreCase(productidsearch)) {
					product = currProd.getData();
					break;
				}
				currProd = currProd.getNext();
			}

			if (product != null)
				break;
			currCat = currCat.getNext();
		}

		if (product == null) {
			displayAlert("Search Failed", "The Product ID you entered was not found.");
			return;
		}

		displayAlert1("Success", "The ID has been found successfully.");

		Stage stage = new Stage();
		BorderPane UpdateProductstage = new BorderPane();

		Label lidproduct = new Label("The Product ID :                 ");
		lidproduct.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tidproduct = new TextField(product.getProductID());
		tidproduct.setEditable(false);
		tidproduct.setPrefColumnCount(12);
		HBox h1 = new HBox(10, lidproduct, tidproduct);

		Label lnameproduct = new Label("The Product Name is :       ");
		lnameproduct.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tproductname = new TextField(product.getName());
		tproductname.setPrefColumnCount(12);
		HBox h2 = new HBox(10, lnameproduct, tproductname);

		Label lnamecategory = new Label("The Category Name is :     ");
		lnamecategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tcategoryname = new TextField(product.getCategory().getName());
		tcategoryname.setPrefColumnCount(12);
		HBox h3 = new HBox(10, lnamecategory, tcategoryname);

		Label lstatus = new Label("Enter Status :");
		lstatus.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		ComboBox<String> combostatus = new ComboBox<String>();
		combostatus.getItems().addAll("Active", "InActive");
		combostatus.setValue(product.getStatus());
		style = new ButtonStyle(combostatus, 130, 20, 130, 20, 15);
		VBox vstatus = new VBox(5);
		vstatus.setPadding(new Insets(5));
		vstatus.getChildren().addAll(lstatus, combostatus);

		VBox vupdateProduct = new VBox(20);
		vupdateProduct.getChildren().addAll(h1, h2, h3);
		vupdateProduct.setPadding(new Insets(20));

		HBox hupdateProduct = new HBox(20);
		hupdateProduct.getChildren().addAll(vupdateProduct, vstatus);

		Button buttonUpdateProduct = new Button();
		style = new ButtonStyle(buttonUpdateProduct, "Update", 20, 5, 14, "#013063", "#0264D0");

		Button cancel = new Button();
		style = new ButtonStyle(cancel, "Cancel", 20, 5, 14, "#B00000", "#FF0505");

		HBox hbuttondown = new HBox(10, buttonUpdateProduct, cancel);
		hbuttondown.setAlignment(Pos.CENTER);
		hbuttondown.setPadding(new Insets(0, 0, 10, 0));

		cancel.setOnAction(e -> {
			stage.close();
		});

		final Product finalproduct = product;

		// Action Update Product data
		buttonUpdateProduct.setOnAction(e -> {
			String productid = tidproduct.getText().trim();
			String productname = tproductname.getText().trim();
			String categoryname = tcategoryname.getText().trim();
			String status = combostatus.getValue().trim();

			try {
				if (productid.isEmpty()) {
					displayAlert("Input Error", "The Product ID field is empty, please enter a value!");
					stage.close();
					return;
				}
				if (productname.isEmpty()) {
					displayAlert("Input Error", "The Product Name field is empty, please enter a value!");
					stage.close();
					return;
				}
				if (categoryname.isEmpty()) {
					displayAlert("Input Error", "The Category Name field is empty, please enter a value!");
					stage.close();
					return;
				}
				if (status.isEmpty()) {
					displayAlert("Input Error", "The Status ComboBox is empty, please select a value!");
					stage.close();
					return;
				}

				Category newCategory = ShickCategoryName(categoryname);
				if (newCategory == null) {
					displayAlert("Category Not Found", "The category you entered does not exist.");
					stage.close();
					return;
				}

				Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
				confirmAlert.setTitle("Confirm Update");
				confirmAlert.setHeaderText(null);
				confirmAlert.setContentText("Are you sure you want to update this product's data?");

				confirmAlert.showAndWait().ifPresent(response -> {
					if (response == ButtonType.OK) {

						// delete old category
						Category oldCategory = finalproduct.getCategory();
						if (oldCategory != null && oldCategory.getDoubleProductList() != null) {
							oldCategory.getDoubleProductList().delete(finalproduct);
						}

						// update product data
						finalproduct.setName(productname);
						finalproduct.setStatus(status);
						finalproduct.setCategory(newCategory);

						// add category after update
						if (newCategory.getDoubleProductList() != null) {
							newCategory.getDoubleProductList().addSorted(finalproduct);
						}

						tableViewProduct.refresh();
						Productlist.clear();
						DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
						while (currCategory != categorymang.getDoublecategorylist().getHead()) {
							Category category = currCategory.getData();
							DNode<Product> currProduct = category.getDoubleProductList().getHead().getNext();
							while (currProduct != category.getDoubleProductList().getHead()) {
								Productlist.add(currProduct.getData());
								currProduct = currProduct.getNext();
							}
							currCategory = currCategory.getNext();
						}

						tableViewProduct.setItems(Productlist);
						tableViewProduct.refresh();
						saveProducttoFile(Productlist);
						stage.close();
					}
				});

			} catch (Exception exp) {
				displayAlert("Input Error", "Error while updating product!");
				exp.printStackTrace();
			}
		});

		UpdateProductstage.setBackground(new Background(new BackgroundFill(color1, null, null)));
		UpdateProductstage.setLeft(hupdateProduct);
		UpdateProductstage.setBottom(hbuttondown);

		Scene scene = new Scene(UpdateProductstage, 620, 330);
		stage.setScene(scene);
		stage.setTitle("Update Product");
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
	}

	// method to add a Product
	public void AddProduct() {
		Stage stage = new Stage();
		BorderPane addProductstage = new BorderPane();

		// to increment the Product ID
		String ProductID = new Product().PrevProductIDMazhar();

		Label lidproduct = new Label("The Product ID:                 ");
		lidproduct.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tidproduct = new TextField();
		tidproduct.setEditable(false);
		tidproduct.setText(ProductID);
		tidproduct.setPrefColumnCount(12);
		HBox h1 = new HBox(10, lidproduct, tidproduct);

		Label lnameproduct = new Label("Enter Product Name:        ");
		lnameproduct.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tproductname = new TextField();
		tproductname.setPromptText("Product name");
		tproductname.setPrefColumnCount(12);
		HBox h2 = new HBox(10, lnameproduct, tproductname);

		Label lnamecategory = new Label("Enter Category Name:      ");
		lnamecategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tcategoryname = new TextField();
		tcategoryname.setPromptText("Category name");
		tcategoryname.setPrefColumnCount(12);
		HBox h3 = new HBox(10, lnamecategory, tcategoryname);

		Label lstatus = new Label("Enter Status :");
		lstatus.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		ComboBox<String> combostatus = new ComboBox<String>();
		combostatus.getItems().addAll("Active", "InActive");
		style = new ButtonStyle(combostatus, 130, 20, 130, 20, 15);
		VBox vstatus = new VBox(5);
		vstatus.setPadding(new Insets(5));
		vstatus.getChildren().addAll(lstatus, combostatus);

		VBox vaddProduct = new VBox(20);
		vaddProduct.getChildren().addAll(h1, h2, h3);
		vaddProduct.setPadding(new Insets(20));

		HBox haddProduct = new HBox(20);
		haddProduct.getChildren().addAll(vaddProduct, vstatus);

		Button buttonaddProduct = new Button();
		style = new ButtonStyle(buttonaddProduct, "Add", 20, 5, 14, "#013063", "#0264D0");

		Button cancel = new Button();
		style = new ButtonStyle(cancel, "Cancel", 20, 5, 14, "#B00000", "#FF0505");

		HBox hbuttondown = new HBox(10, buttonaddProduct, cancel);
		hbuttondown.setAlignment(Pos.CENTER);
		hbuttondown.setPadding(new Insets(0, 0, 10, 0));

		cancel.setOnAction(e -> {
			stage.close();
		});

		// Action Add Product data
		buttonaddProduct.setOnAction(e -> {

			String productid = tidproduct.getText().trim();
			String productname = tproductname.getText().trim();
			String categoryname = tcategoryname.getText().trim();
			String status = combostatus.getValue().trim();

			try {
				if (productid.isEmpty()) {
					displayAlert("Input Error", "The Product ID fields are empty, please enter a value !!!");
					return;
				}
				if (productname.isEmpty()) {
					displayAlert("Input Error", "The Product Name fields are empty, please enter a value !!!");
					return;
				}

				if (categoryname.isEmpty()) {
					displayAlert("Input Error", "The Category Name fields are empty, please enter a value !!!");
					return;
				}

				if (status == null || status.trim().isEmpty()) {
					displayAlert("Input Error", "The status ComboBox is empty, please enter a value!");
					return;
				}
				status = status.trim();

				Category ojectcategoryname = ShickCategoryName(categoryname);
				if (ojectcategoryname == null) {
					String newCategoryID = new Category().IncremantIfAddCategoryID();
					Category newCategory = new Category(newCategoryID, categoryname, "No Description");
					categorymang.getDoublecategorylist().addSorted(newCategory);
					displayAlert1("Category Created",
							"The Category ( " + categoryname + " ) does not exist, it was created automatically.");
					ojectcategoryname = newCategory;
				}

				String ProducteID = new Product().IncremantIfAddProductID();
				tidproduct.setText(ProducteID);

				AddProductAction(ProducteID, productname, ojectcategoryname, status);

				Productlist.clear();
				DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
				while (currCategory != categorymang.getDoublecategorylist().getHead()) {
					Category cat = currCategory.getData();
					DNode<Product> currProduct = cat.getDoubleProductList().getHead().getNext();
					while (currProduct != cat.getDoubleProductList().getHead()) {
						Productlist.add(currProduct.getData());
						currProduct = currProduct.getNext();
					}
					currCategory = currCategory.getNext();
				}
				tableViewProduct.setItems(Productlist);
				tableViewProduct.refresh();
				displayAlert1("Added successfully", "Product data added successfully !!!!");
				saveProducttoFile(Productlist);
				stage.close();

			} catch (Exception exp) {
				exp.printStackTrace();
				displayAlert("Input Error", "Error with add Product !!!!");
			}

		});

		addProductstage.setBackground(new Background(new BackgroundFill(color1, null, null)));
		addProductstage.setLeft(haddProduct);
		addProductstage.setBottom(hbuttondown);

		Scene scene = new Scene(addProductstage, 620, 330);
		stage.setScene(scene);
		stage.setTitle("Add Product");
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
	}

	// Method to add product
	public void AddProductAction(String id, String nameProduct, Category category, String status) {
		if (ShickID(id) != null) {
			displayAlert("Error Product ID", "Product ID is already in use");
			return;
		}

		Product newproduct = new Product(id, nameProduct, category, status);

		// to add the category needed
		category.getDoubleProductList().addSorted(newproduct);

		Productlist.clear();
		DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
		while (currCategory != categorymang.getDoublecategorylist().getHead()) {
			Category catgory = currCategory.getData();
			DNode<Product> currProduct = catgory.getDoubleProductList().getHead().getNext();
			while (currProduct != catgory.getDoubleProductList().getHead()) {
				Productlist.add(currProduct.getData());
				currProduct = currProduct.getNext();
			}
			currCategory = currCategory.getNext();
		}
		tableViewProduct.setItems(Productlist);
		tableViewProduct.refresh();
		// saveProducttoFile(Productlist);
		saveProducttoFile();
	}

	// method to test if category is exist
	public Category ShickCategoryName(String categoruid) {

		DNode<Category> curr = categorymang.getDoublecategorylist().getHead().getNext();
		while (curr != categorymang.getDoublecategorylist().getHead()) {
			if (curr.getData().getName().equalsIgnoreCase(categoruid.trim())) {
				return curr.getData();
			}
			curr = curr.getNext();
		}

		return null;
	}

	// method to chick product id
	public Product ShickID(String productid) {

		DNode<Category> current = categorymang.getDoublecategorylist().getHead().getNext();
		while (current != categorymang.getDoublecategorylist().getHead()) {
			Category category = current.getData();
			DNode<Product> productNode = category.getDoubleProductList().getHead().getNext();
			while (productNode != category.getDoubleProductList().getHead()) {
				if (productNode.getData().getProductID().equals(productid)) {
					return productNode.getData();
				}
				productNode = productNode.getNext();
			}
			current = current.getNext();
		}
		return null;
	}

	// method to read data product in file
	public void ReadProducttoFile(Stage primaryStage) throws FileNotFoundException {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Open Product File (Product Data)");
		fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
		File file = fileChooser.showOpenDialog(primaryStage);

		if (file != null) {
			try (Scanner input = new Scanner(file)) {
				while (input.hasNextLine()) {
					String line = input.nextLine().trim();

					if (line.isEmpty()) {
						continue;
					}

					String[] data = line.split(",");
					if (data.length < 4) {
						displayAlert("Format error", "Error reading file, line formatting");
						continue;
					}

					String productid = data[0].trim();
					String name = data[1].trim();
					String categoryname = data[2].trim();
					String status = data[3].trim();

					if (productid.isEmpty() || name.isEmpty() || categoryname.isEmpty() || status.isEmpty()) {
						displayAlert("Input error", "One of the lines in the file is blank");
						continue;
					}

					Category ojectcategoryname = ShickCategoryName(categoryname);
					if (ojectcategoryname == null) {
						String newCategoryID = new Category().IncremantIfAddCategoryID();
						Category newCategory = new Category(newCategoryID, categoryname, "No Description");
						categorymang.getDoublecategorylist().addSorted(newCategory);
						ojectcategoryname = newCategory;
					}

					if (ShickID(productid) != null) {
						displayAlert("Duplicate Product", "Product ID " + productid + " already exists");
						continue;
					}

					AddProductAction(productid, name, ojectcategoryname, status);
				}

				Productlist.clear();
				DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
				while (currCategory != categorymang.getDoublecategorylist().getHead()) {
					Category category = currCategory.getData();
					DNode<Product> currentProduct = category.getDoubleProductList().getHead().getNext();
					while (currentProduct != category.getDoubleProductList().getHead()) {
						Productlist.add(currentProduct.getData());
						currentProduct = currentProduct.getNext();
					}
					currCategory = currCategory.getNext();
				}
				tableViewProduct.setItems(Productlist);
				tableViewProduct.refresh();

				// to set the Product ID
				int max = 0;
				DNode<Category> cat = categorymang.getDoublecategorylist().getHead().getNext();
				while (cat != categorymang.getDoublecategorylist().getHead()) {
					DNode<Product> prod = cat.getData().getDoubleProductList().getHead().getNext();
					while (prod != cat.getData().getDoubleProductList().getHead()) {
						String id = prod.getData().getProductID();
						try {
							int num = Integer.parseInt(id.replace("P", ""));
							if (num > max)
								max = num;
						} catch (NumberFormatException ex) {
							ex.printStackTrace();
						}
						prod = prod.getNext();
					}
					cat = cat.getNext();
				}
				Product.countproduct = max + 1;

				displayAlert1("Successful", "The Product file was read successfully.");

			} catch (Exception e) {
				displayAlert("Error", "Failed to read Product Data from the file");
				e.printStackTrace();
			}
		}
	}

	public void saveProducttoFile() {
		File file = new File("C:\\Users\\waelh\\OneDrive\\Desktop\\Product.txt");

		try (FileWriter writer = new FileWriter(file, false)) {
			DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();

			while (currCategory != categorymang.getDoublecategorylist().getHead()) {
				Category category = currCategory.getData();
				DNode<Product> currProduct = category.getDoubleProductList().getHead().getNext();

				while (currProduct != category.getDoubleProductList().getHead()) {
					Product product = currProduct.getData();
					writer.write(product.getProductID() + "," + product.getName() + "," + category.getName() + ","
							+ product.getStatus() + "\n");
					currProduct = currProduct.getNext();
				}
				currCategory = currCategory.getNext();
			}

		} catch (Exception e) {
			displayAlert("File Error", "Failed to write product data to file.");
			e.printStackTrace();
		}
	}

//	// method to Save the product to file
	public void saveProducttoFile(ObservableList<Product> ProductListe) {
		File file = new File("C:\\Users\\waelh\\OneDrive\\Desktop\\Product.txt");

		try (FileWriter writer = new FileWriter(file, false)) {
			DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();

			ObservableList<String> idproduct = FXCollections.observableArrayList();

			while (currCategory != categorymang.getDoublecategorylist().getHead()) {
				Category category = currCategory.getData();
				DNode<Product> currProduct = category.getDoubleProductList().getHead().getNext();

				while (currProduct != category.getDoubleProductList().getHead()) {
					Product product = currProduct.getData();
					String id = product.getProductID();

					// check if the productID already printed
					boolean alreadyPrinted = false;
					for (String pid : idproduct) {
						if (pid.equals(id)) {
							alreadyPrinted = true;
							break;
						}
					}

					if (!alreadyPrinted) {
						writer.write(product.getProductID() + "," + product.getName() + "," + category.getName() + ","
								+ product.getStatus() + "\n");
						idproduct.add(id);
					}

					currProduct = currProduct.getNext();
				}

				currCategory = currCategory.getNext();
			}

		} catch (Exception e) {
			displayAlert("File Error", "Error to write product data to file.");
			e.printStackTrace();
		}
	}

	// method to display the Product Table
	public VBox ProductTable() {
		// هذا السطر لحذف الاعمدة قبل اضافتها من جديد لتجنب مشكلة تضاعف عدد الاعمدة عند
		// التعديل او حذف الكتاب
		tableViewProduct.getColumns().clear();

		// table column ( we have the all data as needed )
		TableColumn<Product, String> Productid = new TableColumn<Product, String>("Product ID");
		Productid.setCellValueFactory(new PropertyValueFactory<>("productID"));
		Productid.setMinWidth(180);

		TableColumn<Product, String> productname = new TableColumn<Product, String>("Product Name");
		productname.setCellValueFactory(new PropertyValueFactory<>("name"));
		productname.setMinWidth(180);

		TableColumn<Product, String> categoryName = new TableColumn<Product, String>("Category Name");
		categoryName.setCellValueFactory(new PropertyValueFactory<>("categoryName"));
		categoryName.setMinWidth(180);

		TableColumn<Product, String> status = new TableColumn<Product, String>("Status");
		status.setCellValueFactory(new PropertyValueFactory<>("status"));
		status.setMinWidth(180);

		tableViewProduct.getColumns().addAll(Productid, productname, categoryName, status);
		tableViewProduct.setPrefHeight(400);
		tableViewProduct.setStyle("-fx-table-cell-border-color: transparent;-fx-font-size: 16px;");
		tableViewProduct.setMinWidth(800);
		tableViewProduct.setMaxHeight(500);

		VBox vtabel = new VBox(tableViewProduct);
		vtabel.setPadding(new Insets(20, 20, 50, 20));
		return vtabel;
	}

	// this method to class Shipment
	public Product findProductId(String id) {
		DNode<Category> currCat = categorymang.getDoublecategorylist().getHead().getNext();
		while (currCat != categorymang.getDoublecategorylist().getHead()) {
			DNode<Product> currProd = currCat.getData().getDoubleProductList().getHead().getNext();
			while (currProd != currCat.getData().getDoubleProductList().getHead()) {
				if (currProd.getData().getProductID().equals(id)) {
					return currProd.getData();
				}
				currProd = currProd.getNext();
			}
			currCat = currCat.getNext();
		}
		return null;
	}

	// method to display an alert error
	public void displayAlert(String title, String content) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(null); // النص الموجود في العنوان الفرعي (Header)
		alert.setContentText(content);
		alert.showAndWait();
	}

	// method to display an alert information
	public void displayAlert1(String title, String content) {
		Alert success = new Alert(Alert.AlertType.INFORMATION);
		success.setTitle(title);
		success.setHeaderText(null);
		success.setContentText(content);
		success.showAndWait();
	}

	// i am not use it
	public static void RefreshProduct(DoubleLinkedList<Category> categoryList) {
		Productlist.clear();

		DNode<Category> current = categoryList.getHead().getNext();
		while (current != categoryList.getHead()) {
			DNode<Product> prod = current.getData().getDoubleProductList().getHead().getNext();
			while (prod != current.getData().getDoubleProductList().getHead()) {
				Productlist.add(prod.getData());
				prod = prod.getNext();
			}
			current = current.getNext();
		}

		tableViewProduct.setItems(Productlist);
		tableViewProduct.refresh();
	}

	// this method to statistical class
	public String TotalProductInTheSystem() {
		int total = ProductManagement.Productlist.size();
		String res = "The total number of products in the system is : " + total;
		System.out.println(res);
		return res;
	}

	// this method to statistical class (Total Canceled Shipments)
	public String NumberCancelShipment() {
		int count = 0;
		File file = new File("C:\\Users\\waelh\\OneDrive\\Desktop\\Log File.txt");
		try (Scanner scanner = new Scanner(file)) {
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine().trim();

				if (line.isEmpty()) {
					continue;
				}

				String[] parts = line.split("\\|");
				if (parts.length >= 2) {
					String Type = parts[1].trim();

					if (Type.equalsIgnoreCase("Cancel Shipment")) {
						count++;
					}
				}
			}
		} catch (FileNotFoundException e) {
			displayAlert("File Error", "Error to Count Cancel Shipment");
		}

		return "The Total Canceled Shipments is : " + count;
	}

	// this method to statistical class ( Total Incoming Shipments per Product )
	public String TotalComShipmentProduct() {
		String res = "";

		for (Product product : Productlist) {
			int count = product.getPendingShipment().size();
			res += "➤ Product ID: " + product.getProductID() + "\n	- Name: " + product.getName()
					+ "\n	- Incoming Shipments: " + count + "\n-----------------------------------------" + "\n";
		}

		return res;
	}

	// this method to statistical class (Shipment (last 30 days))
	public String Shipment30Dayeee() {
		LocalDate today = LocalDate.now();
		String result = "";

		for (Product product : Productlist) {
			LinkQueue<Shipment> queue = product.getPendingShipment();
			int size = queue.size();

			for (int i = 0; i < size; i++) {
				Shipment shipment = queue.dequeue();

				GregorianCalendar calendee = (GregorianCalendar) shipment.getDate();
				LocalDate date = calendee.toZonedDateTime().toLocalDate();

				queue.enqueue(shipment);

				if (!date.isBefore(today.minusDays(30))) {
					result += "➤ Shipment ID: " + shipment.getShipmentID() + "\n	- Quantity: "
							+ shipment.getQuantity() + "\n	- Date: " + date.toString()
							+ "\n--------------------------------------" + "\n";
				}
			}
		}

		if (result.equals("")) {
			displayAlert1("No Comment", "No shipments in the last 30 days");
			return "No shipments in the last 30 days";
		} else {
			return result;
		}
	}

	// this method to statistical class (Sort by Shipment Volume)
	public String SortShipmentVolume(String productID) {

		Product prode = null;
		for (Product plist : Productlist) {
			if (plist.getProductID().equals(productID)) {
				prode = plist;
				break;
			}
		}

		if (prode == null) {
			displayAlert("Input Error", "The Product ID " + productID + " not found.");
			return null;
		}

		LinkQueue<Shipment> queue = prode.getPendingShipment();
		int size = queue.size();

		ObservableList<Shipment> shipments = FXCollections.observableArrayList();

		for (int i = 0; i < size; i++) {
			Shipment shipo = queue.dequeue();
			shipments.add(shipo);
			queue.enqueue(shipo);
		}

		FXCollections.sort(shipments, (s1, s2) -> Integer.compare(s1.getQuantity(), s2.getQuantity()));

		String res = "";
		for (Shipment s : shipments) {
			res += "➤ Shipment ID: " + s.getShipmentID() + "\n\t- Quantity: " + s.getQuantity()
					+ "\n-----------------------------------\n";
		}

		if (res.equals("")) {
			displayAlert1("No Comment", "No shipments found for Product ID" + productID);
			return "No shipments found for Product ID " + productID;
		}

		return res;
	}

	// this method to statistical class ( Status Summary )
	public String StatusSummary() {
		int active = 0;
		int inactive = 0;

		for (Product product : Productlist) {
			String status = product.getStatus().trim();
			if (status.equals("Active")) {
				active++;
			} else {
				inactive++;
			}
		}

		return "➤ Status Summary :\n" + "  - Active Product : " + active + "\n" + "  - Inactive Product : " + inactive;
	}

	// this method to statistical class ( Shipment with Max Quantity )
	public String ShipmentMaxQuantity() {
		Shipment maxe = null;
		Product proname = null;

		for (Product product : Productlist) {
			LinkQueue<Shipment> queue = product.getPendingShipment();
			int size = queue.size();

			for (int i = 0; i < size; i++) {
				Shipment shipment = queue.dequeue();
				queue.enqueue(shipment);

				if (maxe == null || shipment.getQuantity() > maxe.getQuantity()) {
					maxe = shipment;
					proname = product;
				}
			}
		}

		if (maxe != null && proname != null) {
			return "➤ Shipment with Max Quantity in the System is :\n" + "	- Shipment ID: " + maxe.getShipmentID()
					+ "\n" + "	- Product ID : " + proname.getProductID() + "\n" + "	- Product Name : "
					+ proname.getName() + "\n" + "	- Quantity : " + maxe.getQuantity();
		} else {
			return "No shipment !!!! ";
		}
	}

	// Helper method to calculate a Cancel product
	// Cancel Rate per Category
	public ObservableList<String> ReadCancelProduct() {
		ObservableList<String> cancle = FXCollections.observableArrayList();

		File file = new File("C:\\Users\\waelh\\OneDrive\\Desktop\\Log File.txt");
		try (Scanner scanner = new Scanner(file)) {
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine();
				if (line.contains("Cancel Shipment")) {
					String[] part = line.split("\\|");
					if (part.length >= 4) {
						String productee = part[3].trim();
						cancle.add(productee);
					}
				}
			}
		} catch (FileNotFoundException e) {
			displayAlert("File Error", "Error to Read The ( Cancel File )");
		}

		return cancle;
	}

	// this method to statistical class ( Cancel Rate per Category )
	public String CancelRateCategory() {
		ObservableList<String> canceleid = ReadCancelProduct();
		ObservableList<String> Category = FXCollections.observableArrayList();
		String result = "";

		for (Product product : Productlist) {
			String categoryname = product.getCategory().getName();

			if (!Category.contains(categoryname)) {
				Category.add(categoryname);
				int total = 0;
				int cancel = 0;

				for (Product pro : Productlist) {
					if (pro.getCategory().getName().equals(categoryname)) {
						String pid = pro.getProductID();
						int pend = pro.getPendingShipment().size();
						int cancelele = 0;

						for (String cid : canceleid) {
							if (cid.equals(pid)) {
								cancelele++;
							}
						}
						total += pend + cancelele;
						cancel += cancelele;
					}
				}
				int percent;
				if (total == 0) {
					percent = 0;
				} else {
					percent = (int) ((cancel * 100.0) / total);
				}

				result += "➤ " + categoryname + ": \n 	--> " + cancel + " Canceled out of " + total + " → " + percent
						+ "% " + "------------------------------------------------------\n";
			}
		}

		if (result.isEmpty()) {
			return "No data !!!!! ";
		} else {
			return result;
		}
	}

	// method to report statistical
	public String NumberApproveShipment() {
		int count = 0;
		File file = new File("C:\\Users\\waelh\\OneDrive\\Desktop\\Log File.txt");
		try (Scanner scanner = new Scanner(file)) {
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine().trim();

				if (line.isEmpty()) {
					continue;
				}

				String[] parts = line.split("\\|");
				if (parts.length >= 2) {
					String type = parts[1].trim();

					if (type.equalsIgnoreCase("Approve Shipment")) {
						count++;
					}
				}
			}
		} catch (FileNotFoundException e) {
			displayAlert("File Error", "Error to Count Approve Shipment");
		}

		return "The Total Approved Shipments is : " + count;
	}

	// this method to (Total Shipments in the system)
	public String TotalShipment() {
		int total = 0;

		for (Product product : Productlist) {
			total += product.getPendingShipment().size();
		}

		return "Total Incoming Shipments: " + total;
	}

	// method to print all statistics
	public void ReportallStatistics(Stage stage) {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Save Warehouse Report");
		fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));

		File file = fileChooser.showSaveDialog(stage);

		if (file != null) {
			try (PrintWriter writer = new PrintWriter(file)) {

				String totalProduct = TotalProductInTheSystem();
				String totalShipment = TotalShipment();
				String totalApproveShipment = NumberApproveShipment();
				String totalcancelShipment = NumberCancelShipment();
				String maxQuntity = ShipmentMaxQuantity();
				String cancelRate = CancelRateCategory();
				String statusSummary = StatusSummary();

				writer.println("=========== WAREHOUSE REPORT ===========\n\n");
				writer.println(totalProduct + "\n");
				writer.println(totalShipment + "\n");
				writer.println(totalApproveShipment + "\n");
				writer.println(totalcancelShipment + "\n\n");
				writer.println(maxQuntity + "\n");
				writer.println("Cancel Rate Per Category:\n" + cancelRate);
				writer.println(statusSummary + "\n");

				displayAlert1("Success", "Statistics reports have been printed successfully.");

			} catch (IOException e) {
				displayAlert("Error", "Error to write the report ( WAREHOUSE REPORT )");
			}
		}
	}

	// final method
	public void Printelogetxt() {

		Stage stage = new Stage();

		TextArea area = new TextArea();
		area.setEditable(false);
		area.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		area.setPrefSize(600, 400);

		File file = new File("C:\\Users\\waelh\\OneDrive\\Desktop\\Log File.txt");

		try (Scanner scanner = new Scanner(file)) {
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine().trim();

				if (line.isEmpty()) {
					continue;
				}

				String[] parts = line.split("\\|");
				if (parts.length >= 5) {

					String date = parts[0].trim();
					String type = parts[1].trim();
					String shipmentID = parts[2].trim();
					String productID = parts[3].trim();
					String quantity = parts[4].trim();

					String[] timee = date.split(" ");
					String formate = "";
					if (timee.length >= 1) {
						String[] datee = timee[0].split("-");
						if (datee.length == 3) {
							String day = datee[2];
							String month = datee[1];
							String year = datee[0];
							formate = day + "-" + month + "-" + year;
						}
					}
					String time = "";
					if (timee.length == 2) {
						time = timee[1];
					} else {
						time = "";
					}

					area.appendText("➤ Date: " + formate + " | Time: " + time + "\n");
					area.appendText("	- Operation: " + type + "\n");
					area.appendText("	- Shipment ID: " + shipmentID + "\n");
					area.appendText("	- Product ID: " + productID + "\n");
					area.appendText("	- Quantity: " + quantity + "\n");
					area.appendText("--------------------------------------------------\n");
				}
			}

		} catch (FileNotFoundException e) {
			displayAlert("File Error", "Error to read from the log file !!!! ");
			return;
		}

		VBox root = new VBox(area);
		root.setPadding(new Insets(10));

		area.appendText("*-*-*-*-*-*-*-*-*-*-* The End *-*-*-*-*-*-*-*-*-*-*");

		Scene scene = new Scene(root, 630, 430);
		stage.setTitle("View Log File");
		stage.setScene(scene);
		stage.show();
	}
}

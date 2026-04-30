package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class CategoryManagement extends BorderPane {
	private ButtonStyle style;
	private DoubleLinkedList<Category> Doublecategorylist = new DoubleLinkedList<Category>();
	public static TableView<Category> tableViewCategory = new TableView<Category>();
	public static ObservableList<Category> Categorylist = FXCollections.observableArrayList();
	private Color color1 = Color.web("#FFFFFF");
	private Color color2 = Color.web("#D9F6FF");
	private TextField tsearchCategoryUpdate, tenterdelete, tenterSearch;

	public DoubleLinkedList<Category> getDoublecategorylist() {
		return Doublecategorylist;
	}

	public void setDoublecategorylist(DoubleLinkedList<Category> doublecategorylist) {
		Doublecategorylist = doublecategorylist;
	}
	
	

	public static ObservableList<Category> getCategorylist() {
		return Categorylist;
	}

	public static void setCategorylist(ObservableList<Category> categorylist) {
		Categorylist = categorylist;
	}

	public CategoryManagement() {

		Button addCategory = new Button();
		style = new ButtonStyle(addCategory, "Add Category", 150, 20, 14, "#013063", "#0264D0");
		HBox hsearch = new HBox(10);

		// Action to add a new Category
		addCategory.setOnAction(e -> {
			hsearch.getChildren().clear();
			AddCategoryView();
		});

		Button updateCategory = new Button();
		style = new ButtonStyle(updateCategory, "Update Category", 150, 20, 14, "#013063", "#0264D0");

		// Action to Update a Category
		updateCategory.setOnAction(e -> {
			hsearch.getChildren().clear();
			Label lenterupdate = new Label("Enter the Category ID to Update it: ");
			lenterupdate.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

			tsearchCategoryUpdate = new TextField();

			Button buttonclickdelet = new Button();
			buttonclickdelet.setPrefWidth(20);
			buttonclickdelet.setPrefHeight(20);
			style = new ButtonStyle(buttonclickdelet, "tap.png", 20, 20);
			Label lclickdelete = new Label(" Click");
			lclickdelete.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
			VBox vclickdelete = new VBox(5, buttonclickdelet, lclickdelete);

			hsearch.getChildren().addAll(lenterupdate, tsearchCategoryUpdate, vclickdelete);
			hsearch.setPadding(new Insets(20));

			// Action Update
			buttonclickdelet.setOnAction(ee -> {
				UpdateCategoryView();
			});

		});

		Button deleteCategory = new Button();
		style = new ButtonStyle(deleteCategory, "Delete Category", 150, 20, 14, "#013063", "#0264D0");

		// Action to Delete a Category
		deleteCategory.setOnAction(e -> {
			hsearch.getChildren().clear();
			Label lenterdelete = new Label("Enter the Category ID to Delete it: ");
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

			// Action Delete
			buttonclickdelet.setOnAction(ee -> {
				DeleteCategoryView();

			});
		});

		Button listCategories = new Button();
		style = new ButtonStyle(listCategories, "List Categories", 150, 20, 14, "#013063", "#0264D0");

		listCategories.setOnAction(e -> {
			hsearch.getChildren().clear();

			RadioButton rbtext = new RadioButton("By Text Area");
			rbtext.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 15px;");

			RadioButton rbtable = new RadioButton("By Table View");
			rbtable.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 15px;");

			ToggleGroup tg1 = new ToggleGroup();
			rbtext.setToggleGroup(tg1);
			rbtable.setToggleGroup(tg1);

			HBox hradio = new HBox(20, rbtable, rbtext);

			hsearch.getChildren().addAll(hradio);
			hsearch.setPadding(new Insets(20));

			// Action to show Category Data in the Table view
			rbtable.setOnAction(e2 -> {
				allCategoryinTheTable();
			});

			// Action to show Category Data in the text area
			rbtext.setOnAction(e1 -> {
				listCategoryText();
			});

		});

		Button searchCategory = new Button();
		style = new ButtonStyle(searchCategory, "Search Category", 150, 20, 14, "#013063", "#0264D0");

		// Action to search by name a Category
		searchCategory.setOnAction(e -> {
			hsearch.getChildren().clear();
			Label lentertosearch = new Label("Enter the Category name to Search it: ");
			lentertosearch.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

			tenterSearch = new TextField();

			Button buttonclicksearch = new Button();
			buttonclicksearch.setPrefWidth(20);
			buttonclicksearch.setPrefHeight(20);
			style = new ButtonStyle(buttonclicksearch, "tap.png", 20, 20);
			Label lclickdelete = new Label(" Click");
			lclickdelete.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
			VBox vclickdelete = new VBox(5, buttonclicksearch, lclickdelete);

			hsearch.getChildren().addAll(lentertosearch, tenterSearch, vclickdelete);
			hsearch.setPadding(new Insets(20));

			tenterSearch.textProperty().addListener((observable, wael, value) -> {
				String searchname = value.trim().toLowerCase();

				if (searchname.isEmpty()) {
					tableViewCategory.setItems(Categorylist);
					return;
				}

				ObservableList<Category> listname = FXCollections.observableArrayList();

				for (Category category : Categorylist) {
					if (category.getName() != null && category.getName().toLowerCase().contains(searchname)) {
						listname.add(category);
					}
				}

				tableViewCategory.setItems(listname);
			});
			// Action Search after click the button
			buttonclicksearch.setOnAction(ee -> {
				String searchname = tenterSearch.getText().trim();
				if (searchname.isEmpty()) {
					displayAlert("Error", "Please enter an User name to search");
					return;
				}

				ObservableList<Category> searchnameclick = FXCollections.observableArrayList();
				for (Category category : Categorylist) {
					if (category.getName() != null && category.getName().toLowerCase().contains(searchname)) {
						searchnameclick.add(category);
					}
				}
				if (searchnameclick.isEmpty()) {
					displayAlert("Not Found", "No Category match your search it.");
				} else {
					tableViewCategory.setItems(searchnameclick);
				}
			});
		});

		HBox hbutton = new HBox(10);
		hbutton.getChildren().addAll(addCategory, updateCategory, deleteCategory, searchCategory, listCategories);
		hbutton.setPadding(new Insets(20));

		VBox vv = new VBox();
		vv.getChildren().addAll(hbutton, hsearch);

		VBox vfinal = new VBox(10);
		vfinal.getChildren().addAll(vv, CategoryTable());

		setCenter(vfinal);

	}

	// method to display all Category in the table view
	public void allCategoryinTheTable() {
		// Categorylist.clear();

		DNode<Category> curr = Doublecategorylist.getHead().getNext();
		while (curr != Doublecategorylist.getHead()) {
			Categorylist.add(curr.getData());
			curr = curr.getNext();
		}

		tableViewCategory.setItems(Categorylist);
		tableViewCategory.refresh();
	}

	// method to Display all available categories in the system.
	public void listCategoryText() {
		Stage stage = new Stage();
		BorderPane listCategory = new BorderPane();

		Label llabel = new Label("The categories available in the system are:");
		llabel.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

		TextArea arealist = new TextArea();
		arealist.setMinWidth(520);
		arealist.setMaxWidth(520);
		arealist.setMinHeight(200);
		arealist.setMaxHeight(200);
		arealist.setEditable(false);
		arealist.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");

		VBox vlist = new VBox(10);
		vlist.getChildren().addAll(llabel, arealist);
		vlist.setPadding(new Insets(30, 20, 20, 20));

		DNode<Category> curr = Doublecategorylist.getHead().getNext();
		while (curr != Doublecategorylist.getHead()) {

			Category category = curr.getData();
			arealist.appendText("➤ Category ID : " + category.getCategoryID() + "\n");
			arealist.appendText("	- Name : " + category.getName() + "\n");
			arealist.appendText("	- Description : " + category.getDescription() + "\n");
			arealist.appendText("---------------------------------------------------\n");

			curr = curr.getNext();
		}

		listCategory.setCenter(vlist);
		listCategory.setBackground(new Background(new BackgroundFill(color2, null, null)));

		Scene scene = new Scene(listCategory, 570, 300);
		stage.setScene(scene);
		stage.setTitle("Delete Category");
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
	}

	// method to Delete a Category
	public void DeleteCategoryView() {

		String categoryid = tenterdelete.getText().trim();
		if (categoryid.isEmpty()) {
			displayAlert("Input Error", "The ID fields are empty, please enter a value !!!");
			return;
		}

		DNode<Category> curr = Doublecategorylist.getHead().getNext();
		Category category = null;

		while (curr != Doublecategorylist.getHead()) {
			if (curr.getData().getCategoryID().equals(categoryid)) {
				category = curr.getData();
			}
			curr = curr.getNext();
		}

		if (category == null) {
			displayAlert("Search Failed", "The ID you entered was not found.");
			return;
		}

		displayAlert1("Success", "The ID has been found successfully.");

		Stage stage = new Stage();
		BorderPane updateCategorystage = new BorderPane();

		Label lidcategory = new Label("The Category ID:                 ");
		lidcategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tidcategory = new TextField(category.getCategoryID());
		tidcategory.setEditable(false);
		tidcategory.setPrefColumnCount(14);
		HBox h1 = new HBox(10, lidcategory, tidcategory);

		Label lnamecategory = new Label("The Category Name:           ");
		lnamecategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tcategoryname = new TextField(category.getName());
		tcategoryname.setEditable(false);
		tcategoryname.setPrefColumnCount(14);
		HBox h2 = new HBox(10, lnamecategory, tcategoryname);

		Label ldescriptionCategory = new Label("The Description:                  ");
		ldescriptionCategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tdescriptionCategory = new TextField(category.getDescription());
		tdescriptionCategory.setEditable(false);
		tdescriptionCategory.setPrefColumnCount(14);
		HBox h3 = new HBox(10, ldescriptionCategory, tdescriptionCategory);

		VBox vdeletecategory = new VBox(20);
		vdeletecategory.getChildren().addAll(h1, h2, h3);
		vdeletecategory.setPadding(new Insets(20));

		Button buttonupdatecategory = new Button();
		style = new ButtonStyle(buttonupdatecategory, "Delete", 20, 5, 14, "#013063", "#0264D0");

		Button cancel = new Button();
		style = new ButtonStyle(cancel, "Cancel", 20, 5, 14, "#B00000", "#FF0505");

		HBox hbuttondown = new HBox(10, buttonupdatecategory, cancel);
		hbuttondown.setAlignment(Pos.CENTER);
		hbuttondown.setPadding(new Insets(0, 0, 10, 0));

		// Action to close the Scene
		cancel.setOnAction(e -> {
			stage.close();
		});

		final Category finalcategory = category;

		// Action to Delete Category
		buttonupdatecategory.setOnAction(e -> {
			try {
				Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
				confirmAlert.setTitle("Confirm Deletr");
				confirmAlert.setHeaderText(null);
				confirmAlert.setContentText("Are you sure that this Category data is Deleted ?");
				confirmAlert.showAndWait().ifPresent(ok -> {
					if (ok == ButtonType.OK) {

						Doublecategorylist.delete(finalcategory);
						Categorylist.setAll(Doublecategorylist.tolist());
						tableViewCategory.refresh();
						stage.close();

					}
				});

			} catch (Exception ee) {
				displayAlert("Input Error", "Error with Delete Category");
			}
		});

		updateCategorystage.setBackground(new Background(new BackgroundFill(color1, null, null)));
		updateCategorystage.setLeft(vdeletecategory);
		updateCategorystage.setBottom(hbuttondown);

		Scene scene = new Scene(updateCategorystage, 570, 300);
		stage.setScene(scene);
		stage.setTitle("Delete Category");
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
	}

	// method to Update a Category
	public void UpdateCategoryView() {

		String categoryid = tsearchCategoryUpdate.getText().trim();

		if (categoryid.isEmpty()) {
			displayAlert("Input Error", "The ID fields are empty, please enter a value !!!");
			return;
		}

		DNode<Category> curr = Doublecategorylist.getHead().getNext();
		Category category = null;

		while (curr != Doublecategorylist.getHead()) {
			if (curr.getData().getCategoryID().equals(categoryid)) {
				category = curr.getData();
				break;
			}
			curr = curr.getNext();
		}

		if (category == null) {
			displayAlert("Search Failed", "The ID you entered was not found.");
			return;
		}
		displayAlert1("Success", "The ID has been found successfully.");

		Stage stage = new Stage();
		BorderPane updateCategorystage = new BorderPane();

		Label lidcategory = new Label("The Category ID:                 ");
		lidcategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tidcategory = new TextField(category.getCategoryID());
		tidcategory.setEditable(false);
		tidcategory.setPrefColumnCount(14);
		HBox h1 = new HBox(10, lidcategory, tidcategory);

		Label lnamecategory = new Label("The Category Name:           ");
		lnamecategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tcategoryname = new TextField(category.getName());
		tcategoryname.setPrefColumnCount(14);
		HBox h2 = new HBox(10, lnamecategory, tcategoryname);

		Label ldescriptionCategory = new Label("The Description:                  ");
		ldescriptionCategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tdescriptionCategory = new TextField(category.getDescription());
		tdescriptionCategory.setPrefColumnCount(14);
		HBox h3 = new HBox(10, ldescriptionCategory, tdescriptionCategory);

		VBox vupdatecategory = new VBox(20);
		vupdatecategory.getChildren().addAll(h1, h2, h3);
		vupdatecategory.setPadding(new Insets(20));

		Button buttonupdatecategory = new Button();
		style = new ButtonStyle(buttonupdatecategory, "Update", 20, 5, 14, "#013063", "#0264D0");

		Button cancel = new Button();
		style = new ButtonStyle(cancel, "Cancel", 20, 5, 14, "#B00000", "#FF0505");

		HBox hbuttondown = new HBox(10, buttonupdatecategory, cancel);
		hbuttondown.setAlignment(Pos.CENTER);
		hbuttondown.setPadding(new Insets(0, 0, 10, 0));

		// Action to close the Scene
		cancel.setOnAction(e -> {
			stage.close();
		});

		final Category finalcategory = category;

		// Action to Update data
		buttonupdatecategory.setOnAction(e -> {

			String name = tcategoryname.getText().trim();
			String description = tdescriptionCategory.getText().trim();

			try {
				if (name.isEmpty()) {
					displayAlert("Input Error", "The Name field is empty, please enter a value!");
					stage.close();
					return;
				}

				if (description.isEmpty()) {
					displayAlert("Input Error", "The Description field is empty, please enter a value!");
					stage.close();
					return;
				}

				Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
				confirmAlert.setTitle("Confirm Update");
				confirmAlert.setHeaderText(null);
				confirmAlert.setContentText("Are you sure that this Category data is updated?");

				confirmAlert.showAndWait().ifPresent(ok -> {

					if (ok == ButtonType.OK) {
						finalcategory.setName(name);
						finalcategory.setDescription(description);
						Categorylist.setAll(Doublecategorylist.tolist());
						tableViewCategory.refresh();
						stage.close();
					}
				});

			} catch (Exception ex) {
				displayAlert("Input Error", "Error with update Category");
			}
		});

		updateCategorystage.setBackground(new Background(new BackgroundFill(color1, null, null)));
		updateCategorystage.setLeft(vupdatecategory);
		updateCategorystage.setBottom(hbuttondown);

		Scene scene = new Scene(updateCategorystage, 570, 300);
		stage.setScene(scene);
		stage.setTitle("Update Category");
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
	}

	// method to add a new Category
	public Stage AddCategoryView() {
		Stage stage = new Stage();
		BorderPane addCategorystage = new BorderPane();

		// to increment the Category ID
		String CategoryIDMaz = new Category().PrevCategoryIDMazhar();

		Label lidcategory = new Label("The Category ID:                 ");
		lidcategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tidcategory = new TextField();
		tidcategory.setEditable(false);
		tidcategory.setText(CategoryIDMaz);
		tidcategory.setPrefColumnCount(14);
		HBox h1 = new HBox(10, lidcategory, tidcategory);

		Label lnamecategory = new Label("Enter Category Name:        ");
		lnamecategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tcategoryname = new TextField();
		tcategoryname.setPromptText("Category name");
		tcategoryname.setPrefColumnCount(14);
		HBox h2 = new HBox(10, lnamecategory, tcategoryname);

		Label ldescriptionCategory = new Label("Enter the Description:         ");
		ldescriptionCategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tdescriptionCategory = new TextField();
		tdescriptionCategory.setPromptText("Description");
		tdescriptionCategory.setPrefColumnCount(14);
		HBox h3 = new HBox(10, ldescriptionCategory, tdescriptionCategory);

		VBox vaddcategory = new VBox(20);
		vaddcategory.getChildren().addAll(h1, h2, h3);
		vaddcategory.setPadding(new Insets(20));

		Button buttonaddcategory = new Button();
		style = new ButtonStyle(buttonaddcategory, "Add", 20, 5, 14, "#013063", "#0264D0");

		Button cancel = new Button();
		style = new ButtonStyle(cancel, "Cancel", 20, 5, 14, "#B00000", "#FF0505");

		HBox hbuttondown = new HBox(10, buttonaddcategory, cancel);
		hbuttondown.setAlignment(Pos.CENTER);
		hbuttondown.setPadding(new Insets(0, 0, 10, 0));

		cancel.setOnAction(e -> {
			stage.close();
		});

		// Action Add Category data
		buttonaddcategory.setOnAction(e -> {

			String CategoryID = new Category().IncremantIfAddCategoryID();
			tidcategory.setText(CategoryID);

			String id = tidcategory.getText().trim();
			String name = tcategoryname.getText().trim();
			String description = tdescriptionCategory.getText().trim();

			try {
				if (id.isEmpty()) {
					displayAlert("Input Error", "The Category ID fields are empty, please enter a value !!!");
					return;
				}
				if (name.isEmpty()) {
					displayAlert("Input Error", "The Name fields are empty, please enter a value !!!");
					return;
				}
				if (description.isEmpty()) {
					displayAlert("Input Error", "The description fields are empty, please enter a value !!!");
					return;
				}

				AddCategoryAction(CategoryID, name, description);
				Categorylist.setAll(Doublecategorylist.tolist());
				tableViewCategory.setItems(Categorylist);
				tableViewCategory.refresh();
				stage.close();

			} catch (Exception exp) {
				displayAlert("Input Error", "Error with add Category !!!!");
			}

		});

		addCategorystage.setBackground(new Background(new BackgroundFill(color1, null, null)));
		addCategorystage.setLeft(vaddcategory);
		addCategorystage.setBottom(hbuttondown);

		Scene scene = new Scene(addCategorystage, 570, 300);
		stage.setScene(scene);
		stage.setTitle("Add Category");
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		return stage;
	}

	// method to add A category in the system
	public void AddCategoryAction(String id, String name, String description) {
		if (ShickID(id) != null) {
			displayAlert("Error Category ID", "Category ID is already in use");
			return;
		}

		if (ShickCategoryName(name) != null) {
			displayAlert("Error Category Name", "Category Name is already in use");
			return;
		}

		Category newcategory = new Category(id, name, description);
		Doublecategorylist.addSorted(newcategory);
		Categorylist.add(newcategory);
//		ProductManagement.RefreshProduct(Doublecategorylist);

		displayAlert1("Added successfully", "Category data added successfully !!!!");
	}

	// method to chick category id
	public Category ShickID(String categoruid) {

		DNode<Category> curr = Doublecategorylist.getHead().getNext();
		while (curr != Doublecategorylist.getHead()) {
			if (curr.getData().getCategoryID().equals(categoruid)) {
				return curr.getData();
			}
			curr = curr.getNext();
		}

		return null;
	}

	// method to chick category name
	public Category ShickCategoryName(String categoruid) {

		DNode<Category> curr = Doublecategorylist.getHead().getNext();
		while (curr != Doublecategorylist.getHead()) {
			if (curr.getData().getName().equalsIgnoreCase(categoruid.trim())) {
				return curr.getData();
			}
			curr = curr.getNext();
		}

		return null;
	}

	// method to display the Category Table
	public VBox CategoryTable() {
		// هذا السطر لحذف الاعمدة قبل اضافتها من جديد لتجنب مشكلة تضاعف عدد الاعمدة عند
		// التعديل او حذف الكتاب
		tableViewCategory.getColumns().clear();

		// table column ( we have the all data as needed )
		TableColumn<Category, String> categoryid = new TableColumn<Category, String>("Category ID");
		categoryid.setCellValueFactory(new PropertyValueFactory<>("categoryID"));
		categoryid.setMinWidth(180);

		TableColumn<Category, String> Categoryname = new TableColumn<Category, String>("Name");
		Categoryname.setCellValueFactory(new PropertyValueFactory<>("name"));
		Categoryname.setMinWidth(180);

		TableColumn<Category, String> description = new TableColumn<Category, String>("Description");
		description.setCellValueFactory(new PropertyValueFactory<>("description"));
		description.setMinWidth(180);

		tableViewCategory.getColumns().addAll(categoryid, Categoryname, description);
		tableViewCategory.setPrefHeight(400);
		tableViewCategory.setStyle("-fx-table-cell-border-color: transparent;-fx-font-size: 16px;");
		tableViewCategory.setMinWidth(800);
		tableViewCategory.setMaxHeight(500);

		VBox vtabel = new VBox(tableViewCategory);
		vtabel.setPadding(new Insets(20, 20, 50, 20));
		return vtabel;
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

}

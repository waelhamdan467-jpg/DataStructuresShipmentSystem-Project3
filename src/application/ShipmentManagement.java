package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Scanner;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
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

public class ShipmentManagement extends BorderPane {

	private ButtonStyle style;
	public static TableView<Shipment> tableViewShipment = new TableView<Shipment>();
	public static ObservableList<Shipment> Shipmentlist = FXCollections.observableArrayList();
	public static TableView<Shipment> tableApproveShipment = new TableView<Shipment>();
	public static ObservableList<Shipment> ShipmentApprovelist = FXCollections.observableArrayList();
	public static TableView<Shipment> tableCancelShipment = new TableView<Shipment>();
	public static ObservableList<Shipment> ShipmentCancellist = FXCollections.observableArrayList();
	private Color color1 = Color.web("#FFFFFF");
	private TextField tenterApprove, tenterCancel, tProductID, tViewHestory;
	private ProductManagement productmang;
	private CategoryManagement categorymang;
	private Product product;
	private VBox vroot;

	public ShipmentManagement(CategoryManagement categorymang, ProductManagement productmang) {

		this.productmang = productmang;
		this.categorymang = categorymang;

		HBox hmove = new HBox(10);
		HBox hbutton = new HBox(10);

		Label lproductid = new Label("Enter your Product ID to manage your Shipment : ");
		tProductID = new TextField();
		lproductid.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		tProductID.setPrefColumnCount(12);
		tProductID.setMaxWidth(250);
		tProductID.setMaxHeight(30);
		tProductID.setPromptText("Product ID");
		Button buttonclick = new Button();
		buttonclick.setPrefWidth(20);
		buttonclick.setPrefHeight(20);
		style = new ButtonStyle(buttonclick, "tap.png", 20, 20);
		Label lclick = new Label(" Click");
		lclick.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
		VBox vclick = new VBox(5, buttonclick, lclick);
		HBox h1 = new HBox(10, lproductid, tProductID, vclick);
		h1.setPadding(new Insets(20));

		VBox table = productmang.ProductTable();
		VBox venter = new VBox(h1, table);

		// Action to Search Product ID
		buttonclick.setOnAction(e -> {
			String enteredId = tProductID.getText().trim();

			if (enteredId.isEmpty()) {
				displayAlert("Input Error", "Please enter a Product ID!");
				return;
			}
			product = productmang.findProductId(enteredId);

			if (product == null) {
				displayAlert("Product Not Found", "No product found with the given ID.");
				return;
			}

			Shipmentlist.clear();

			LinkQueue<Shipment> queue = product.getPendingShipment();
			int size = queue.size();

			for (int i = 0; i < size; i++) {
				Shipment ship = queue.dequeue();
				queue.enqueue(ship);
				Shipmentlist.add(ship);
			}

			tableViewShipment.setItems(Shipmentlist);
			tableViewShipment.refresh();

			vroot.getChildren().clear();
			vroot.getChildren().addAll(hbutton, hmove, TableShipment());
		});

		Button addShipment = new Button();
		style = new ButtonStyle(addShipment, "Add Shipment", 150, 20, 14, "#013063", "#0264D0");

		// Action to add a new Shipment
		addShipment.setOnAction(e -> {
			hmove.getChildren().clear();
			String id = tProductID.getText().trim();
			if (id.isEmpty()) {
				displayAlert("Input Error", "Please enter a Product ID to Management Shipment");
				return;
			}
			AddShipmentView(id);

		});

		Button ApproveShipment = new Button();
		style = new ButtonStyle(ApproveShipment, "Approve Shipment", 150, 20, 14, "#013063", "#0264D0");

		// Action to Approve a Shipment
		ApproveShipment.setOnAction(e -> {
			hmove.getChildren().clear();
			Label lenterupdate = new Label("Enter the Shipment ID to Approve it: ");
			lenterupdate.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

			tenterApprove = new TextField();

			Button buttonclickdelet = new Button();
			buttonclickdelet.setPrefWidth(20);
			buttonclickdelet.setPrefHeight(20);
			style = new ButtonStyle(buttonclickdelet, "tap.png", 20, 20);
			Label lclickdelete = new Label(" Click");
			lclickdelete.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
			VBox vclickdelete = new VBox(5, buttonclickdelet, lclickdelete);

			hmove.getChildren().addAll(lenterupdate, tenterApprove, vclickdelete);
			hmove.setPadding(new Insets(20));

			// Action Approve Shipment
			buttonclickdelet.setOnAction(ee -> {
				ApproveSlipment(tenterApprove);
			});

		});

		Button CancelShipment = new Button();
		style = new ButtonStyle(CancelShipment, "Cancel Shipment", 150, 20, 14, "#013063", "#0264D0");

		// Action to Cancel a Shipment
		CancelShipment.setOnAction(e -> {
			hmove.getChildren().clear();
			Label lentercancel = new Label("Enter the Shipment ID to Cancel it: ");
			lentercancel.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

			tenterCancel = new TextField();

			Button buttonclickdelet = new Button();
			buttonclickdelet.setPrefWidth(20);
			buttonclickdelet.setPrefHeight(20);
			style = new ButtonStyle(buttonclickdelet, "tap.png", 20, 20);
			Label lclickdelete = new Label(" Click");
			lclickdelete.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
			VBox vclickdelete = new VBox(5, buttonclickdelet, lclickdelete);

			hmove.getChildren().addAll(lentercancel, tenterCancel, vclickdelete);
			hmove.setPadding(new Insets(20));

			// Action Cancel Shipment
			buttonclickdelet.setOnAction(ee -> {
				CancelSlipment(tenterCancel);
			});
		});

		Button buttonUndo = new Button();
		style = new ButtonStyle(buttonUndo, "Undo Action", 150, 20, 14, "#013063", "#0264D0");

		// Action to View Undo Last Action
		buttonUndo.setOnAction(e -> {
			hmove.getChildren().clear();
			UndoAction();
		});

		Button buttonRedo = new Button();
		style = new ButtonStyle(buttonRedo, "Redo Action", 150, 20, 14, "#013063", "#0264D0");

		// Action to View Undo Last Action
		buttonRedo.setOnAction(e -> {
			hmove.getChildren().clear();
			RedoAction();

		});

		Button buttonviewHistory = new Button();
		style = new ButtonStyle(buttonviewHistory, "View History", 150, 20, 14, "#013063", "#0264D0");

		// Action to View History
		buttonviewHistory.setOnAction(e -> {
			hmove.getChildren().clear();
			Label lviewHestory = new Label("Enter N to display the latest N records from the undo stack: ");
			lviewHestory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

			tViewHestory = new TextField();

			Button buttonclickdelet = new Button();
			buttonclickdelet.setPrefWidth(20);
			buttonclickdelet.setPrefHeight(20);
			style = new ButtonStyle(buttonclickdelet, "tap.png", 20, 20);
			Label lclickdelete = new Label(" Click");
			lclickdelete.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
			VBox vclickdelete = new VBox(5, buttonclickdelet, lclickdelete);

			hmove.getChildren().addAll(lviewHestory, tViewHestory, vclickdelete);
			hmove.setPadding(new Insets(20));

			// Action to view History
			buttonclickdelet.setOnAction(ee -> {
				String entere = tViewHestory.getText().trim();

				if (entere.isEmpty() || !entere.matches("\\d+")) {
					displayAlert("Input Error", "Please enter a positive integer !");
					return;
				}

				int number = Integer.parseInt(entere);
				ChangeHistory(number);
			});

		});

		hbutton.getChildren().addAll(addShipment, ApproveShipment, CancelShipment, buttonUndo, buttonRedo,
				buttonviewHistory);
		hbutton.setPadding(new Insets(20));

		vroot = new VBox(10);
		vroot.getChildren().addAll(h1, venter);
		setCenter(vroot);

	}

	// Method Action Undo
	public void UndoAction() {
		if (product == null) {
			displayAlert("Error", "No product selected!");
			return;
		}

		LogStock undo = product.getUndo().pop();
		if (undo == null) {
			displayAlert("Undo Error", "No actions to undo.");
			return;
		}

		Shipment shipment = undo.getShipment();
		String type = undo.getType();

		if (type.equals("Approve")) {
			product.getApprovedShipment().deleteitem(shipment.getShipmentID(), product.getListaprove());
		} else if (type.equals("Cancel")) {

			product.getCanceledShipment().deleteitem(shipment.getShipmentID(), product.getListcancel());
		}

		product.getPendingShipment().enqueue(shipment);
		Shipmentlist.add(shipment);
		tableViewShipment.refresh();

		product.getRedo().push(undo);
	}

	// method Action Redo
	public void RedoAction() {
		if (product == null) {
			displayAlert("Error", "No product selected!");
			return;
		}

		LogStock redo = product.getRedo().pop();
		if (redo == null) {
			displayAlert("Redo Error", "No actions to redo.");
			return;
		}

		Shipment shipment = redo.getShipment();
		String type = redo.getType();

		if (type.equals("Approve")) {
			product.getApprovedShipment().addFirst(shipment, product.getListaprove());
		} else if (type.equals("Cancel")) {
			product.getCanceledShipment().addFirst(shipment, product.getListcancel());
		}

		LinkQueue<Shipment> queue = product.getPendingShipment();
		int size = queue.size();
		for (int i = 0; i < size; i++) {
			Shipment s = queue.dequeue();
			if (!s.getShipmentID().equalsIgnoreCase(shipment.getShipmentID())) {
				queue.enqueue(s);
			}
		}

		Shipmentlist.clear();
		for (int i = 0; i < queue.size(); i++) {
			Shipment s = queue.dequeue();
			queue.enqueue(s);
			Shipmentlist.add(s);
		}
		tableViewShipment.refresh();

		product.getUndo().push(redo);
	}

	// method to view Last N Change History ( Undo Stack )
	public void ChangeHistory(int N) {
		if (product == null) {
			displayAlert("Error", "The Product is null !!!!");
			return;
		}

		LinkStack<LogStock> undo = product.getUndo();
		LinkStack<LogStock> temp = new LinkStack<>();

		Stage stage = new Stage();

		Label ltitle = new Label("Last " + N + " Stock Changes is :");
		ltitle.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

		TextArea textArea = new TextArea();
		textArea.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		textArea.setEditable(false);
		textArea.setWrapText(true);
		textArea.setPrefSize(500, 300);

		int count = 0;
		while (!undo.isEmpty() && count < N) {
			LogStock log = undo.pop();
			temp.push(log);

			Shipment shipe = log.getShipment();
			String type = log.getType();
			Calendar date = shipe.getDate();

			String formate = String.format("%04d-%02d-%02d", date.get(Calendar.YEAR), date.get(Calendar.MONTH) + 1,
					date.get(Calendar.DAY_OF_MONTH));

			textArea.appendText("➤ Action: " + type + "\n");
			textArea.appendText("	- Shipment ID: " + shipe.getShipmentID() + "\n");
			textArea.appendText("	- Product ID: " + shipe.getProductID() + "\n");
			textArea.appendText("	- Quantity: " + shipe.getQuantity() + "\n");
			textArea.appendText("	- Date: " + formate + "\n");
			textArea.appendText("---------------------------\n");

			count++;
		}

		while (!temp.isEmpty()) {
			undo.push(temp.pop());
		}

		VBox box = new VBox(10);
		box.setPadding(new Insets(20));
		box.getChildren().addAll(ltitle, textArea);

		Scene scene = new Scene(box, 600, 400);
		stage.setScene(scene);
		stage.setTitle("View Stock Change History");
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
	}

	// method to Approve Shipment
	public void ApproveSlipment(TextField tshipmentid) {
		String shipmentid = tshipmentid.getText().trim();
		if (shipmentid.isEmpty()) {
			displayAlert("Input Error", "Please enter a Shipment ID!");
			return;
		}

		if (product == null) {
			displayAlert("Error", "No product selected!");
			return;
		}

		LinkQueue<Shipment> queue = product.getPendingShipment();
		int size = queue.size();
		boolean found = false;
		Shipment shipment = null;

		for (int i = 0; i < size; i++) {
			Shipment temp = queue.dequeue();

			if (temp.getShipmentID().equalsIgnoreCase(shipmentid)) {
				shipment = temp;

				product.getApprovedShipment().addFirst(shipment, product.getListaprove());
				ShipmentApprovelist.add(shipment);
				SaveLogFile(new LogStock("Approve Shipment", shipment));

				displayAlert1("Success", "Shipment " + shipmentid + " has been approved!");
				found = true;
			} else {
				queue.enqueue(temp);
			}
		}

		if (!found) {
			displayAlert("Not Found", "Shipment ID " + shipmentid + " not found");
			return;
		}

		Shipmentlist.clear();
		int afterSize = queue.size();
		for (int i = 0; i < afterSize; i++) {
			Shipment ship = queue.dequeue();
			queue.enqueue(ship);
			Shipmentlist.add(ship);
		}

		tableViewShipment.setItems(Shipmentlist);
		tableViewShipment.refresh();

		ShipmentApprovelist.clear();
		int approv = product.getListaprove();
		CursorApprovedShipment<Shipment> approveee = product.getApprovedShipment();
		int curr = approveee.cursorArray[approv].getNext();

		while (curr != 0) {
			Shipment s = approveee.cursorArray[curr].getData();
			ShipmentApprovelist.add(s);
			curr = approveee.cursorArray[curr].getNext();
		}

		tableApproveShipment.setItems(ShipmentApprovelist);
		tableApproveShipment.refresh();
		TableApproveShipment();

		product.getUndo().push(new LogStock("Approve", shipment));
		product.getRedo().clear();
	}

	// method to cancel a shipment
	public void CancelSlipment(TextField tshipmentid) {
		String shipmentid = tshipmentid.getText().trim();
		if (shipmentid.isEmpty()) {
			displayAlert("Input Error", "Please enter a Shipment ID!");
			return;
		}

		if (product == null) {
			displayAlert("Error", "No product selected!");
			return;
		}

		LinkQueue<Shipment> queue = product.getPendingShipment();
		int size = queue.size();
		boolean found = false;
		Shipment shipment = null;

		for (int i = 0; i < size; i++) {
			Shipment temp = queue.dequeue();

			if (temp.getShipmentID().equalsIgnoreCase(shipmentid)) {
				shipment = temp;

				product.getCanceledShipment().addFirst(shipment, product.getListcancel());
				ShipmentCancellist.add(shipment);
				SaveLogFile(new LogStock("Cancel Shipment", shipment));

				displayAlert1("Success", "Shipment " + shipmentid + " has been Cancel!");
				found = true;
			} else {
				queue.enqueue(temp);
			}
		}

		if (!found) {
			displayAlert("Not Found", "Shipment ID " + shipmentid + " not found !!");
			return;
		}

		Shipmentlist.clear();
		int afterSize = queue.size();
		for (int i = 0; i < afterSize; i++) {
			Shipment ship = queue.dequeue();
			queue.enqueue(ship);
			Shipmentlist.add(ship);
		}
		tableViewShipment.setItems(Shipmentlist);
		tableViewShipment.refresh();

		ShipmentCancellist.clear();
		int cancel = product.getListcancel();
		CursorCanceledShipment<Shipment> cancelee = product.getCanceledShipment();
		int curr = cancelee.cursorArray[cancel].getNext();

		while (curr != 0) {
			Shipment s = cancelee.cursorArray[curr].getData();
			ShipmentCancellist.add(s);
			curr = cancelee.cursorArray[curr].getNext();
		}

		tableCancelShipment.setItems(ShipmentCancellist);
		tableCancelShipment.refresh();
		TableCancelShipment();
		saveShipmenttoFile();

		// push undo stack
		product.getUndo().push(new LogStock("Cancel", shipment));
		product.getRedo().clear();
	}

	// method to show the Cancel Shipment Table
	public Stage TableCancelShipment() {
		Stage stage = new Stage();
		tableCancelShipment.getColumns().clear();

		// table column ( we have the all data as needed )
		TableColumn<Shipment, String> Shipmentid = new TableColumn<Shipment, String>("Shipment ID");
		Shipmentid.setCellValueFactory(new PropertyValueFactory<>("shipmentID"));
		Shipmentid.setMinWidth(150);

		TableColumn<Shipment, String> ProductID = new TableColumn<Shipment, String>("Product ID");
		ProductID.setCellValueFactory(new PropertyValueFactory<>("productID"));
		ProductID.setMinWidth(150);

		TableColumn<Shipment, String> quantity = new TableColumn<Shipment, String>("Quantity");
		quantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
		quantity.setMinWidth(150);

		TableColumn<Shipment, String> date = new TableColumn<Shipment, String>("Date");
		date.setCellValueFactory(cellData -> {
			Calendar calend = cellData.getValue().getDate();
			if (date != null) {
				String formattedDate = String.format("%04d-%02d-%02d", calend.get(Calendar.YEAR),
						calend.get(Calendar.MONTH) + 1, calend.get(Calendar.DAY_OF_MONTH));
				return new SimpleStringProperty(formattedDate);
			} else {
				return new SimpleStringProperty("-----");
			}
		});
		date.setMinWidth(150);

		tableCancelShipment.getColumns().addAll(Shipmentid, ProductID, quantity, date);
		tableCancelShipment.setPrefHeight(350);
		tableCancelShipment.setStyle("-fx-table-cell-border-color: transparent;-fx-font-size: 16px;");
		tableCancelShipment.setMinWidth(730);
		tableCancelShipment.setMaxHeight(350);

		VBox vtabel = new VBox(tableCancelShipment);
		vtabel.setPadding(new Insets(20, 20, 40, 20));

		Scene scene = new Scene(vtabel, 770, 370);
		stage.setScene(scene);
		stage.setTitle("Cancel Shipment");
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		return stage;
	}

	// method to show the Approve Shipment Table
	public Stage TableApproveShipment() {
		Stage stage = new Stage();
		tableApproveShipment.getColumns().clear();

		// table column ( we have the all data as needed )
		TableColumn<Shipment, String> Shipmentid = new TableColumn<Shipment, String>("Shipment ID");
		Shipmentid.setCellValueFactory(new PropertyValueFactory<>("shipmentID"));
		Shipmentid.setMinWidth(150);

		TableColumn<Shipment, String> ProductID = new TableColumn<Shipment, String>("Product ID");
		ProductID.setCellValueFactory(new PropertyValueFactory<>("productID"));
		ProductID.setMinWidth(150);

		TableColumn<Shipment, String> quantity = new TableColumn<Shipment, String>("Quantity");
		quantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
		quantity.setMinWidth(150);

		TableColumn<Shipment, String> date = new TableColumn<Shipment, String>("Date");
		date.setCellValueFactory(cellData -> {
			Calendar calend = cellData.getValue().getDate();
			if (date != null) {
				String formattedDate = String.format("%04d-%02d-%02d", calend.get(Calendar.YEAR),
						calend.get(Calendar.MONTH) + 1, calend.get(Calendar.DAY_OF_MONTH));
				return new SimpleStringProperty(formattedDate);
			} else {
				return new SimpleStringProperty("-----");
			}
		});
		date.setMinWidth(150);

		tableApproveShipment.getColumns().addAll(Shipmentid, ProductID, quantity, date);
		tableApproveShipment.setPrefHeight(350);
		tableApproveShipment.setStyle("-fx-table-cell-border-color: transparent;-fx-font-size: 16px;");
		tableApproveShipment.setMinWidth(730);
		tableApproveShipment.setMaxHeight(350);

		VBox vtabel = new VBox(tableApproveShipment);
		vtabel.setPadding(new Insets(20, 20, 40, 20));

		Scene scene = new Scene(vtabel, 770, 370);
		stage.setScene(scene);
		stage.setTitle("Approve Shipment");
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		return stage;
	}

	// method to return the Shipment by ID
	public Shipment SearchShipmentID(TextField tshipmentid) {

		String sipmentid = tshipmentid.getText().trim();
		DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();

		while (currCategory != categorymang.getDoublecategorylist().getHead()) {
			DNode<Product> currProduct = currCategory.getData().getDoubleProductList().getHead().getNext();

			while (currProduct != currCategory.getData().getDoubleProductList().getHead()) {
				Product product = currProduct.getData();
				LinkQueue<Shipment> queue = product.getPendingShipment();

				int size = queue.size();
				for (int i = 0; i < size; i++) {
					Shipment shipment = queue.dequeue();
					queue.enqueue(shipment);

					if (shipment.getShipmentID().equalsIgnoreCase(sipmentid)) {
						return shipment;
					}
				}

				currProduct = currProduct.getNext();
			}

			currCategory = currCategory.getNext();
		}

		return null;
	}

	// method to add a new Shipment
	public Stage AddShipmentView(String productid) {
		Stage stage = new Stage();
		BorderPane addShipmentstage = new BorderPane();

		// to increment the Shipment ID
		String ShipmentIDMaz = new Shipment().PrevShipmentIDMazhar();

		Label lidShipment = new Label("The Shipment ID:           ");
		lidShipment.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tishipment = new TextField();
		tishipment.setEditable(false);
		tishipment.setText(ShipmentIDMaz);
		tishipment.setPrefColumnCount(14);
		HBox h1 = new HBox(10, lidShipment, tishipment);

		Label lproductid = new Label("The Product ID:              ");
		lproductid.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tproductid = new TextField();
		tproductid.setEditable(false);
		tproductid.setText(productid);
		tproductid.setPrefColumnCount(14);
		HBox h2 = new HBox(10, lproductid, tproductid);

		Label lQuantity = new Label("Enter the Quantity:        ");
		lQuantity.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		TextField tQuantity = new TextField();
		tQuantity.setPromptText("Quantity");
		tQuantity.setPrefColumnCount(14);
		HBox h3 = new HBox(10, lQuantity, tQuantity);

		Label ldate = new Label("Enter the Date: ");
		ldate.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		ldate.setPrefWidth(120);
		DatePicker date = new DatePicker();
		date.setStyle("-fx-font-size: 14px;-fx-font-weight: bold; -fx-text-fill: white;");
		date.setPrefWidth(150);
		date.setPrefHeight(25);
		date.setPromptText("Enter Date");
		date.getEditor().setEditable(false);
		date.setOnAction(e -> {
			LocalDate selectedDate = date.getValue();
			if (selectedDate != null) {
				date.getEditor().setText(selectedDate.toString());
				date.getEditor().setEditable(false);
			}
		});

		HBox h4 = new HBox(70, ldate, date);

		VBox vaddcategory = new VBox(20);
		vaddcategory.getChildren().addAll(h1, h2, h3, h4);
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

		// Action Add Shipment data
		buttonaddcategory.setOnAction(e -> {

			String Shipmentid = tishipment.getText().trim();
			String Productid = tproductid.getText().trim();
			String dateShipment = date.getEditor().getText().trim();

			try {
				if (Shipmentid.isEmpty()) {
					displayAlert("Input Error", "The Shipment ID fields are empty, please enter a value !!!");
					return;
				}
				if (Productid.isEmpty()) {
					displayAlert("Input Error", "The Product ID fields are empty, please enter a value !!!");
					return;
				}
				if (tQuantity.getText().trim().isEmpty()) {
					displayAlert("Input Error", "The Quantity field is empty, please enter a value!");
					return;
				}

				int quantitye;
				try {
					quantitye = Integer.parseInt(tQuantity.getText().trim());
					if (quantitye <= 0) {
						displayAlert("Input Error", "Quantity must be greater than zero");
						return;
					}
				} catch (NumberFormatException ex) {
					displayAlert("Input Error", "Please enter a valid number for quantity");
					return;
				}

				if (dateShipment.isEmpty()) {
					displayAlert("Input Error", "The Date Shipment fields are empty, please enter a value !!!");
					return;
				}

				Calendar calen = Calendar.getInstance();
				try {
					String[] parts = dateShipment.split("-");
					int year = Integer.parseInt(parts[0]);
					int month = Integer.parseInt(parts[1]) - 1;
					int day = Integer.parseInt(parts[2]);
					calen.set(year, month, day);
				} catch (Exception ex) {
					displayAlert("Date Error", "Error to save file Date ");
					return;
				}

				String ShipmentidIncerment = new Shipment().IncremantIfAddShipmentID();
				tishipment.setText(ShipmentidIncerment);

				AddShipment(ShipmentidIncerment, Productid, quantitye, calen);
				Shipment newShipment = new Shipment(ShipmentidIncerment, Productid, quantitye, calen);
				SaveLogFile(new LogStock("Add Shipment", newShipment));
				tableViewShipment.setItems(Shipmentlist);
				saveShipmenttoFile();
				tableViewShipment.refresh();
				stage.close();

			} catch (Exception exp) {
				displayAlert("Input Error", "Error with add Shipment !!!!");
			}

		});

		addShipmentstage.setBackground(new Background(new BackgroundFill(color1, null, null)));
		addShipmentstage.setLeft(vaddcategory);
		addShipmentstage.setBottom(hbuttondown);

		Scene scene = new Scene(addShipmentstage, 600, 350);
		stage.setScene(scene);
		stage.setTitle("Add Shipment");
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		return stage;
	}

	// method to search Product id
	public void searchuserid(TextField searchid) {

		String existid = searchid.getText().trim();
		if (existid.isEmpty()) {
			displayAlert("Input Error", "The ID fields are empty, please enter a value !!!");
			return;
		}

		displayAlert1("Success", "The ID has been found successfully.");

	}

	// method to add a Shipment
	public void AddShipment(String shipmentid, String productid, int quantity, Calendar calen) {

		Product product = productmang.findProductId(productid);
		if (product == null) {
			displayAlert("Input Error", "Product ID not found !!!!! ");
			return;
		}
		Shipment newShipment = new Shipment(shipmentid, productid, quantity, calen);
		product.getPendingShipment().enqueue(newShipment);
		Shipmentlist.add(newShipment);

	}

	// method to read Shipment Data in the file
	public void ReadShipmenttoFile(Stage primaryStage) throws FileNotFoundException {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Open Shipment File (Shipment Data)");
		fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
		File file = fileChooser.showOpenDialog(primaryStage);

		if (file == null)
			return;

		try (Scanner scanner = new Scanner(file)) {
			int maxid = 0;

			while (scanner.hasNextLine()) {
				String line = scanner.nextLine().trim();
				if (line.isEmpty())
					continue;

				String[] parts = line.split(",");
				if (parts.length != 4)
					continue;

				String shipmentID = parts[0];
				String productID = parts[1];
				int quantity = Integer.parseInt(parts[2]);

				String[] dateParts = parts[3].split("-");
				int year = Integer.parseInt(dateParts[0]);
				int month = Integer.parseInt(dateParts[1]) - 1;
				int day = Integer.parseInt(dateParts[2]);
				Calendar shipmentDate = Calendar.getInstance();
				shipmentDate.set(year, month, day);

				Shipment shipment = new Shipment(shipmentID, productID, quantity, shipmentDate);

				DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
				while (currCategory != categorymang.getDoublecategorylist().getHead()) {
					DNode<Product> currProduct = currCategory.getData().getDoubleProductList().getHead().getNext();

					while (currProduct != currCategory.getData().getDoubleProductList().getHead()) {
						Product product = currProduct.getData();

						if (product.getProductID().equalsIgnoreCase(productID)) {
							product.getPendingShipment().enqueue(shipment);
							Shipmentlist.add(shipment);
							break;
						}
						currProduct = currProduct.getNext();
					}
					currCategory = currCategory.getNext();
				}

				if (shipmentID.startsWith("SHP")) {
					try {
						int idnumber = Integer.parseInt(shipmentID.substring(3));
						if (idnumber > maxid) {
							maxid = idnumber;
						}
					} catch (NumberFormatException ex) {
						ex.printStackTrace();
					}
				}
			}

			DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();
			while (currCategory != categorymang.getDoublecategorylist().getHead()) {
				DNode<Product> currProduct = currCategory.getData().getDoubleProductList().getHead().getNext();

				while (currProduct != currCategory.getData().getDoubleProductList().getHead()) {
					Product product = currProduct.getData();

					// Approved Shipment
					int approvedHead = product.getListaprove();
					CursorApprovedShipment<Shipment> approved = product.getApprovedShipment();
					int approvedCursor = approved.cursorArray[approvedHead].getNext();
					while (approvedCursor != 0) {
						ShipmentApprovelist.add(approved.cursorArray[approvedCursor].getData());
						approvedCursor = approved.cursorArray[approvedCursor].getNext();
					}

					// Cancel Shipment
					int cancelHead = product.getListcancel();
					CursorCanceledShipment<Shipment> canceled = product.getCanceledShipment();
					int cancelCursor = canceled.cursorArray[cancelHead].getNext();
					while (cancelCursor != 0) {
						ShipmentCancellist.add(canceled.cursorArray[cancelCursor].getData());
						cancelCursor = canceled.cursorArray[cancelCursor].getNext();
					}

					currProduct = currProduct.getNext();
				}
				currCategory = currCategory.getNext();
			}

			Shipment.setCountshipment(maxid + 1);

			tableViewShipment.setItems(Shipmentlist);
			tableApproveShipment.setItems(ShipmentApprovelist);
			tableCancelShipment.setItems(ShipmentCancellist);

			tableViewShipment.refresh();
			tableApproveShipment.refresh();
			tableCancelShipment.refresh();

			displayAlert1("Success", "Shipment data loaded successfully.");

		} catch (Exception e) {
			displayAlert("Error", "Error reading Shipment Data from the file");
			e.printStackTrace();
		}
	}

	// method to Save the product to file
	public void saveShipmenttoFile() {
		File file = new File("C:\\Users\\waelh\\OneDrive\\Desktop\\Shipment.txt");

		try (FileWriter writer = new FileWriter(file, false)) {
			DNode<Category> currCategory = categorymang.getDoublecategorylist().getHead().getNext();

			while (currCategory != categorymang.getDoublecategorylist().getHead()) {
				Category category = currCategory.getData();
				DNode<Product> currProduct = category.getDoubleProductList().getHead().getNext();

				while (currProduct != category.getDoubleProductList().getHead()) {
					Product product = currProduct.getData();

					LinkQueue<Shipment> shipmentQueue = product.getPendingShipment();
					int size = shipmentQueue.size();

					for (int i = 0; i < size; i++) {
						Shipment shipment = shipmentQueue.dequeue();
						shipmentQueue.enqueue(shipment);

						Calendar date = shipment.getDate();
						String formattedDate;
						if (date != null) {
							int year = date.get(Calendar.YEAR);
							int month = date.get(Calendar.MONTH) + 1;
							int day = date.get(Calendar.DAY_OF_MONTH);
							formattedDate = String.format("%04d-%02d-%02d", year, month, day);
						} else {
							formattedDate = "0000-00-00";
							displayAlert("Date Error", "The Shipment date is null !!!!");
						}

						writer.write(shipment.getShipmentID() + "," + shipment.getProductID() + ","
								+ shipment.getQuantity() + "," + formattedDate + "\n");
					}

					currProduct = currProduct.getNext();
				}

				currCategory = currCategory.getNext();
			}

		} catch (Exception e) {
			displayAlert("File Error", "Failed to write Shipment data to file.");
			e.printStackTrace();
		}
	}

	// method to show the Shipment Table
	public VBox TableShipment() {

		tableViewShipment.getColumns().clear();

		// table column ( we have the all data as needed )
		TableColumn<Shipment, String> Shipmentid = new TableColumn<Shipment, String>("Shipment ID");
		Shipmentid.setCellValueFactory(new PropertyValueFactory<>("shipmentID"));
		Shipmentid.setMinWidth(180);

		TableColumn<Shipment, String> ProductID = new TableColumn<Shipment, String>("Product ID");
		ProductID.setCellValueFactory(new PropertyValueFactory<>("productID"));
		ProductID.setMinWidth(180);

		TableColumn<Shipment, String> quantity = new TableColumn<Shipment, String>("Quantity");
		quantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
		quantity.setMinWidth(180);

		TableColumn<Shipment, String> date = new TableColumn<Shipment, String>("Date");
		date.setCellValueFactory(cellData -> {
			Calendar calend = cellData.getValue().getDate();
			if (date != null) {
				String formattedDate = String.format("%04d-%02d-%02d", calend.get(Calendar.YEAR),
						calend.get(Calendar.MONTH) + 1, calend.get(Calendar.DAY_OF_MONTH));
				return new SimpleStringProperty(formattedDate);
			} else {
				return new SimpleStringProperty("-----");
			}
		});
		date.setMinWidth(180);

		tableViewShipment.getColumns().addAll(Shipmentid, ProductID, quantity, date);
		tableViewShipment.setPrefHeight(400);
		tableViewShipment.setStyle("-fx-table-cell-border-color: transparent;-fx-font-size: 16px;");
		tableViewShipment.setMinWidth(800);
		tableViewShipment.setMaxHeight(500);

		VBox vtabel = new VBox(tableViewShipment);
		vtabel.setPadding(new Insets(20, 20, 50, 20));
		return vtabel;
	}

	// method to ( File to save changes to shipments )
	public void SaveLogFile(LogStock log) {
		File file = new File("C:\\Users\\waelh\\OneDrive\\Desktop\\Log File.txt");

		try (FileWriter writer = new FileWriter(file, true)) {

			// to get the date of add the shipment
			Calendar shipmentDate = log.getShipment().getDate();

			// to get the now time
			Calendar now = Calendar.getInstance();
			int hour = now.get(Calendar.HOUR_OF_DAY);
			int minute = now.get(Calendar.MINUTE);
			int second = now.get(Calendar.SECOND);

			// the format date shipment
			int year = shipmentDate.get(Calendar.YEAR);
			int month = shipmentDate.get(Calendar.MONTH) + 1;
			int day = shipmentDate.get(Calendar.DAY_OF_MONTH);

			String date = String.format("%04d-%02d-%02d %02d:%02d:%02d", year, month, day, hour, minute, second);

			String type = log.getType();
			Shipment shipment = log.getShipment();
			String shipmentid = shipment.getShipmentID();
			String productid = shipment.getProductID();
			int quantity = shipment.getQuantity();

			String signqunt;
			if (type.equalsIgnoreCase("Cancel Shipment")) {
				signqunt = "-" + quantity;
			} else {
				signqunt = "+" + quantity;
			}

			String Log = date + " | " + type + " | " + shipmentid + " | " + productid + " | " + signqunt + "\n";
			writer.write(Log);

		} catch (IOException e) {
			displayAlert("File Error", "Error to write to log file.");
			e.printStackTrace();
		}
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

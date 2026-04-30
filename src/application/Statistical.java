package application;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class Statistical extends BorderPane {
	private ButtonStyle style;
	private TextField tsearchProductSort;
	private TextArea area;
	private BorderPane pp;

	public Statistical() {

		CategoryManagement cat = new CategoryManagement();
		ProductManagement product = new ProductManagement(cat);
		ShipmentManagement shipment = new ShipmentManagement(cat, product);

		pp = new BorderPane();

		area = new TextArea();
		area.setPrefSize(630, 0);
		area.setWrapText(true);
		area.setEditable(false);
		area.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 18px;");
		pp.setCenter(area);

		Button butontotalProduct = new Button();
		style = new ButtonStyle(butontotalProduct, "Total Products", 180, 35, 14, "#013063", "#0264D0");

		// Action to display the total product in the System
		butontotalProduct.setOnAction(e -> {
			area.clear();
			String soso1 = product.TotalProductInTheSystem();
			area.setText(soso1);

		});

		Button butontCanceledShipments = new Button();
		style = new ButtonStyle(butontCanceledShipments, "Canceled Shipments", 180, 35, 14, "#013063", "#0264D0");

		// Action to Total Canceled Shipments
		butontCanceledShipments.setOnAction(e -> {
			area.clear();
			String soso2 = product.NumberCancelShipment();
			area.setText(soso2);

		});

		Button Shipmentsperproduct = new Button();
		style = new ButtonStyle(Shipmentsperproduct, "Shipment per product", 180, 35, 14, "#013063", "#0264D0");

		// Action to Total Incoming Shipments per Product
		Shipmentsperproduct.setOnAction(e -> {
			area.clear();
			String soso3 = product.TotalComShipmentProduct();
			area.setText(soso3);

		});

		Button LatestShipment = new Button();
		style = new ButtonStyle(LatestShipment, "Latest Shipment", 180, 35, 14, "#013063", "#0264D0");

		// Action to View Shipment (last 30 days)
		LatestShipment.setOnAction(e -> {
			area.clear();
			String soso4 = product.Shipment30Dayeee();
			area.setText(soso4);

		});

		Button ShipmentVolume = new Button();
		style = new ButtonStyle(ShipmentVolume, "Shipment Volume", 180, 35, 14, "#013063", "#0264D0");

		// Action to Sort by Shipment Volume
		ShipmentVolume.setOnAction(e -> {
			area.clear();
			pp.getChildren().clear();
			Label lenterSort = new Label("Enter the Product ID to Sort Shipment it : ");
			lenterSort.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

			tsearchProductSort = new TextField();

			Button buttonclickdelet = new Button();
			buttonclickdelet.setPrefWidth(20);
			buttonclickdelet.setPrefHeight(20);
			style = new ButtonStyle(buttonclickdelet, "tap.png", 20, 20);
			Label lclickdelete = new Label(" Click");
			lclickdelete.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
			VBox vclickdelete = new VBox(5, buttonclickdelet, lclickdelete);

			HBox h = new HBox(10);
			h.getChildren().addAll(lenterSort, tsearchProductSort, vclickdelete);
			pp.setCenter(h);
			pp.setPadding(new Insets(20));

			// Action Sort Product
			buttonclickdelet.setOnAction(ee -> {
				pp.getChildren().clear();
				pp.getChildren().addAll(area);
				String prodid = tsearchProductSort.getText().trim();
				String soso5 = product.SortShipmentVolume(prodid);
				area.setText(soso5);
			});

		});

		Button StatusSummary = new Button();
		style = new ButtonStyle(StatusSummary, "Status Summary", 180, 35, 14, "#013063", "#0264D0");

		// Action to Status Summary
		StatusSummary.setOnAction(e -> {
			area.clear();
			String soso6 = product.StatusSummary();
			area.setText(soso6);

		});

		Button MaxQuantity = new Button();
		style = new ButtonStyle(MaxQuantity, "Max Quantity", 180, 35, 14, "#013063", "#0264D0");

		// Action to View Shipment with Max Quantity in the System
		MaxQuantity.setOnAction(e -> {
			area.clear();
			String soso7 = product.ShipmentMaxQuantity();
			area.setText(soso7);

		});

		Button CancelperCategory = new Button();
		style = new ButtonStyle(CancelperCategory, "Cancel per Category", 180, 35, 14, "#013063", "#0264D0");

		// Action to Cancel Rate per Category
		CancelperCategory.setOnAction(e -> {
			area.clear();
			String soso8 = product.CancelRateCategory();
			area.setText(soso8);

		});

		VBox vbutton = new VBox(22);
		vbutton.getChildren().addAll(butontotalProduct, butontCanceledShipments, Shipmentsperproduct, LatestShipment,
				ShipmentVolume, StatusSummary, MaxQuantity, CancelperCategory);
		vbutton.setPadding(new Insets(30));

		HBox hfinaly = new HBox(130);
		hfinaly.getChildren().addAll(vbutton, pp);
		hfinaly.setPadding(new Insets(10));

		setCenter(hfinaly);
	}

}

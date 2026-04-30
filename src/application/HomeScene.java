package application;

import java.io.FileNotFoundException;

import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HomeScene extends BorderPane {
	private ButtonStyle style;
	private ProductManagement prod;

	public HomeScene(CategoryManagement cate) {

		this.prod = new ProductManagement(cate);

		// general image
		Image image = new Image(getClass().getResourceAsStream("Stor mangment.png"));
		ImageView imageView = new ImageView(image);
		imageView.setFitHeight(390);
		imageView.setFitWidth(610);

		Button butonfileProduct = new Button();
		style = new ButtonStyle(butonfileProduct, "Product Data", 200, 40, 16, "#013063", "#0264D0");

		// Action Button to read product data
		butonfileProduct.setOnAction(e -> {
			ProductManagement product = new ProductManagement(cate);
			Stage stage = (Stage) this.getScene().getWindow();
			try {
				product.ReadProducttoFile(stage);
			} catch (FileNotFoundException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		Button butonfileShipment = new Button();
		style = new ButtonStyle(butonfileShipment, "Shipment Data", 200, 40, 16, "#013063", "#0264D0");

		// Action Button to read shipment data in the file
		butonfileShipment.setOnAction(e -> {
			ShipmentManagement ship = new ShipmentManagement(cate, prod);
			Stage stage = (Stage) this.getScene().getWindow();
			try {
				ship.ReadShipmenttoFile(stage);
			} catch (FileNotFoundException e1) {
				e1.printStackTrace();
			}
		});

		// Save to file is Done
		Button butonfileOperation = new Button();
		style = new ButtonStyle(butonfileOperation, "Operation Logs", 200, 40, 16, "#013063", "#0264D0");

		// Action to Save Operation to File
		butonfileOperation.setOnAction(e -> {
			ProductManagement product = new ProductManagement(cate);
			Stage stage = (Stage) this.getScene().getWindow();
			product.ReportallStatistics(stage);
		});

		Button butonLogFile = new Button();
		style = new ButtonStyle(butonLogFile, " Log File", 200, 40, 16, "#013063", "#0264D0");

		// Action to display a Text Area with Log File
		butonLogFile.setOnAction(e -> {
			ProductManagement product = new ProductManagement(cate);
			product.Printelogetxt();
		});

		HBox hfile1 = new HBox(20, butonfileProduct, butonfileShipment);
		HBox hfile2 = new HBox(20, butonfileOperation, butonLogFile);
		VBox vfiles = new VBox(20, hfile1, hfile2);
		vfiles.setPadding(new Insets(120, 0, 0, 0));

		HBox hhome = new HBox(20, imageView, vfiles);
		hhome.setPadding(new Insets(150, 100, 100, 110));

		setCenter(hhome);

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

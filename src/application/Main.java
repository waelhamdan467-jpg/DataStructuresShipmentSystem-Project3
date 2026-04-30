package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application {
	private ButtonStyle style;
	private BorderPane root;
	private HomeScene homeScene;
	private CategoryManagement category;
	private ProductManagement product;
	private ShipmentManagement shipment;
	private Statistical stat;

	@Override
	public void start(Stage primaryStage) throws Exception {
		root = new BorderPane();
		Color color1 = Color.web("#ECECEC");

		Color color2 = Color.web("#72B5FE");

		category = new CategoryManagement(); 
		homeScene = new HomeScene(category);
		// عرض الواجهة في البداية
		// homeScene = new HomeScene();
		root.setCenter(homeScene);
		root.setBackground(new Background(new BackgroundFill(color1, null, null)));

//		1- Button to show the Home Scene and Load file
		Button buttonHome = new Button();
		style = new ButtonStyle(buttonHome, "Home Scene   ", 260, 50, 14, "#013063", "#0264D0");

		// Action to Button Home Scene and Load file

		buttonHome.setOnAction(e -> {
			// في حال لم تكن معروضة , يتم عرضها
			if (root.getCenter() != homeScene) {
				root.setCenter(homeScene);
				root.setBackground(new Background(new BackgroundFill(color1, null, null)));
			}
		});

//		2- Button to show Product Category Management
		Button buttonProductCategory = new Button();
		style = new ButtonStyle(buttonProductCategory, "	Category Management	    ", 260, 50, 14, "#013063",
				"#0264D0");

		// Action to Button Product Category Management
		buttonProductCategory.setOnAction(e -> {
			category = new CategoryManagement();
			root.setCenter(category);
			root.setBackground(new Background(new BackgroundFill(color1, null, null)));
		});

//		3- Button to show Product Management
		Button buttonProductManegment = new Button();
		style = new ButtonStyle(buttonProductManegment, "	Product Management    ", 260, 50, 14, "#013063", "#0264D0");

		// Action to Button Product Management
		buttonProductManegment.setOnAction(e -> {
			if (category == null) {
				// تأكد أن category تم إنشاؤها أولاً
				category = new CategoryManagement();
			}

			product = new ProductManagement(category);
			// product = new ProductManagement();
			root.setCenter(product);
			root.setBackground(new Background(new BackgroundFill(color1, null, null)));
		});

//		4- Button to show Shipment Management
		Button buttonShipmentManagement = new Button();
		style = new ButtonStyle(buttonShipmentManagement, "	Shipment Management   ", 260, 50, 14, "#013063", "#0264D0");

		// Action to Button Shipment Management
		buttonShipmentManagement.setOnAction(e -> {
			if (product == null) {
				product = new ProductManagement(category);
			}

			shipment = new ShipmentManagement(category, product);
			root.setCenter(shipment);
			root.setBackground(new Background(new BackgroundFill(color1, null, null)));

		});

//		5- Button to show Statistical Reporting
		Button buttonStatisticalReporting = new Button();
		style = new ButtonStyle(buttonStatisticalReporting, " Statistical Reporting    ", 260, 50, 14, "#013063",
				"#0264D0");

		// Action to Button Statistical Reporting
		buttonStatisticalReporting.setOnAction(e -> {
			stat = new Statistical();
			root.setCenter(stat);
			root.setBackground(new Background(new BackgroundFill(color1, null, null)));

		});

//		6- Button to close the system
		Button buttonLogout = new Button();
		style = new ButtonStyle(buttonLogout, "Log out", 260, 50, 14, "#013063", "#0264D0");

		// Action to Button close the system
		buttonLogout.setOnAction(e -> {
			primaryStage.close();
		});

		BorderPane bpbutton = new BorderPane();

		VBox vbuttonsystem = new VBox(20);
		vbuttonsystem.getChildren().addAll(buttonHome, buttonProductCategory, buttonProductManegment,
				buttonShipmentManagement, buttonStatisticalReporting);
		vbuttonsystem.setPadding(new Insets(60, 40, 0, 40));
		VBox vbutton = new VBox(buttonLogout);
		vbutton.setPadding(new Insets(50, 40, 60, 40));

		Label ltitel = new Label("\t\t     Inventory and shipment management system  ");
		ltitel.setPadding(new Insets(50, 0, 20, 10));
		ltitel.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 50px;");
		ltitel.setAlignment(Pos.CENTER);
		ltitel.setMaxWidth(Double.MAX_VALUE);

		HBox titleBox = new HBox(ltitel);
		titleBox.setAlignment(Pos.CENTER);
		titleBox.setBackground(new Background(new BackgroundFill(color2, null, null)));
		titleBox.setPadding(new Insets(10));
		titleBox.setMaxWidth(Double.MAX_VALUE);

		VBox vright = new VBox();
		vright.setPrefWidth(50);
		vright.setBackground(new Background(new BackgroundFill(color2, null, null)));

		Label lbuttom = new Label("");
		HBox hbuttom = new HBox(lbuttom);
		hbuttom.setAlignment(Pos.CENTER);
		hbuttom.setBackground(new Background(new BackgroundFill(color2, null, null)));
		hbuttom.setPadding(new Insets(10));
		hbuttom.setMaxWidth(Double.MAX_VALUE);

		bpbutton.setLeft(vbuttonsystem);
		bpbutton.setBottom(vbutton);
		root.setTop(titleBox);
		root.setRight(vright);
		root.setBottom(hbuttom);

		bpbutton.setBackground(new Background(new BackgroundFill(color2, null, null)));

		root.setLeft(bpbutton);
		Scene scene = new Scene(root, 400, 400);

		primaryStage.setTitle("Smart Warehouse Inventory and Shipment Management System");
		primaryStage.setScene(scene);
		primaryStage.setMaximized(true);
		primaryStage.show();

	}

	public static void main(String[] args) {
		launch(args);
	}

}

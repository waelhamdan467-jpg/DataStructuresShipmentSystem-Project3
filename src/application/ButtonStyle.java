package application;

import javafx.animation.ScaleTransition;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

public class ButtonStyle {

	public ButtonStyle(Button button, String label, double width, double height, double size, String basee,
			String hovere) {
		button.setText(label);
		button.setPrefWidth(width);
		button.setPrefHeight(height);

		String base = getStyle(basee, size, height);
		String hover = getStyle(hovere, size, height);

		button.setStyle(base);

		button.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> button.setStyle(hover));
		button.addEventHandler(MouseEvent.MOUSE_EXITED, e -> button.setStyle(base));
	}

	private String getStyle(String color, double size, double height) {
		return "-fx-cursor: hand;" + "-fx-font-size: " + size + "px;" + "-fx-line-height: 1;"
				+ "-fx-border-radius: 505px;" + "-fx-border-color: transparent;" + "-fx-letter-spacing: 2px;"
				+ "-fx-min-width: 160px;" + "-fx-text-fill: white;" + "-fx-background-color: " + color + ";"
				+ "-fx-font-weight: 700;" + "-fx-text-alignment: center;" + "-fx-padding: 16px 14px 18px;"
				+ "-fx-background-radius: 500px;" + "-fx-pref-height: " + height + "px;"
				+ "-fx-text-transform: uppercase;";
	}

	public ButtonStyle(Button button, String imagePath, int h, int w) {

		Image image = new Image(getClass().getResourceAsStream(imagePath));
		ImageView imageView = new ImageView(image);
		imageView.setFitHeight(h);
		imageView.setFitWidth(w);

		StackPane stackPane = new StackPane();
		stackPane.getChildren().addAll(imageView);
		button.setGraphic(stackPane);

		button.setStyle("-fx-background-color: white;");

		button.setOnMouseEntered(e -> {
			ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(150), button);
			scaleTransition.setToX(1.05);
			scaleTransition.setToY(1.05);
			scaleTransition.play();

			button.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-border-width: 2;");
		});

		button.setOnMousePressed(e -> {
			ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(100), button);
			scaleTransition.setToX(0.95);
			scaleTransition.setToY(0.95);
			scaleTransition.play();
		});

		button.setOnMouseReleased(e -> {
			ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(100), button);
			scaleTransition.setToX(1.05);
			scaleTransition.setToY(1.05);
			scaleTransition.play();
		});

		button.setOnMouseExited(e -> {
			ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(150), button);
			scaleTransition.setToX(1);
			scaleTransition.setToY(1);
			scaleTransition.play();

			button.setStyle("-fx-background-color: white; -fx-border-width: 0;");
		});
	}

	public ButtonStyle(ComboBox<String> bobo, int i, int j, int h, int w, int size) {

		bobo.setStyle("-fx-font-weight: bold;" + "-fx-font-style: italic;" + "-fx-font-size: " + size + "px;"
				+ "-fx-background-color: #013063;" + "-fx-border-color: transparent;" + "-fx-border-radius: 5;"
				+ "-fx-background-radius: 5;" + "-fx-padding: 4 8 4 8;" + "-fx-text-fill: white;");

		bobo.setMinWidth(i);
		bobo.setMinHeight(j);
		bobo.setMaxWidth(w);
		bobo.setMaxHeight(h);

		bobo.setOnMouseEntered(e -> {
			bobo.setStyle("-fx-font-weight: bold;" + "-fx-font-style: italic;" + "-fx-font-size: " + size + "px;"
					+ "-fx-background-color: #FFFFFF;" + "-fx-border-color: black;" + "-fx-border-width: 2;"
					+ "-fx-border-radius: 5;" + "-fx-background-radius: 5;" + "-fx-padding: 4 8 4 8;"
					+ "-fx-text-fill: black;");
		});

		bobo.setOnMouseExited(e -> {
			bobo.setStyle("-fx-font-weight: bold;" + "-fx-font-style: italic;" + "-fx-font-size: " + size + "px;"
					+ "-fx-background-color: #013063;" + "-fx-border-color: transparent;" + "-fx-border-radius: 5;"
					+ "-fx-background-radius: 5;" + "-fx-padding: 4 8 4 8;" + "-fx-text-fill: white;");
		});

		bobo.setButtonCell(new ListCell<String>() {
			@Override
			protected void updateItem(String item, boolean empty) {
				super.updateItem(item, empty);
				if (empty || item == null) {
					setText(null);
				} else {
					setText(item);
					setStyle("-fx-font-weight: bold; -fx-text-fill: white;");
				}

				bobo.hoverProperty().addListener((obs, wasHovered, isNowHovered) -> {
					if (isNowHovered) {
						setStyle("-fx-font-weight: bold; -fx-text-fill: black;-fx-font-style: italic;"+ "-fx-font-size: " + size + "px;");
					} else {
						setStyle("-fx-font-weight: bold; -fx-text-fill: white;-fx-font-style: italic;");
					}
				});
			}
		});
	}

}
package Queue;

import javafx.scene.control.Label;

public class ColorSquare extends Label{
	
	static protected String[] colors = {
			"Red", "Green", "Blue"
	};
	
	private String color;
	static private int length = 80;
	static private int height = 15;

	//Apply a random color
	public ColorSquare() {
		color = colors[(int)(Math.random()*colors.length)];
		this.setStyle("-fx-background-color: %s;".formatted(color));
		this.getStyleClass().add("bordered");
		this.setPrefSize(length, height);
	}

	public String getColor() {
		return this.color;
	}

	public void setColor(String color) {
		this.color = color;
		this.setStyle("-fx-background-color: " + color + ";");
	}

	@Override
	public String toString() {
		return this.color;
	}

}

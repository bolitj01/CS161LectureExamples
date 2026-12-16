package mouse_events;

import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

import javafx.animation.Interpolator;
import javafx.animation.TranslateTransition;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class AntiSocialCircleController {

	@FXML
	private ResourceBundle resources;

	@FXML
	private URL location;

	boolean isFollowing = false;
	boolean isFriend = false;

	private double width = 600;
	private double height = 400;

	@FXML
	private Pane pane;

	@FXML
	void initialize() {
		double radius = 20;

		Circle asc = new Circle(radius);
		asc.setTranslateX(radius);
		asc.setTranslateY(radius);

		EventHandler<MouseEvent> disturbance = event -> {

			System.out.println("Moved! " + event.getX() + " " + event.getY());
			TranslateTransition move = new TranslateTransition(new Duration(400), asc);
			
			double oldX = asc.getTranslateX();
			double oldY = asc.getTranslateY();

			double newX = Math.random() * width;
			double newY = Math.random() * height;

			//Keep the circle in the screen boundary 
			//(make sure radius doesn't dip out of bounds)
			newX = newX < oldX ? newX + radius: newX - radius;
			newY = newY < oldY ? newY + radius: newY - radius;

			move.setFromX(oldX);
			move.setFromY(oldY);
			move.setToX(newX);
			move.setToY(newY);

			move.play();
		};

		asc.addEventHandler(MouseEvent.MOUSE_ENTERED, disturbance);

		pane.getChildren().add(asc);
	}



}

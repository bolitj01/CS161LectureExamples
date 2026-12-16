package animations;

import java.util.Date;

import javafx.animation.Animation;
import javafx.animation.FillTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.geometry.Bounds;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class TimelineController {

	@FXML
	private Pane pane;

	//Move 5 pixels each time
	double deltaX = 5;
	double deltaY = 5;

	@FXML
	void initialize() {



		//Timeline that prints the time each second
		Timeline getTime = new Timeline();

		//Make a KeyFrame to put in the animation
		KeyFrame timeKF = new KeyFrame(Duration.millis(1000), e -> {
			System.out.println(java.time.LocalDateTime.now());
		});

		getTime.getKeyFrames().add(timeKF);

		//Common animation methods
		getTime.setCycleCount(Timeline.INDEFINITE);
		getTime.play();





		Circle bouncer = new Circle(50);
		bouncer.setTranslateX(100);
		bouncer.setTranslateY(130);

		//Move the circle a little every 10 ms and check for walls to bounce off
		final Timeline moveCircle = new Timeline(new KeyFrame(Duration.millis(100), e -> {

			bouncer.setTranslateX(bouncer.getTranslateX() + deltaX);
			bouncer.setTranslateY(bouncer.getTranslateY() + deltaY);

			System.out.println(bouncer.getTranslateY());

			final boolean atRightBorder = bouncer.getTranslateX() >= (pane.getWidth() - bouncer.getRadius());
			final boolean atLeftBorder = bouncer.getTranslateX() <= bouncer.getRadius();
			final boolean atBottomBorder = bouncer.getTranslateY() >= (pane.getHeight() - bouncer.getRadius());
			final boolean atTopBorder = bouncer.getTranslateY() <= bouncer.getRadius();

			if (atRightBorder || atLeftBorder || atBottomBorder || atTopBorder) {
//				FillTransition cc = new FillTransition(Duration.millis(300), bouncer);
//				cc.setToValue(new Color(Math.random(), Math.random(), Math.random(), Math.random()));
//				cc.play();
			}
			
			if (atRightBorder || atLeftBorder) {
				deltaX *= -1;
			}
			if (atBottomBorder || atTopBorder) {
				deltaY *= -1;
			}

		}));

		moveCircle.setCycleCount(Timeline.INDEFINITE);
		moveCircle.play();
		
		pane.getChildren().add(bouncer);
	}
}

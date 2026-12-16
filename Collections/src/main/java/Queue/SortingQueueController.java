package Queue;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class SortingQueueController {

	@FXML
	private BorderPane mainBP;

	@FXML
	private Label resultLbl;

	@FXML
	private Button redButton;

	@FXML
	private Button greenButton;

	@FXML
	private Button blueButton;

	@FXML
	private VBox blueBox;

	@FXML
	private VBox greenBox;

	@FXML
	private VBox redBox;

	private QueueBox queueBox;

	private static int initialSize = 10;

	//Track time
	private long startTime;
	private long endTime;

	@FXML
	void initialize() {
		//Buttons capture the arrow key if they are focus-traversable
		redButton.setFocusTraversable(false);
		greenButton.setFocusTraversable(false);
		blueButton.setFocusTraversable(false);
		startGame();
	}

	void startGame() {
		queueBox = new QueueBox(initialSize);
		BorderPane.setAlignment(queueBox, Pos.CENTER);
		BorderPane.setMargin(queueBox, new Insets(15, 0, 0, 0));
		mainBP.setTop(queueBox);
		startTime = System.currentTimeMillis();
	}

	@FXML
	void addToBucket(ActionEvent event) {
		ColorSquare square = queueBox.dequeue();
		Button button = (Button) event.getSource();
		switch (button.getText()) {
		case "Red" -> {
			redBox.getChildren().add(square);
		}
		case "Green" -> {
			greenBox.getChildren().add(square);	            
		}
		case "Blue" -> {
			blueBox.getChildren().add(square);
		}
		}
		checkEnd();
	}

	/** Game is over when all squares are added to buckets */
	public void checkEnd() {
		boolean correct = true;
		if (queueBox.isEmpty()) {
			//Check that all squares are in the correct bucket
			for (Node square : redBox.getChildren()) {
				if (!((ColorSquare)square).getColor().equals("Red")) {
					correct = false;
					break;
				}
			}
			for (Node square : greenBox.getChildren()) {
				if (!((ColorSquare)square).getColor().equals("Green")) {
					correct = false;
					break;
				}
			}
			for (Node square : blueBox.getChildren()) {
				if (!((ColorSquare)square).getColor().equals("Blue")) {
					correct = false;
					break;
				}
			}

			endTime = System.currentTimeMillis();

			if (correct) {
				resetGame("You won in " + (endTime - startTime) / 1000 + "." + (endTime - startTime) % 100 + " seconds!");
			} else {
				resetGame("Try again!");
			}
		}
	}

	//Reset the game after showing a message for a short time
	public void resetGame(String message) {
		resultLbl.setVisible(true);
		resultLbl.setText(message);
		Timeline timeline = new Timeline(
				new KeyFrame(Duration.seconds(2), event -> {
					resultLbl.setVisible(false);
					redBox.getChildren().clear();
					greenBox.getChildren().clear();
					blueBox.getChildren().clear();
					startGame();
				}));
		timeline.play();
	}

	//Assigned to the scene in SortingQueueApp
	void keyHandler(KeyEvent e) {
		System.out.println("Key pressed: " + e.getCode());
		switch (e.getCode()) {
		case LEFT, KP_LEFT -> redButton.fire();
		case DOWN, KP_DOWN -> greenButton.fire();
		case RIGHT, KP_RIGHT -> blueButton.fire();
        default -> {}
		}
		e.consume();
	}

}

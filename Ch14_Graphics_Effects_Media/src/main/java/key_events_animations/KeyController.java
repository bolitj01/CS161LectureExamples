package key_events_animations;

import javafx.animation.Animation;
import javafx.animation.ParallelTransition;
import javafx.animation.PauseTransition;
import javafx.animation.RotateTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class KeyController {


    @FXML
    private Pane pane;
    
    double width = 600, height = 400;

    double x_move = 0;
    
    @FXML
    void randomWrite(KeyEvent event) {
    	Text t = new Text(event.isShiftDown() ? event.getText().toUpperCase(): event.getText());
		// Text t = new Text(event.getCode().toString());
    	t.setStyle("-fx-font-size: 20pt");

    	TranslateTransition jump = new TranslateTransition(Duration.millis(250), t);
    	jump.setFromX(x_move);
    	jump.setFromY(height / 2);
    	jump.setToX(x_move);
    	jump.setByY(-50);
    	jump.setAutoReverse(true);
    	jump.setCycleCount(2);
    	
    	RotateTransition threesixty = new RotateTransition(Duration.millis(500), t);
    	threesixty.setByAngle(360);
    	
    	ParallelTransition playAll = new ParallelTransition(jump, threesixty);
    	playAll.play();
    	
    	SequentialTransition playWait = new SequentialTransition(
    			new PauseTransition(Duration.millis(500)), playAll);
    	playWait.setCycleCount(Animation.INDEFINITE);
    	playWait.play();
    	
    	x_move += 50;
    	
    	pane.getChildren().add(t);
    }

    @FXML
    void initialize() {
        assert pane != null : "fx:id=\"pane\" was not injected: check your FXML file 'key.fxml'.";
    }

}

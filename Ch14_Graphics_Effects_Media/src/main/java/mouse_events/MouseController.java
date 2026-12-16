package mouse_events;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.*;

public class MouseController {

	int count = 0;
	
	@FXML
	Pane pane;
	
	@FXML
	TextField colorTxt;
	
	Polygon poly;

	@FXML
    void newPolygon(MouseEvent e) {
    	poly = new Polygon(e.getX(), e.getY());
    	pane.getChildren().add(poly);
    	poly.setStyle("-fx-fill: " + colorTxt.getText());
    }
    
    @FXML
    void addPoint(MouseEvent e) {
    	if (poly != null) {
        	poly.getPoints().addAll(e.getX(), e.getY());
        	System.out.println(poly.getPoints().size());
    	}
    }
    
    @FXML
    void test(KeyEvent e) {
    	System.out.println("Happened");
    }
    

}

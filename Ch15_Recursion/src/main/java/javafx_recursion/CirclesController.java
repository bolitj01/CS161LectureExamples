package javafx_recursion;

import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class CirclesController {

    @FXML
    private Pane pane;

    // Constants for the scene size
    final double SCENE_WIDTH = 600.0;
    final double SCENE_HEIGHT = 600.0;
    final double RAD = 40.0;
    final int CIRCLE_COUNT = 15;

    @FXML
    void initialize() {
        // Recursively add 10 circles to the Pane.
        drawCircles(CIRCLE_COUNT, SCENE_WIDTH / 5, SCENE_HEIGHT / 2, RAD);
    }

    private void drawCircles(int n, double x, double y, double rad) {
        if (n > 0) {
            drawCircles(n - 1, x + rad * .75, y, rad);  // Draw the next circle
            Circle circle = new Circle(x, y, rad); // Create the circle
            circle.setStroke(Color.BLACK); // Line color is black
            circle.setFill(new Color(Math.random(), Math.random(), Math.random(), 1)); // No fill color
            pane.getChildren().addAll(circle); // Add the it to the Pane
        }
        //base case: n <= 0
    }
}
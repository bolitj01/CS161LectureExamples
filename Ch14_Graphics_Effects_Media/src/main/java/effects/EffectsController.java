package effects;

import java.util.Date;

import javafx.animation.Animation;
import javafx.animation.FillTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.geometry.Bounds;
import javafx.scene.effect.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class EffectsController {

    @FXML
    private Pane pane;

    @FXML
    void initialize() {

        ImageView iv = new ImageView(new Image(
                "https://static.vecteezy.com/system/resources/previews/038/367/250/non_2x/editorial-design-one-piece-character-monkey-d-luffy-anime-character-illustration-in-one-piece-free-vector.jpg"
        ));
        iv.setPreserveRatio(true);
        iv.setFitWidth(400);  // scale as needed

        DropShadow outline = new DropShadow();
        outline.setRadius(15);
        outline.setSpread(0.8);        // sharp bright outline
        outline.setColor(Color.WHITE);

        DropShadow shadow = new DropShadow();
        shadow.setRadius(40);
        shadow.setOffsetY(20);
        shadow.setColor(Color.rgb(0, 0, 0, 0.5));

        outline.setInput(shadow);

        ColorAdjust vibrance = new ColorAdjust();
        vibrance.setSaturation(0.25);
        vibrance.setContrast(0.1);

        vibrance.setInput(outline);
        iv.setEffect(vibrance);

        pane.getChildren().add(iv);
    }
}

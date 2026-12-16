package key_events_animations;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class KeyApp extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
    	FXMLLoader fxmlLoader = new FXMLLoader(KeyApp.class.getResource("key.fxml"));
        Parent p = fxmlLoader.load();
    	scene = new Scene(p);
        stage.setScene(scene);
        stage.setTitle("Key Events");
        stage.show();
        KeyController controller = (KeyController) fxmlLoader.getController();
        scene.setOnKeyPressed(e -> {
        	controller.randomWrite(e);
        });
    }

    public static void main(String[] args) {
        launch();
    }

}
package animations;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Animation3DApp extends Application {

    private Animation3DController controller;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(Animation3DApp.class.getResource("3DAnimation.fxml"));
        Scene scene = new Scene(loader.load());
        controller = loader.getController();

        stage.setTitle("A Walk Through the Grass - Use arrow keys to orbit");
        stage.setScene(scene);
        stage.show();
        scene.getRoot().requestFocus();
    }

    @Override
    public void stop() {
        if (controller != null) {
            controller.stop();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

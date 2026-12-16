package Queue;
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class SortingQueueApp extends Application 
{ 
	private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
    	String fxml = "SortingQueue";
    	FXMLLoader fxmlLoader = new FXMLLoader(SortingQueueApp.class.getResource(fxml + ".fxml"));
    	scene = new Scene(fxmlLoader.load());
        scene.getStylesheets().add(getClass().getResource("SortingQueue.css").toExternalForm());
        stage.setTitle("Sorting Queue");
        stage.setScene(scene);
        stage.show();
        
        SortingQueueController controller = (SortingQueueController) fxmlLoader.getController();
        scene.setOnKeyPressed(e -> {
        	controller.keyHandler(e);
        });
        scene.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
        	System.out.println(e);
        });
    }

    public static void main(String[] args) {
        launch();
    }
 } 
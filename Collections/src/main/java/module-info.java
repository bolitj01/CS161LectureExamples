module main {
    requires javafx.controls;
    requires javafx.fxml;
	requires java.net.http;
	requires com.fasterxml.jackson.databind;
	requires com.fasterxml.jackson.annotation;
    
    opens Map to javafx.fxml;
    exports Map;  
    
    opens Queue to javafx.fxml;
    exports Queue;
}

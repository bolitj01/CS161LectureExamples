module main {
    requires javafx.controls;
    requires javafx.fxml;
    
    opens recursion to javafx.fxml;
    exports recursion;
    
    opens javafx_recursion to javafx.fxml;
    exports javafx_recursion;
}

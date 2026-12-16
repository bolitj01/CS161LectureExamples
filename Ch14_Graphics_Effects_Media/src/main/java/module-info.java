module bolitj01.CS161Examples {
    requires javafx.controls;
    requires javafx.fxml;

    opens key_events_animations to javafx.fxml;
    exports key_events_animations;
    
    opens mouse_events to javafx.fxml;
    exports mouse_events;
    
    opens animations to javafx.fxml;
    exports animations;
    
    opens effects to javafx.fxml;
    exports effects;
}
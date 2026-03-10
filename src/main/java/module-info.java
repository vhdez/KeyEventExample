module com.example.keyeventexample {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.keyeventexample to javafx.fxml;
    exports com.example.keyeventexample;
}
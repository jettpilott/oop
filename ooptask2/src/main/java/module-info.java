module org.example.ooptask2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.ooptask2 to javafx.fxml;
    exports org.example.ooptask2;
}
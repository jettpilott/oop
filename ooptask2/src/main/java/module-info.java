module org.example.ooptask2 {
    opens com.tanks.tournament to com.fasterxml.jackson.databind;
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;
    opens org.example.ooptask2 to javafx.fxml;
    exports org.example.ooptask2;
    opens com.tanks.replay to com.fasterxml.jackson.databind;
}
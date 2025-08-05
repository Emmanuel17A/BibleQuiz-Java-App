module com.example.biblequiz {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive com.google.gson;

    opens com.example.biblequiz to javafx.fxml, com.google.gson;
    exports com.example.biblequiz;
}
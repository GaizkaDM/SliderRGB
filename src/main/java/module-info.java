module com.gaizkaFrost {
    requires javafx.controls;
    requires javafx.fxml;
    opens com.gaizkaFrost to javafx.fxml; // esto permite al FXMLLoader acceder a campos privados
    exports com.gaizkaFrost;
}
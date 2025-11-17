module com.bootcamp.projetcpbo {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.bootcamp.projetcpbo to javafx.fxml;
    exports com.bootcamp.projetcpbo;
}

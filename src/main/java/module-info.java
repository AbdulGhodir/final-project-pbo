module com.bootcamp.projectpbo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.bootcamp.projectpbo to javafx.fxml;
    exports com.bootcamp.projectpbo;
    
    opens com.bootcamp.projectpbo.admin to javafx.fxml;
    exports com.bootcamp.projectpbo.admin;
    
    opens com.bootcamp.projectpbo.auth to javafx.fxml;
    exports com.bootcamp.projectpbo.auth;
    
     opens com.bootcamp.projectpbo.student to javafx.fxml;
     exports com.bootcamp.projectpbo.student;

     opens com.bootcamp.projectpbo.teacher to javafx.fxml;
     exports com.bootcamp.projectpbo.teacher;
}

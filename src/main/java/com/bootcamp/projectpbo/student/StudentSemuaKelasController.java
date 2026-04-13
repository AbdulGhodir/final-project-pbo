package com.bootcamp.projectpbo.student;

import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBKursusHelper;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Kursus;
import com.bootcamp.projectpbo.database.data.Student;
import com.bootcamp.projectpbo.database.data.User;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class StudentSemuaKelasController implements Initializable {

    @FXML private VBox listKursus;
    
    User userIsLogin = LoginController.usernameIsLogin;
    Student studentIsLogin = DBUserHelper.getStudentFromUsername(userIsLogin.getUsername());
    
    ArrayList<Kursus> allKursus = DBKursusHelper.getAllKursus();
    ArrayList<Kursus> myKursus = DBKursusHelper.getKususFromStudent(studentIsLogin.getUsername());

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        int size = allKursus.size();
        int loop = (size + 2) / 3;
        int index = 0;
        
        listKursus.getChildren().clear();
        
        for (int i = 0; i < loop; i++) {
            HBox list = new HBox();
            list.setSpacing(30);
            list.setPrefWidth(970);
            try {
                for (int j = 0; j < 3; j++) {
                    if (index > allKursus.size() - 1) break;
                    Kursus kursus = allKursus.get(index);
                    boolean registered = false;
                    for (Kursus my: myKursus) {
                        if (kursus.getId().equals(my.getId())) {
                            registered = true;
                            break;
                        }
                    }

                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/bootcamp/projectpbo/student/kursusItem.fxml"));

                    AnchorPane kursusItem = loader.load();

                    KursusItemController itemController = loader.getController();
                    itemController.setProperty(kursus, registered);

                    list.getChildren().add(kursusItem);
                    index++;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            
            listKursus.getChildren().add(list);
        }
    }
}

package com.bootcamp.projectpbo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.text.Font;

import java.io.IOException;

public class App extends Application {

    static {
        try {
            Font.loadFont(App.class.getResourceAsStream(
                    "/com/bootcamp/projectpbo/fonts/Helvetica-CE-Bold.otf"), 12);
            Font.loadFont(App.class.getResourceAsStream(
                    "/com/bootcamp/projectpbo/fonts/Helvetica-CE-Bold.otf"), 12);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("auth/loginPage"), 1280, 800);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    public static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}
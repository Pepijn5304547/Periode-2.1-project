package org.example.project21;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

//    private String[] foods = {
//            "Pizza","Butter","Pepsi","Bread",
//            "Cake", "Cheese", "Candy", "Cookie",
//            "Fanta", "Fruit", "Ice", "Meat",
//            "Chocolate", "Water", "Vegetable", "Sugar",
//            "Tea", "Coffee", "Chips", "Milk"
//    };



    @Override
    public void start(Stage stage) throws IOException {
        ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();




    }
//      code om timer te starten.

    public static void main(String[] args) {
        launch();
    }
}
package org.example.project21;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.ArrayList;
import java.util.List;


public class ImageViewController{

    List <PlacetoBe> AllPlacestoBe;
    //Noted per column in the scene editor
    @FXML
    private ImageView Checkout1;
    @FXML
    private ImageView Checkout2;
    @FXML
    private ImageView Checkout3;
    @FXML
    private ImageView Entrance1;

    @FXML
    private ImageView Shelf1;
    @FXML
    private ImageView Shelf2;
    @FXML
    private ImageView Shelf3;
    @FXML
    private ImageView Shelf4;
    @FXML
    private ImageView Shelf5;
    @FXML
    private ImageView Shelf6;
    @FXML
    private ImageView Shelf7;
    @FXML
    private ImageView Shelf8;
    @FXML
    private ImageView Shelf9;
    @FXML
    private ImageView Shelf10;
    @FXML
    private ImageView Shelf11;
    @FXML
    private ImageView Shelf12;
    @FXML
    private ImageView Shelf13;
    @FXML
    private ImageView Shelf14;
    @FXML
    private ImageView Shelf15;
    @FXML
    private ImageView Shelf16;
    @FXML
    private ImageView Shelf17;
    @FXML
    private ImageView Shelf18;
    @FXML
    private ImageView Shelf19;
    @FXML
    private ImageView Shelf20;

    //Buttons
    @FXML
    private Button Button1;
    @FXML
    private Button Button2;
    @FXML
    private Button Button3;
    @FXML
    private Button Button4;
    @FXML
    private Button Button5;


    @FXML
    public void initialize(){
        Image checkout = new Image(getClass().getResourceAsStream("/SupermarketImages/Checkouts/Checkout manned.png"));
        Checkout1.setImage(checkout);
        Checkout2.setImage(checkout);
        Checkout3.setImage(checkout);

        Image entrance = new Image(getClass().getResourceAsStream("/SupermarketImages/Entrance.png"));
        Entrance1.setImage(entrance);

        Image shelves50 = new Image(getClass().getResourceAsStream("/SupermarketImages/Groceryshelves/GorceryShelf50.png"));
        Shelf1.setImage(shelves50);
        Shelf2.setImage(shelves50);
        Shelf3.setImage(shelves50);
        Shelf4.setImage(shelves50);
        Shelf5.setImage(shelves50);
        Shelf6.setImage(shelves50);
        Shelf7.setImage(shelves50);
        Shelf8.setImage(shelves50);
        Shelf9.setImage(shelves50);
        Shelf10.setImage(shelves50);
        Shelf11.setImage(shelves50);
        Shelf12.setImage(shelves50);
        Shelf13.setImage(shelves50);
        Shelf14.setImage(shelves50);
        Shelf15.setImage(shelves50);
        Shelf16.setImage(shelves50);
        Shelf17.setImage(shelves50);
        Shelf18.setImage(shelves50);
        Shelf19.setImage(shelves50);
        Shelf20.setImage(shelves50);

        List<ImageView> shelves = new ArrayList<>();
        shelves.add(Shelf1);
        shelves.add(Shelf2);
        shelves.add(Shelf3);
        shelves.add(Shelf4);
        shelves.add(Shelf5);
        shelves.add(Shelf6);
        shelves.add(Shelf7);
        shelves.add(Shelf8);
        shelves.add(Shelf9);
        shelves.add(Shelf10);
        shelves.add(Shelf11);
        shelves.add(Shelf12);
        shelves.add(Shelf13);
        shelves.add(Shelf14);
        shelves.add(Shelf15);
        shelves.add(Shelf16);
        shelves.add(Shelf17);
        shelves.add(Shelf18);
        shelves.add(Shelf19);
        shelves.add(Shelf20);

        Button Button1 = new Button();
        Button Button2 = new Button();
        Button Button3 = new Button();
        Button Button4 = new Button();
        Button Button5 = new Button();

        AllPlacestoBe = new ArrayList<>();

        AllPlacestoBe.add(new PlacetoBe("Checkout1", 10, 50, 0, Checkout1));
        AllPlacestoBe.add(new PlacetoBe("Checkout2", 10,50,0,Checkout2));
        AllPlacestoBe.add(new PlacetoBe("Checkout3",10,50,0,Checkout3));

        AllPlacestoBe.add(new PlacetoBe("Entrance1", 1, 30, 0, Entrance1));

        for(int i = 4; i<24; i++){
            AllPlacestoBe.add( new Shelf(Shelf.FOOD_TYPES[i-4], 50, "Shelf"+i, 10, 50, 0, shelves.get(i-4)));
        }

    }

    @FXML
    private void handleButton1(){

    }

    @FXML
    private void handleButton2(){

    }

    @FXML
    private void handleButton3(){

    }

    @FXML
    private void handleButton4(){
        Image shelves0 = new Image(getClass().getResourceAsStream("/SupermarketImages/Groceryshelves/GorceryShelf0.png"));


        Shelf1.setImage(shelves0);
    }


    @FXML
    private void handleButton5(){

        new Klant(1,1, AllPlacestoBe.get(0), AllPlacestoBe.get(0),1).CreateShoppinglist(Shelf.FOOD_TYPES, AllPlacestoBe);
    }
}


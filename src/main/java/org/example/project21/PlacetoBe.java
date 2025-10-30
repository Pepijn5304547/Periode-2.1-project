package org.example.project21;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;

import java.awt.*;
import java.lang.reflect.Array;

public class PlacetoBe {
    private String namePlace;
    private int actionTime;
    private PlacetoBe[] connections;
    private int travelTime;
    private int amountPeople;
    @FXML
    private ImageView placePicture;


    public PlacetoBe(String namePlace, int actionTime, int travelTime, int amountPeople, ImageView image) {
        this.namePlace = namePlace;
        this.actionTime = actionTime;
        this.travelTime = travelTime;
        this.amountPeople = amountPeople;
        this.placePicture = image;
    }
    public PlacetoBe(String namePlace, int actionTime, int travelTime, int amountPeople) {
        this.namePlace = namePlace;
        this.actionTime = actionTime;
        this.travelTime = travelTime;
        this.amountPeople = amountPeople;
        this.placePicture = new ImageView();
    }

    public PlacetoBe(String entrance1) {
    }

    public String getNamePlace() { return namePlace; }
    public void setNamePlace(String namePlace) { this.namePlace = namePlace; }

    public int getActionTime() { return actionTime; }
    public void setActionTime(int actionTime) { this.actionTime = actionTime; }

    public int getTravelTime() { return travelTime; }
    public void setTravelTime(int travelTime) { this.travelTime = travelTime; }

    public int getAmountPeople() { return amountPeople; }
    public void setAmountPeople(int amountPeople) { this.amountPeople = amountPeople; }

    public PlacetoBe[] getConnections() { return connections; }
    public void setConnections(PlacetoBe[] connections) { this.connections = connections; }

    public ImageView getPlacePicture() {return placePicture;}
    public void setPlacePicture(ImageView placePicture) { this.placePicture = placePicture; }
}

package org.example.project21;

import java.util.List;

public abstract class Persoon {

    //private List<PlacetoBe> route;

    private int max = 116;
    private int min = 85;

    private PlacetoBe currentPlace;
    private PlacetoBe nextPlace;

    private int timeTillNextAction;

    double movespeed;
    int id; //?

    double actionspeed; //filling, taking out, checkout
    // Can also be changed to be multiple different actions if needed

    public void Movespeed(int max, int min){
        movespeed = (Math.random() * (max - min) + min) / 100;
        //Should give a % between 85 and 115
    }

    public void Actionspeed(int max, int min){
        actionspeed = (Math.random() * (max - min) + min) / 100;
        //Should give a % between 85 and 115
    }

    public void Createpersonid(){
        //add id to list
        id++;
    }

    public void Removeperson(){
        //remove person from list when exited
    }

    public void Moving(PlacetoBe currentPlace, PlacetoBe nextPlace){
        //voor klanten: entrance -> shelf(x) y times -> checkout -> entrance
        //klant heeft een shopping list die de route bepaald.
        //klant - routeinglist
    }

    public Persoon(/*List<PlacetoBe> route,*/ double movespeed, double actionspeed, PlacetoBe currentPlace, PlacetoBe nextPlace, int timeTillNextAction){
        //this.route = route;
        this.movespeed = movespeed;
        this.actionspeed = actionspeed;
        this.currentPlace = currentPlace;
        this.nextPlace = nextPlace;
        this.timeTillNextAction = timeTillNextAction;
    }
}

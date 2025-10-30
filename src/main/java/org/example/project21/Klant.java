package org.example.project21;

import java.util.ArrayList;
import java.util.List;

public class Klant extends Persoon{

    private List completedShoppinglist;
    private ArrayList[] HeldShoppingItems;
    private int randomShoppinglist;
    private int randomFood;
    private int randomNeededItemAmount;
    private int shoppinglist;
    private List<PlacetoBe> routeinglist;


    public void CreateShoppinglist(String[] foods, List<PlacetoBe> AllPlacestoBe) {
        //random number between 1 and 20
        randomShoppinglist = (int)(Math.random()* foods.length + 1);

        //random number between 0 and 19 for arrays
        randomFood = (int)(Math.random()* foods.length);

        //random number between 1 and 10 for amount of items wanted from shelves
        randomNeededItemAmount = (int)(Math.random()* 10 + 1);

        //in case every call creates a new random number
        shoppinglist = randomShoppinglist;


        List<String> Shoppinglist = new ArrayList<>();
        for (int i = 0; i < randomShoppinglist; i++) {
            randomFood = (int)(Math.random()* foods.length);
            Shoppinglist.add(foods[randomFood]);
        }

        List<Integer> ShoppingListAmount = new ArrayList<>();
        for (int i = 0; i < randomShoppinglist; i++) {
            randomNeededItemAmount = (int)(Math.random()* 10 + 1);
            ShoppingListAmount.add(randomNeededItemAmount);
        }

        completedShoppinglist = new ArrayList();
        completedShoppinglist.add(Shoppinglist);
        completedShoppinglist.add(ShoppingListAmount);

        System.out.println(completedShoppinglist);

        routeinglist = new ArrayList();
        routeinglist.add(AllPlacestoBe.get(0));
        for(int i = 0; i < Shoppinglist.size(); i++){
            for(int j = 0; j < foods.length; j++){

                //Because of how Allplaces to be is built foods == Allplaces to be + 4 to get the correct place
                if(foods[j] == Shoppinglist.get(i)){
                    routeinglist.add(AllPlacestoBe.get(j+4));
                }
            }
        }
        routeinglist.add(AllPlacestoBe.get((int)(Math.random()* 3 + 1)));
        routeinglist.add(AllPlacestoBe.get(0));

        //Verander de strings tot PlacetoBe  als in de daadwerkelijke locatie.
        //
        System.out.println(routeinglist);

    }



    //update this to have the Klant functions
    public Klant(/*List<PlacetoBe> route,*/ double movespeed, double actionspeed, PlacetoBe currentPlace, PlacetoBe nextPlace, int timeTillNextAction) {
        super(/*route,*/ movespeed, actionspeed, currentPlace, nextPlace, timeTillNextAction);
        //creeeren shopping list
        //move to entrance
        //this.Moving();
    }

}

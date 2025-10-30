//package org.example.project21;
//
//import java.io.Console;
//import java.lang.reflect.Array;
//import java.util.ArrayList;
//import java.util.List;
//
//public class Grid {
//    static void createGrid(String[] foods) {
//
//        PlacetoBe Checkout1 = new PlacetoBe("Checkout1",10,5,0);
//        PlacetoBe Checkout2 = new PlacetoBe("Checkout2",10,5,0);
//        PlacetoBe Checkout3 = new PlacetoBe("Checkout3",10,5,0);
//        PlacetoBe Entrance = new PlacetoBe("Entrance",0,5,0);
//
////        Shelf Shelf1 = new Shelf("Pizza", 50, "Shelf1", 2, 10,0);
////        Shelf Shelf2 = new Shelf("Butter", 50, "Shelf2", 2, 10,0);
////        Shelf Shelf3 = new Shelf("Pepsi", 50, "Shelf3", 2, 10,0);
////        Shelf Shelf4 = new Shelf("Bread", 50, "Shelf4", 2, 10,0);
////
////        Shelf Shelf5 = new Shelf("Cake", 50, "Shelf5", 2, 10,0);
////        Shelf Shelf6 = new Shelf("Cheese", 50, "Shelf6", 2, 10,0);
////        Shelf Shelf7 = new Shelf("Candy", 50, "Shelf7", 2, 10,0);
////        Shelf Shelf8 = new Shelf("Cookie", 50, "Shelf8", 2, 10,0);
////
////        Shelf Shelf9 = new Shelf("Fanta", 50, "Shelf9", 2, 10,0);
////        Shelf Shelf10 = new Shelf("Fruit", 50, "Shelf10", 2, 10,0);
////        Shelf Shelf11 = new Shelf("Ice", 50, "Shelf11", 2, 10,0);
////        Shelf Shelf12 = new Shelf("Meat", 50, "Shelf12", 2, 10,0);
////
////        Shelf Shelf13 = new Shelf("Chocolate", 50, "Shelf13", 2, 10,0);
////        Shelf Shelf14 = new Shelf("Water", 50, "Shelf14", 2, 10,0);
////        Shelf Shelf15 = new Shelf("Vegetable", 50, "Shelf15", 2, 10,0);
////        Shelf Shelf16 = new Shelf("Sugar", 50, "Shelf16", 2, 10,0);
////
////        Shelf Shelf17 = new Shelf("Tea", 50, "Shelf17", 2, 10,0);
////        Shelf Shelf18 = new Shelf("Coffee", 50, "Shelf18", 2, 10,0);
////        Shelf Shelf19 = new Shelf("Chips", 50, "Shelf19", 2, 10,0);
////        Shelf Shelf20 = new Shelf("Milk", 50, "Shelf20", 2, 10,0);
//
//        //more optimal way of building the shelves if they all have the same values.
//
//
//        //list of all the shelves
//        List<Shelf> shelves = new ArrayList<>();
//        for (int i = 0; i < foods.length; i++) {
//            shelves.add(new Shelf(
//                    foods[i], 50, "Shelf" + (i + 1), 2, 10, 0
//            ));
//        }
//
//        //combine all places into one arraylist
//        List<PlacetoBe> PlacetoBeList = new ArrayList<>();
//        PlacetoBeList.add(Checkout1);
//        PlacetoBeList.add(Checkout2);
//        PlacetoBeList.add(Checkout3);
//        PlacetoBeList.add(Entrance);
//        PlacetoBeList.addAll(shelves);
//
//        for(int i = 0; i < PlacetoBeList.size(); i++) {
//
//
//
//        }
//
//    }
//
//
////    String[][] shoppingGird = new String[][] {
////            {"Checkout1",
////            "Checkout2",
////            "Checkout3",
////            "Entrance1"},
////            {"Shelf1",
////            "Shelf2",
////            "Shelf3",
////            "Shelf4"},
////            {"Shelf5",
////            "Shelf6",
////            "Shelf7",
////            "Shelf8"},
////            {"Shelf9",
////            "Shelf10",
////            "Shelf11",
////            "Shelf12"},
////            {"Shelf13",
////            "Shelf14",
////            "Shelf15",
////            "Shelf16"},
////            {"Shelf17",
////            "Shelf18",
////            "Shelf19",
////            "Shelf20"}
////    };
//
//
//
//}
//

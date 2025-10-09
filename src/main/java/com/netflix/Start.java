package com.netflix;

//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.Scanner;

public class Start {
    public static void main(String[] args) {
        Menu.ShowMenu();



//System.out.println(" Welcome to your Movie Watchlist!");
        MovieList myList = new MovieList();

        myList.addMovie("Inception", 4.8);
        myList.addMovie("The Dark Knight", 4.9);

        myList.displayAll();

        myList.updateRating("Inception", 5.0);
        myList.showCount();

}
}

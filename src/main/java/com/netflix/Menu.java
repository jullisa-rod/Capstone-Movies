package com.netflix;
import java.util.Scanner;

public class Menu {
    public static void ShowMenu() {
        Scanner scanner = new Scanner(System.in);
        MovieList list = new MovieList();
        list.loadFromCsv("movies,csv");
        boolean running = true;

        while (running) {
            System.out.println("Choose an option:");
            System.out.println("1. Add a movie");
            System.out.println("2. Display all movies");
            System.out.println("3. Rate a movie");
            System.out.println("4. Show how many movies");
            System.out.println("5. Exit");
            System.out.print("Pick here: ");


            int choice = scanner.nextInt();
            scanner.nextLine();         //consumes new line

            switch (choice) {
                case 1 -> addMovie(list, scanner);
                case 2 -> list.displayAll();
                case 3 -> rateMovie(list, scanner);
                case 4 -> list.showCount();
                case 5 -> {
                    list.saveToCSV("movies.csv");
                    System.out.println("Changes saved. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice, try again!");
            }
        }
    }

    private static void addMovie(MovieList list, Scanner scanner) {
        System.out.print("Enter movie title: ");
        String title = scanner.nextLine();
        System.out.println("Enter rating (0-5): ");
        double rating = scanner.nextDouble();
        list.updateRating(title, rating);
        list.saveToCsv("movies.csv");
    }
}
//            scanner.nextLine(); // clear ENTER
//
//            switch (choice) {
//                case 1:
//                    System.out.print("Enter movie title: ");
//                    String movie = scanner.nextLine();
//                    watchlist.add(movie);
//                    System.out.println(movie + " added to your watchlist!");
//                    break;
//                case 2:
//                    System.out.println("\n Your Watchlist:");
//                    if (watchlist.isEmpty()) {
//                        System.out.println("No movies yet — add some first!");
//                    } else {
//                        for (String m : watchlist) {
//                            String rating = ratings.containsKey(m)
//                                    ? "⭐ " + ratings.get(m)
//                                    : "Not rated yet";
//                            System.out.println("- " + m + " (" + rating + ")");
//                        }
//                        System.out.println("Total movies: " + watchlist.size());
//                    }
//                    break;
//
//                case 3:
//                    System.out.print("Enter movie to rate: ");
//                    String rateMovie = scanner.nextLine();
//                    if (watchlist.contains(rateMovie)) {
//                        System.out.print("Enter rating (0-10): ");
//                        double rate = scanner.nextDouble();
//                        scanner.nextLine();
//                        ratings.put(rateMovie, rate);
//                        System.out.println(rateMovie + " rated " + rate + "⭐!");
//                    } else {
//                        System.out.println("Movie not found in your watchlist.");
//                    }
//                    break;
//                case 4:
//                    running = false;
//                    System.out.println(" Goodbye!");
//                    break;
//                default:
//                    System.out.println("Invalid choice. Try again.");
//            }
//        }

    }


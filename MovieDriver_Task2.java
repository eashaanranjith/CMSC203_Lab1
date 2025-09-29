/*
 * Class: CMSC203 CRN 22172
 * Program: Lab 1
 * Instructor: Farnaz Eivazi 
 * Summary of Description: This program allows the user to enter multiple movies' 
 * titles, ratings, and number of tickets sold. Each movie's information is then 
 * printed using the Movie class's toString method. The user can continue entering 
 * movies until they choose to stop.
 * Due Date: 09/29/2025
 * Integrity Pledge: I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.  
 * Eashaan Ranjith
 */

import java.util.Scanner;

public class MovieDriver_Task2 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        char continueInput;

        do {
            // Create a new movie object
            Movie movie = new Movie();

            // Prompt for title
            System.out.println("Enter the name of a movie");
            String title = keyboard.nextLine();
            movie.setTitle(title);

            // Prompt for rating
            System.out.println("Enter the rating of the movie");
            String rating = keyboard.nextLine();
            movie.setRating(rating);

            // Prompt for tickets sold
            System.out.println("Enter the number of tickets sold for this movie");
            int soldTickets = keyboard.nextInt();
            movie.setSoldTickets(soldTickets);

            // Clear the line feed left by nextInt()
            keyboard.nextLine();

            // Print out movie info
            System.out.println(movie.toString());

            // Ask if the user wants to continue
            System.out.println("Do you want to enter another? (y or n)");
            continueInput = keyboard.nextLine().charAt(0);

        } while (continueInput == 'y' || continueInput == 'Y');

        keyboard.close();
        System.out.println("Program ended.");
    }
}

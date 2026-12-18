package JavaProgrammingElements.Level2;

/*
Problem 8: Rewrite the TravelComputation sample program
to take the traveler's name, starting city, intermediate city,
destination city, distances in miles and travel times as user input.
Calculate the total travel distance and time taken.

Hint =>
1. Create a Scanner object to take user input.
2. Read the traveler's name, fromCity, viaCity and toCity.
3. Read the distances between the cities in miles.
4. Read travel time in hours and minutes for both journeys.
5. Convert travel time into minutes using minutesPerHour = 60.
6. Calculate totalDistance by adding both distances.
7. Calculate totalTime by adding both journey times.
8. Display the total distance traveled and total time taken.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create TravelDetailsCalculation class to calculate travel distance and time
public class TravelDetailsCalculation {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a String variable name to store the traveler's name
        String name;

        // Create String variables to store the cities of travel
        String fromCity, viaCity, toCity;

        // Create double variables to store distances in miles
        double distanceFromToVia, distanceViaToFinalCity;

        // Create int variables to store travel time in hours and minutes
        int hoursFromToVia, minutesFromToVia;
        int hoursViaToFinalCity, minutesViaToFinalCity;

        // Create an int variable minutesPerHour to store conversion factor
        int minutesPerHour = 60;

        // Take traveler's name as user input
        System.out.print("Enter the traveler's name: ");
        name = input.nextLine();

        // Take starting city as user input
        System.out.print("Enter the starting city: ");
        fromCity = input.nextLine();

        // Take intermediate city as user input
        System.out.print("Enter the intermediate city: ");
        viaCity = input.nextLine();

        // Take destination city as user input
        System.out.print("Enter the destination city: ");
        toCity = input.nextLine();

        // Take distance from starting city to intermediate city
        System.out.print("Enter distance from starting city to intermediate city in miles: ");
        distanceFromToVia = input.nextDouble();

        // Take distance from intermediate city to destination city
        System.out.print("Enter distance from intermediate city to destination city in miles: ");
        distanceViaToFinalCity = input.nextDouble();

        // Take travel time from starting city to intermediate city
        System.out.print("Enter hours from starting city to intermediate city: ");
        hoursFromToVia = input.nextInt();

        System.out.print("Enter minutes from starting city to intermediate city: ");
        minutesFromToVia = input.nextInt();

        // Take travel time from intermediate city to destination city
        System.out.print("Enter hours from intermediate city to destination city: ");
        hoursViaToFinalCity = input.nextInt();

        System.out.print("Enter minutes from intermediate city to destination city: ");
        minutesViaToFinalCity = input.nextInt();

        // Create an int variable timeFromToVia to calculate first journey time
        int timeFromToVia = hoursFromToVia * minutesPerHour + minutesFromToVia;

        // Create an int variable timeViaToFinalCity to calculate second journey time
        int timeViaToFinalCity = hoursViaToFinalCity * minutesPerHour + minutesViaToFinalCity;

        // Create a double variable totalDistance to calculate total distance
        double totalDistance = distanceFromToVia + distanceViaToFinalCity;

        // Create an int variable totalTime to calculate total travel time
        int totalTime = timeFromToVia + timeViaToFinalCity;

        // Display the total distance and time taken for the journey
        System.out.println("The Total Distance travelled by " + name +
                           " from " + fromCity + " to " + toCity +
                           " via " + viaCity + " is " + totalDistance +
                           " miles and the Total Time taken is " +
                           totalTime + " minutes");

        // Close the Scanner object
        input.close();
    }
}
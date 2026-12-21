package JavaMethods.Level1;

/*
11. Write a program calculate the wind chill temperature given the temperature and wind speed
Hint =>
a. Write a method to calculate the wind chill temperature using the formula
   windChill = 35.74 + 0.6215 * temp + (0.4275 * temp - 35.75) * windSpeed^0.16
public double calculateWindChill(double temperature, double windSpeed)

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool to read keyboard input

// Main container for the program
public class WindChillCalculator {
    // Instance method matching the requested signature
    public double calculateWindChill(double temperature, double windSpeed) {
        return 35.74
                + 0.6215 * temperature
                + (0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16); // Apply wind chill formula
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter temperature (Fahrenheit): "); // Prompt for temperature
        double temperature = scanner.nextDouble(); // Read temperature

        System.out.print("Enter wind speed (mph): "); // Prompt for wind speed
        double windSpeed = scanner.nextDouble(); // Read wind speed

        WindChillCalculator calculator = new WindChillCalculator(); // Instantiate to call non-static method
        double windChill = calculator.calculateWindChill(temperature, windSpeed); // Compute wind chill

        System.out.printf("Wind chill temperature: %.2f%n", windChill); // Display formatted result

        scanner.close(); // Close Scanner to free memory
    }
}
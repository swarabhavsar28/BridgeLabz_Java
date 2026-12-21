package JavaMethods.Level3;

/*
7. Write a program to generate a six-digit OTP number using Math.random() method. Validate
the numbers are unique by generating the OTP number 10 times and ensuring all the 10
OTPs are not the same

Hint =>
a. Write a method to Generate a 6-digit OTP number using Math.random()
b. Create an array to save the OTP numbers generated 10 times
c. Write a method to ensure that the OTP numbers generated are unique. If unique return
   true else return false

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Arrays; // Bring in Arrays utility for clean printing

// Utility class containing static OTP generation and uniqueness helpers
class OtpGeneratorUtility {
    // Generates a 6-digit OTP in the range [100000, 999999]
    public static int generateSixDigitOtp() {
        return (int) (Math.random() * 900000) + 100000; // Scale [0, 1) to 6-digit integer
    }

    // Returns true if all OTPs in the array are unique, false if any duplicate exists
    public static boolean areOtpsUnique(int[] otps) {
        if (otps == null || otps.length <= 1) { // Guard against trivial or null arrays
            return true; // Vacuously unique
        }
        for (int i = 0; i < otps.length; i++) { // Outer scan
            for (int j = i + 1; j < otps.length; j++) { // Compare against subsequent elements
                if (otps[i] == otps[j]) { // Duplicate detected
                    return false; // Not all unique
                }
            }
        }
        return true; // All OTPs are unique
    }
}

// Main container demonstrating 6-digit OTP generation and uniqueness validation
public class UniqueOtpGenerator {
    private static final int OTP_COUNT = 10; // Number of OTPs to generate

    // Starting point where the program begins running
    public static void main(String[] args) {
        int[] generatedOtps = new int[OTP_COUNT]; // Store 10 generated OTPs

        for (int i = 0; i < OTP_COUNT; i++) { // Generate 10 OTPs
            generatedOtps[i] = OtpGeneratorUtility.generateSixDigitOtp(); // Save OTP in array
        }

        boolean unique = OtpGeneratorUtility.areOtpsUnique(generatedOtps); // Validate uniqueness

        System.out.println("Generated OTPs: " + Arrays.toString(generatedOtps)); // Display all 10 OTPs
        System.out.println("All 10 OTPs unique: " + unique); // Display validation result
    }
}

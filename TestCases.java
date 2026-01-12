import java.util.Scanner;

/**
 * The Main class contains different test cases to demonstrate logic fixes in Java.
 * Each method tests a specific issue, such as uninitialized variables, loops, conditionals, string comparison, and formula calculation.
 * The user can select which test to run and view the results of 3 preset example numbers.
 * @author Gaurab Shrestha
 * @version CYOP 460 7380 Date: 12/09/2024
 */
public class TestCases {

    /**
     * This method demonstrates testing an uninitialized variable.
     * The variable 'x' is incremented and displayed.
     * It initializes 'x' before performing the operation to avoid errors.
     */
    public static void testUninitializedVariable() {
        // Test case 1: Increment x
        int x = 0;  // Initializing x to 0
        x = x + 1;  // Increment x
        System.out.println("Test Case 1 - Uninitialized Variable: X = " + x);  // Expected output: X = 1

        // Test case 2: Increment x
        x = 10;  // Initializing x to 10
        x = x + 1;  // Increment x
        System.out.println("Test Case 2 - Uninitialized Variable: X = " + x);  // Expected output: X = 11

        // Test case 3: Increment x
        x = -5;  // Initializing x to -5
        x = x + 1;  // Increment x
        System.out.println("Test Case 3 - Uninitialized Variable: X = " + x);  // Expected output: X = -4
    }

    /**
     * This method demonstrates testing a 'for' loop with a logical error due to a misplaced semicolon.
     * It tests the loop execution for 3 different values of 'i'.
     */
    public static void testForLoopWithSemicolon() {
        // Test case 1: Loop 1
        System.out.println("Test Case 1 - For Loop Test: ");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Number is " + i);  // Expected output: Number is 1, 2, 3, 4, 5
        }

        // Test case 2: Loop with start at 2
        System.out.println("Test Case 2 - For Loop Test: ");
        for (int i = 2; i <= 5; i++) {
            System.out.println("Number is " + i);  // Expected output: Number is 2, 3, 4, 5
        }

        // Test case 3: Loop with start at 4
        System.out.println("Test Case 3 - For Loop Test: ");
        for (int i = 4; i <= 7; i++) {
            System.out.println("Number is " + i);  // Expected output: Number is 4, 5, 6, 7
        }
    }

    /**
     * This method demonstrates testing a conditional statement with an unnecessary semicolon.
     * It checks if one number is greater than another and displays a message accordingly.
     */
    public static void testIfStatementWithSemicolon() {
        int z = 10;
        int d = 5;

        // Test case 1: z > d
        if (z > d) {
            System.out.println("Test Case 1 - If Statement Test: Z is bigger");  // Expected output: Z is bigger
        }

        // Test case 2: z == d
        z = 5;
        if (z > d) {
            System.out.println("Test Case 2 - If Statement Test: Z is bigger");  // No output since z is not greater than d
        } else {
            System.out.println("Test Case 2 - If Statement Test: Z is not bigger");  // Expected output: Z is not bigger
        }

        // Test case 3: z < d
        z = 2;
        if (z > d) {
            System.out.println("Test Case 3 - If Statement Test: Z is bigger");  // No output since z is not greater than d
        } else {
            System.out.println("Test Case 3 - If Statement Test: Z is not bigger");  // Expected output: Z is not bigger
        }
    }

    /**
     * This method demonstrates testing the equality of two strings using the incorrect '==' operator.
     * It compares two string values and checks whether they are equal.
     */
    public static void testStringComparison() {
        String m1 = "one";
        String m2 = "two";

        // Test case 1: Strings are different
        if (m1.equals(m2)) {
            System.out.println("Test Case 1 - String Comparison: M1 is equal to M2");
        } else {
            System.out.println("Test Case 1 - String Comparison: M1 is not equal to M2");  // Expected output: M1 is not equal to M2
        }

        // Test case 2: Strings are the same
        m2 = "one";
        if (m1.equals(m2)) {
            System.out.println("Test Case 2 - String Comparison: M1 is equal to M2");  // Expected output: M1 is equal to M2
        } else {
            System.out.println("Test Case 2 - String Comparison: M1 is not equal to M2");
        }

        // Test case 3: Strings with different case
        m2 = "One";
        if (m1.equals(m2)) {
            System.out.println("Test Case 3 - String Comparison: M1 is equal to M2");
        } else {
            System.out.println("Test Case 3 - String Comparison: M1 is not equal to M2");  // Expected output: M1 is not equal to M2
        }
    }

    /**
     * This method demonstrates testing the correct formula for calculating the area of a trapezoid.
     * It ensures that parentheses are used properly in the formula to avoid logical errors.
     */
    public static void testTrapezoidArea() {
        // Test case 1: Area with base1 = 2.3, base2 = 4.8, height = 12.5
        double base1 = 2.3;
        double base2 = 4.8;
        double height = 12.5;
        double area = (base1 + base2) / 2.0 * height;
        System.out.println("Test Case 1 - Trapezoid Area: " + area);  // Expected output: 44.375

        // Test case 2: Area with base1 = 5.0, base2 = 7.0, height = 10.0
        base1 = 5.0;
        base2 = 7.0;
        height = 10.0;
        area = (base1 + base2) / 2.0 * height;
        System.out.println("Test Case 2 - Trapezoid Area: " + area);  // Expected output: 60.0

        // Test case 3: Area with base1 = 1.5, base2 = 2.5, height = 4.0
        base1 = 1.5;
        base2 = 2.5;
        height = 4.0;
        area = (base1 + base2) / 2.0 * height;
        System.out.println("Test Case 3 - Trapezoid Area: " + area);  // Expected output: 8.0
    }

    /**
     * Main method to allow the user to select which function to test.
     * Based on the user input, it will call the appropriate function to run the test cases.
     */
    public static void main(String[] args) {
        // Scanner to take user input
        Scanner scanner = new Scanner(System.in);

        System.out.println("Select a test case to run:");
        System.out.println("1. Uninitialized Variable Test");
        System.out.println("2. For Loop with Semicolon Test");
        System.out.println("3. If Statement with Semicolon Test");
        System.out.println("4. String Comparison Test");
        System.out.println("5. Trapezoid Area Formula Test");

        // Read user's choice
        int choice = scanner.nextInt();

        // Run the appropriate test case based on user's input
        switch (choice) {
            case 1:
                testUninitializedVariable();
                break;
            case 2:
                testForLoopWithSemicolon();
                break;
            case 3:
                testIfStatementWithSemicolon();
                break;
            case 4:
                testStringComparison();
                break;
            case 5:
                testTrapezoidArea();
                break;
            default:
                System.out.println("Invalid choice. Please select a number between 1 and 5.");
        }

        // Close the scanner
        scanner.close();
    }
}

import java.util.Random;
import java.util.Scanner;

public class ArrayTesting {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        // Part 1a: Declare an int array named dataPoints with 30 elements
        int[] dataPoints = new int[30];

        // Part 1b: Fill array with random values between 1 and 50
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(50) + 1;
        }

        // Part 1c: Display all dataPoints values on one line separated by |
        System.out.print("Data Points: ");
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();

        // Part 1d: Calculate and display sum and average
        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }
        double average = (double) sum / dataPoints.length;
        System.out.println("The sum of the random array values is: " + sum);
        System.out.printf("The average of the random array values is: %.2f%n", average);

        // -------------------------------------------------------
        // Part 2 – Linear Scan (First loop): count occurrences
        // -------------------------------------------------------
        // Prompt for a value between 1 and 50
        int searchVal = 0;
        boolean gotGoodInput = false;
        do {
            System.out.print("Enter a number to search for (1-50): ");
            if (in.hasNextInt()) {
                searchVal = in.nextInt();
                in.nextLine();
                if (searchVal >= 1 && searchVal <= 50) {
                    gotGoodInput = true;
                } else {
                    System.out.println("Error: Please enter a value between 1 and 50.");
                }
            } else {
                System.out.println("Error: Please enter a valid integer.");
                in.nextLine();
            }
        } while (!gotGoodInput);

        int count = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchVal) {
                count++;
            }
        }
        System.out.println("The value " + searchVal + " appears " + count + " time(s) in the array.");

        // -------------------------------------------------------
        // Part 2 – Linear Scan (Second loop): find first location
        // -------------------------------------------------------
        // Prompt for a value between 1 and 20
        int searchVal2 = 0;
        boolean gotGoodInput2 = false;
        do {
            System.out.print("Enter a number to find its first location (1-20): ");
            if (in.hasNextInt()) {
                searchVal2 = in.nextInt();
                in.nextLine();
                if (searchVal2 >= 1 && searchVal2 <= 20) {
                    gotGoodInput2 = true;
                } else {
                    System.out.println("Error: Please enter a value between 1 and 20.");
                }
            } else {
                System.out.println("Error: Please enter a valid integer.");
                in.nextLine();
            }
        } while (!gotGoodInput2);

        int foundIndex = -1;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchVal2) {
                foundIndex = i;
                break;  // Stop at first occurrence
            }
        }

        if (foundIndex != -1) {
            System.out.println("The value " + searchVal2 + " was first found at position " + foundIndex + " in the array.");
        } else {
            System.out.println("The value " + searchVal2 + " was not found in the array.");
        }

    } // end main
} // end ArrayTesting

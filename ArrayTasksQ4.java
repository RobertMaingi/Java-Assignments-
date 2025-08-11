package src.Methods_java;

import java.util.Scanner;

public class ArrayTasksQ4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[15];
        
        // Get 15 integers
        System.out.println("Enter 15 integers:");
        for (int i = 0; i < 15; i++) {
            numbers[i] = scanner.nextInt();
        }
        
        // Print array
        System.out.print("\nArray elements: ");
        for (int n : numbers) System.out.print(n + " ");
        
        // Search for number
        System.out.print("\n\nEnter a number to search: ");
        int searchNum = scanner.nextInt();
        boolean found = false;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == searchNum) {
                System.out.println("Number found at index: " + i);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Number not found in array");
        
        // Reverse array
        int[] reversed = new int[15];
        for (int i = 0; i < 15; i++) {
            reversed[i] = numbers[14 - i];
        }
        System.out.print("\nReversed array: ");
        for (int n : reversed) System.out.print(n + " ");
        
        // Sum and product
        int sum = 0;
        long product = 1;
        for (int n : numbers) {
            sum += n;
            product *= n;
        }
        System.out.println("\n\nSum of elements: " + sum);
        System.out.println("Product of elements: " + product);
        
        scanner.close();
    }
}
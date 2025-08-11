package src.Methods_java;

import java.util.Scanner;

public class MethodsQ1 {
    public static void main(String[] args) {
        new MethodsQ1().findLargestAndSmallest();
    }

    public void findLargestAndSmallest() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter three numbers:");
        double num1 = scanner.nextDouble();
        double num2 = scanner.nextDouble();
        double num3 = scanner.nextDouble();
        
        double smallest = Math.min(Math.min(num1, num2), num3);
        double largest = Math.max(Math.max(num1, num2), num3);
        
        System.out.println("The smallest number: " + smallest);
        System.out.println("The largest number: " + largest);
        System.out.println(largest + " is your largest and " + smallest + " is your smallest number.");
        
        scanner.close();
    }
}
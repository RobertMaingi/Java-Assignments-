package src.Methods_java;

import java.util.Scanner;

public class MarksAverageQ2 {
    public static void main(String[] args) {
        new MarksAverageQ2().calculateAverage();
    }
    
    public void calculateAverage() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter marks for Java Programming:");
        double java = scanner.nextDouble();
        
        System.out.println("Enter marks for Networking:");
        double networking = scanner.nextDouble();
        
        System.out.println("Enter marks for Maths:");
        double maths = scanner.nextDouble();
        
        double average = (java + networking + maths) / 3;
        
        System.out.println("\nResults:");
        System.out.println("Marks for Java Programming is: " + java);
        System.out.println("Marks for Networking is: " + networking);
        System.out.println("Marks for Maths is: " + maths);
        System.out.println("The average is: " + String.format("%.2f", average));
        
        scanner.close();
    }
}

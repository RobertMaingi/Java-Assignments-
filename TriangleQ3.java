package src.Methods_java;

import java.util.Scanner;

public class TriangleQ3 {
    private double base;
    private double height;

    public void getInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter base of triangle:");
        base = scanner.nextDouble();
        System.out.println("Enter height of triangle:");
        height = scanner.nextDouble();
        scanner.close();
    }
    
    public double computeArea() {
        return (base * height) / 2;
    }
    
    public void displayArea() {
        System.out.println("Area of triangle: " + computeArea());
    }

    public static void main(String[] args) {
        TriangleQ3 calculator = new TriangleQ3();
        calculator.getInput();
        calculator.displayArea();
    }
}
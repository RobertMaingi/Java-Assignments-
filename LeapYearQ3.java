package src.Methods_java;

import java.util.Scanner;

public class LeapYearQ3 {
    public static void main(String[] args) {
        new LeapYearQ3().checkLeapYear();
    }
    
    public void checkLeapYear() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a year:");
        int year = scanner.nextInt();
        
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        
        System.out.println("The year you entered is " + (isLeap ? "" : "not ") + "a leap year.");
        scanner.close();
    }
}
package src.Methods_java;

import javax.swing.JOptionPane;

public class PalindromeGUIQ4 {
    // Constructor
    public PalindromeGUIQ4() {
        JOptionPane.showMessageDialog(null, "Palindrome Checker Initialized");
    }
    
    // Non-static method
    public void checkPalindrome() {
        String input = JOptionPane.showInputDialog("Enter a number:");
        try {
            int num = Integer.parseInt(input);
            int original = num, reversed = 0;
            
            while (num != 0) {
                reversed = reversed * 10 + num % 10;
                num /= 10;
            }
            
            String message = (original == reversed) 
                ? original + " is a palindrome" 
                : original + " is not a palindrome";
                
            JOptionPane.showMessageDialog(null, message);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input! Please enter a number.");
        }
    }
    
    public static void main(String[] args) {
        PalindromeGUIQ4 checker = new PalindromeGUIQ4();
        checker.checkPalindrome();
    }
}

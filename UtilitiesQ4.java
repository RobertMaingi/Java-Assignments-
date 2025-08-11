package src.Methods_java;

public class UtilitiesQ4 {
    // Static method 1: Prime check
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++)
            if (num % i == 0) return false;
        return true;
    }
    
    // Static method 2: Even Fibonacci sum
    public static long sumEvenFibonacci() {
        long sum = 0, a = 1, b = 1;
        while (b <= 4000000) {
            if (b % 2 == 0) sum += b;
            long next = a + b;
            a = b;
            b = next;
        }
        return sum;
    }
    
    public static void main(String[] args) {
        // Part a: Display primes 1-500
        System.out.println("Prime numbers (1-500):");
        for (int i = 1; i <= 500; i++)
            if (isPrime(i)) System.out.print(i + " ");
        
        // Part b: Even Fibonacci sum
        System.out.println("\n\nSum of even Fibonacci terms: " + sumEvenFibonacci());
    }
}
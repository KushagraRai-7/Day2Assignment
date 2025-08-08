package assignment;


public class MathOperations {

 public void printTable(int number) {
     System.out.println("Multiplication table of " + number);
     for (int i = 1; i <= 10; i++) {
         System.out.println(number + " x " + i + " = " + (number * i));
     }
 }

 public long calculateFactorial(int number) {
     long fact = 1;
     for (int i = 1; i <= number; i++) {
         fact *= i;
     }
     return fact;
 }

 public boolean checkPrime(int number) {
     if (number <= 1) return false;
     int i = 2;
     while (i <= number / 2) {
         if (number % i == 0)
             return false;
         i++;
     }
     return true;
 }

 public void printFibonacci(int terms) {
     int a = 0, b = 1;
     System.out.print("Fibonacci Series: ");
     for (int i = 1; i <= terms; i++) {
         System.out.print(a + " ");
         int next = a + b;
         a = b;
         b = next;
     }
     System.out.println();
 }
}

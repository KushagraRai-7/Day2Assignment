package assignment;
import java.util.Scanner;

public class MenuApp {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     MathOperations math = new MathOperations();
     int choice;

     do {
         System.out.println("\n********** MATH MENU **********");
         System.out.println("1. Print table of a number");
         System.out.println("2. Calculate factorial");
         System.out.println("3. Check prime number");
         System.out.println("4. Print fibonacci series");
         System.out.println("5. Exit");
         System.out.println("********************************");
         System.out.print("Enter your choice: ");
         choice = sc.nextInt();

         switch (choice) {
             case 1: {
                 System.out.print("Enter a number: ");
                 int num = sc.nextInt();
                 math.printTable(num);
                 break;
             }
             case 2: {
                 System.out.print("Enter a number: ");
                 int num = sc.nextInt();
                 long fact = math.calculateFactorial(num);
                 System.out.println("Factorial of " + num + " = " + fact);
                 break;
             }
             case 3: {
                 System.out.print("Enter a number: ");
                 int num = sc.nextInt();
                 if (math.checkPrime(num))
                     System.out.println(num + " is a Prime Number.");
                 else
                     System.out.println(num + " is NOT a Prime Number.");
                 break;
             }
             case 4: {
                 System.out.print("Enter number of terms: ");
                 int terms = sc.nextInt();
                 math.printFibonacci(terms);
                 break;
             }
             case 5:
            	 System.out.println("Exited");
            	 break;
            	 
             default:
            	 System.out.println("Invalid");
            	 break;
         }

     } while (choice != 5);

     sc.close();
 }
}


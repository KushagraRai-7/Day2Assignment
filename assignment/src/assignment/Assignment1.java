package assignment;

import java.util.Scanner;

public class Assignment1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char again;

        do {
            System.out.println("*********MENU*********");
            System.out.println("1. Print table of a number.");
            System.out.println("2. Calculate factorial.");
            System.out.println("3. check for prime number");
            System.out.println("4. fibbonacci series number");
            System.out.println("5. EXIT");
            System.out.println("**********************");

            int choice = sc.nextInt();

            switch (choice) {

                //table
                case 1: {
                    System.out.println("Enter the number:");
                    int num = sc.nextInt();
                    for (int i = 1; i <= 10; i++) {
                        System.out.println(num + "*" + i + '=' + (num * i));
                    }
                    break;
                }
                //factorial
                case 2: {
                    System.out.println("enter a non-negative number");
                    int num1 = sc.nextInt();
                    long facto = 1;
                    for (int i = 1; i <= num1; i++) {
                        facto *= i;
                    }
                    System.out.println("Factorial of " + num1 + " = " + facto);
                }   break;

                //prime number
                case 3: {
                    System.out.println("Enter a number: ");
                    int num2 = sc.nextInt();
                    boolean isPrime = num2 > 1;
                    int i = 2;

                    while (isPrime && i * i <= num2) {
                        if (num2 % i == 0) {
                            isPrime = false;
                        }
                        i++;
                    }
                    if (isPrime) {
                        System.out.println(num2 + "is a prime number");
                    } else {
                        System.out.println(num2 + "is not a prime number");
                    }
                } break;

                //fibonacci
                case 4: {
                    System.out.println("Enter how many terms: ");
                    int terms = sc.nextInt();
                    long a = 0, b = 1;
                    System.out.println("fibonacci series: ");
                    if (terms == 1) {
                        System.out.println(a);
                    } else if (terms >= 2) {
                        System.out.println(a + ' ' + b + ' ');

                        for (int i = 3; i <= terms; i++) {
                            long next = a + b;
                            System.out.println(next + ' ');
                            a = b;
                            b = next;
                        }
                        System.out.println();
                    } else {
                        System.out.println("Enter a number greater than 0");
                    }
                } break;
                //exit
                case 5: {
                    System.out.println("Exiting");
                    sc.close();
                    return;
                }
                default:
                    System.out.println("invalid choice");
                    break;
            }
            System.out.print("\nBack to Menu? (Y/N): ");
            again = sc.next().trim().toUpperCase().charAt(0);

        } while (again == 'Y');
        sc.close();
    }

}




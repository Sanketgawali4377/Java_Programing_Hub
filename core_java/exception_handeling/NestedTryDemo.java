/* Q4. Nested try-catch (medium)
Write a program with an inner and outer try. The inner one catches only ArithmeticException,
and the outer one catches ArrayIndexOutOfBoundsException.
Cause each exception in turn, and note which lines get skipped each time.*/



package core_java.exception_handeling;

import java.util.Scanner;

public class NestedTryDemo {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            try {
                // Inner try: division
                try {
                    System.out.print("Enter the first number: ");
                    int a = sc.nextInt();

                    System.out.print("Enter the second number: ");
                    int b = sc.nextInt();

                    System.out.println("Result: " + (a / b));   // fails if b = 0
                    System.out.println("Division completed");   // skipped if b = 0
                }
                catch (ArithmeticException e) {
                    System.out.println("Inner catch: " + e.getMessage());
                }

                // Outer try: array
                System.out.print("Enter the array size: ");
                int size = sc.nextInt();
                int[] arr = new int[size];

                for (int i = 0; i < arr.length; i++) {
                    System.out.print("Element " + i + ": ");
                    arr[i] = sc.nextInt();
                }

                System.out.print("Enter the index: ");
                int k = sc.nextInt();

                System.out.println("Element: " + arr[k]);       // fails if k is invalid
                System.out.println("Array part completed");     // skipped if k is invalid
            }
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Outer catch: " + e.getMessage());
            }

            System.out.println("Program ended");
        }
    }
}
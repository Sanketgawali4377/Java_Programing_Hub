
//Write a function to print the sum of all odd numbers from 1 to n.

import java.util.Scanner;

public class Exercise02 {
    public static int sum(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i += 2) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter The Number : ");
            int n = sc.nextInt();

            int answer = sum(n);
            System.out.print("Answer: " + answer);
        }
    }
}

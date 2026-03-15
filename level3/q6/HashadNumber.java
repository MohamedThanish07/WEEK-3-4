import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Get integer input
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int sum = 0;
        int temp = number;

        // Step 2: Use while loop to access each digit
        while (temp != 0) {
            int digit = temp % 10;   // get last digit
            sum = sum + digit;      // add digit to sum
            temp = temp / 10;       // remove last digit
        }

        // Step 3: Check divisibility
        if (number % sum == 0) {
            System.out.println(number + " is a Harshad Number");
        } else {
            System.out.println(number + " is Not a Harshad Number");
        }

        sc.close();
    }
}
package mastery;

import java.util.Scanner;

public class numdigits {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        int digits = numDigits(number);
        System.out.println("The number " + number + " has " + digits + " digit(s).");

        input.close();
    }

        static int numDigits(int n) {

        if (n >= -9 && n <= 9) {
            return 1;
        }
        
        return 1 + numDigits(n / 10);
    }
}

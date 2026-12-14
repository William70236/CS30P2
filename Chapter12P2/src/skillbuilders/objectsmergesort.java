package skillbuilders;

import java.util.Scanner;

public class objectsmergesort {

    public static void displayArray(String[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
        System.out.println();
    }

    public static void sortObjectArray() {
        Scanner input = new Scanner(System.in);
        int numObjects;
        String[] test;
        String item;

        System.out.println("Enter number of objects:");
        numObjects = input.nextInt();

        // Populate array
        test = new String[numObjects];
        for (int i = 0; i < test.length; i++) {
            System.out.println("Enter a string:");
            item = input.next();
            test[i] = item;
        }

        System.out.println("Unsorted");
        displayArray(test);

        sorts.mergesort(test, 0, test.length - 1);

        System.out.println("Sorted");
        displayArray(test);
        
        input.close();
    }

    public static void main(String[] args) {
        sortObjectArray();
    }
}

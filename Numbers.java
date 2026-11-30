//********************************************************************
//  Numbers.java
//
//  Reads in an array of integers, sorts them, and prints them.
//  (Problem 3: now calls insertionSort -> descending order.)
//********************************************************************
import java.util.Scanner;

public class Numbers {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("\nHow many integers do you need to sort? ");
        int size = scan.nextInt();
        Integer[] intList = new Integer[size];

        System.out.println("\nEnter the numbers...");
        for (int i = 0; i < size; i++)
            intList[i] = scan.nextInt();

        // Problem 1 used: Sorting.selectionSort(intList);
        Sorting.insertionSort(intList);

        System.out.println("\nYour numbers in sorted order...");
        for (int i = 0; i < size; i++)
            System.out.print(intList[i] + " ");
        System.out.println();
    }
}
//********************************************************************
//  Strings.java
//
//  Reads in an array of Strings, sorts them, and prints them.
//  Same Sorting methods as Numbers.java -- polymorphism through the
//  Comparable interface lets one sort handle both types.
//********************************************************************
import java.util.Scanner;

public class Strings {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("\nHow many string do you want to sort? ");
        int size = scan.nextInt();
        String[] strList = new String[size];

        System.out.println("\nEnter the strings (one word each)...");
        for (int i = 0; i < size; i++)
            strList[i] = scan.next();

        //Problem 2 used: Sorting.selectionSort(strList);
        Sorting.insertionSort(strList);

        System.out.println("\nYour strings in sorted order...");
        for (int i = 0; i < size; i++)
            System.out.print(strList[i] + " ");
        System.out.println();
        
    }
}
# Polymorphic Sorting (Tutorial 10)

SOFE 2710U Object Oriented Programming and Design, Ontario Tech University

This project shows **polymorphic sorting** in Java. A single sorting class works on any array of objects that implement the `Comparable` interface, so the same code can sort both integers and strings.

## Files

| File | Purpose |
|---|---|
| `Sorting.java` | Contains the sorting algorithms (`selectionSort` and `insertionSort`) |
| `Numbers.java` | Reads integers from the user, sorts them, and prints the result |
| `Strings.java` | Reads strings from the user, sorts them, and prints the result |

### Sorting.java

A utility class with two static methods, both taking a `Comparable[]`:

- **`selectionSort`**: finds the smallest remaining element and swaps it into its final position, repeating for each position. Sorts in **ascending** order.
- **`insertionSort`**: takes each element and inserts it into its correct place within the already-sorted part of the list. This version has been modified to sort in **descending** order by reversing the comparison, so larger values move toward the front.

Because the parameter type is `Comparable[]` and the methods only use `compareTo()`, they never need to know whether they are sorting numbers or strings. This is the polymorphism in the tutorial: the correct `compareTo()` runs for each object's actual type.

### Numbers.java

1. Asks how many integers to sort.
2. Reads them into an `Integer[]` (wrapper class, since `Integer` implements `Comparable` and primitive `int` does not).
3. Calls `Sorting.insertionSort(...)`.
4. Prints the numbers in sorted order.

### Strings.java

1. Asks how many strings to sort.
2. Reads them into a `String[]` (one word per entry, using `scan.next()`).
3. Calls `Sorting.insertionSort(...)`, the same method used in `Numbers.java`.
4. Prints the strings in sorted order.

`String` implements `Comparable`, so no changes to `Sorting.java` are needed.

## How to Run

Requires the JDK (`javac` and `java` on your PATH). Put all three files in the same folder, then:

```
javac Sorting.java Numbers.java Strings.java
java Numbers
java Strings
```

## Example Output

**Numbers**
```
How many integers do you need to sort? 5

Enter the numbers...
3
10
-2
7
7

Your numbers in sorted order...
10 7 7 3 -2
```

**Strings**
```
How many strings do you want to sort? 3

Enter the strings (one word each)...
banana
apple
cherry

Your strings in sorted order...
cherry banana apple
```

## Notes

- Both programs call `insertionSort`, so output is in **descending** order. To see ascending order, change the call in either file to `Sorting.selectionSort(...)`.
- String comparison is case-sensitive: uppercase letters sort before lowercase, so in descending order `apple` comes before `Zebra`.
- `Strings.java` reads one word per entry. Input containing spaces is split into separate strings.

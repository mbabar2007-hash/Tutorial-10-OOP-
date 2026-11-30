//********************************************************************
//  Sorting.java
//
//  Polymorphic selection sort and insertion sort. Works on any array
//  of objects that implement Comparable (Integer, String, ...).
//********************************************************************
public class Sorting
{
   //-----------------------------------------------------------------
   //  Sorts the array into ASCENDING order using selection sort.
   //-----------------------------------------------------------------
   public static <T extends Comparable<T>> void selectionSort(T[] list)
   {
      for (int index = 0; index < list.length - 1; index++)
      {
         int min = index;
         for (int scan = index + 1; scan < list.length; scan++)
            if (list[scan].compareTo(list[min]) < 0)
               min = scan;

         // swap the smallest remaining value into its final position
         T temp = list[min];
         list[min] = list[index];
         list[index] = temp;
      }
   }

   //-----------------------------------------------------------------
   //  Sorts the array into DESCENDING order using insertion sort.
   //  (Modified from the ascending version: the comparison in the
   //  while loop is now > 0 instead of < 0, so larger values are
   //  shifted to the front.)
   //-----------------------------------------------------------------
   public static <T extends Comparable<T>> void insertionSort(T[] list)
   {
      for (int index = 1; index < list.length; index++)
      {
         T key = list[index];
         int position = index;

         // shift smaller values right until key's spot is found
         while (position > 0 && key.compareTo(list[position - 1]) > 0)
         {
            list[position] = list[position - 1];
            position--;
         }
         list[position] = key;
      }
   }
}

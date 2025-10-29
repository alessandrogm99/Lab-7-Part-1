/**
 * Lab 7 part 1 - Array Methods
 * Author: Alessandro Greco
 * Course: CISC190
 * Instructor: Prof. Rico Cassoni
 * Date: October 29, 2025
 *
 * Description:
 * This class provides several methods that operate on integer arrays,
 * such as counting, summing, finding max, reversing, and copying arrays.
 */

import java.util.Arrays;

public class ArrayMethods {

    // Lab array (do not modify)
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /** Counts elements using an enhanced-for loop. */
    public int count() {
        int counter = 0;
        for (int ignored : myArray) counter++;
        return counter;
    }

    /** Returns the sum of all elements in myArray. */
    public int sum() {
        int total = 0;
        for (int val : myArray) total += val;
        return total;
    }

    /** Returns the average of all elements in myArray. */
    public double average() {
        return (double) sum() / count();
    }

    /** Finds and returns the maximum value in myArray. */
    public int findMax() {
        int max = myArray[0];
        for (int val : myArray)
            if (val > max)
                max = val;
        return max;
    }

    /** Finds and returns the index of the first occurrence of the maximum value. */
    public int findIndexOfMax() {
        int max = myArray[0];
        int index = 0;
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > max) {
                max = myArray[i];
                index = i;
            }
        }
        return index;
    }

    /** Prints an array formatted as {a, b, c}. */
    public void print(int[] inArray) {
        System.out.print("{");
        int i;
        for (i = 0; i < inArray.length - 1; i++)
            System.out.print(inArray[i] + ", ");
        if (inArray.length > 0)
            System.out.print(inArray[i]);
        System.out.println("}");
    }

    /** Returns a reference to myArray. */
    public int[] getArray() {
        return myArray;
    }

    /** Returns a new copy of myArray using Arrays.copyOf. */
    public int[] copyArray() {
        return Arrays.copyOf(myArray, myArray.length);
    }

    /** Returns the last (right-most) index of key, or -1 if not found. */
    public int findLast(int key) {
        for (int i = myArray.length - 1; i >= 0; i--) {
            if (myArray[i] == key)
                return i;
        }
        return -1;
    }

    /**
     * Returns an array containing all indices where key appears in myArray.
     * Performs two passes: one to count occurrences, one to fill the result.
     */
    public int[] findAll(int key) {
        int count = 0;
        for (int val : myArray)
            if (val == key)
                count++;

        int[] indices = new int[count];
        int j = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == key)
                indices[j++] = i;
        }
        return indices;
    }

    /**
     * Reverses the given array in place using two-index swapping and returns it.
     * This modifies the original array reference (used in the demo).
     */
    public int[] reverseArray(int[] inArray) {
        int left = 0;
        int right = inArray.length - 1;
        while (left < right) {
            int temp = inArray[left];
            inArray[left] = inArray[right];
            inArray[right] = temp;
            left++;
            right--;
        }
        return inArray;
    }
}

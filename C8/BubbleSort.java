package C8;

import java.util.*;

public class BubbleSort {
    // An optimized version of Bubble sort
    static void bubbleSort(int arr[], int n){
        int i, j, temp;
        boolean swapped;

        // outer loop to traverse through all elements 
        for (i = 0; i< n-1; i++){
            swapped = false;

            // inner loop to compare adjacent elements
            for (j = 0; j < n -i -1; j++){
                // if the current is greater than the next element, swap them
                if (arr[j]> arr[j+1]){
                    // swap arr[j] and arr[j+1]
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swapped = true;
                }
            }

            // if no elements were swapped, the array is already sorted, break out the loop
            if (!swapped)
                break;
        }
    }

    // function to print the array
    static void printArray(int arr[], int size){
        for (int i = 0; i < size; i++)
            System.out.print(arr[i] + ' ');
        System.out.println();
    }

    public static void main(String args[]) {
        // create a scanner object to read input fromthe user
        Scanner scn = new Scanner(System.in);

        // prompt the user fir tehnumber of elements in the array
        System.out.print("Enter the number of elements: ");
        int n = scn.nextInt();

        // create an array to store elements
        int[] arr = new int[n];

        // prompt the user to input the elemnts of the array
        System.out.println("Enter the elements: ");
        for (int i = 0; i< n; i++){
            arr[i] = scn.nextInt(); // read each element
        }

        // call the bubbleSort method to sort the array
        bubbleSort(arr, n);

        // display the sorted array
        System.out.println("Sorted array: ");
        printArray(arr, n);
    }
}

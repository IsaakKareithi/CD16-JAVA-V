package C9;

import java.util.Scanner;

public class insertionsort {

    // function to sort array using insertion sort
    void sort(int arr[]) {
        int n = arr.length;

        // traverse through i to n
        for (int i = 1; i < n; ++i) {
            int key = arr[i]; // the element to be inserted
            int j = i -1 ;

            // move elements of arr[0...i-1], that are greater than kto one position ahaead of their current position
            while (j >= 0 && arr[j] > key){
                arr[j+1] = arr[j];
                j = j -1;
            }
            arr[j+1] = key; // insert the key at its correct position
        }
    }


    // a utility function to print the arrayof size n
    static void printArray(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n; ++i)
            System.out.print(arr[i]+ " ");
        System.out.println();
    }

    public static void main(String args[]){
        // create a Scanner object to read input from the user
        Scanner scn = new Scanner(System.in);

        // prompt te user to input the number of elements in te array
        System.out.print("Enter the number of elements: ");
        int n = scn.nextInt();

        // create an array of size n
        int arr[] = new int[n];

        // prompt the user to input elements of the array
        System.out.println("Enter the elements off the array: ");
        for (int i = 0; i < n; ++i){
            arr[ i ] = scn.nextInt(); // read each element
        }

        // create an instance of insertionssort
        insertionsort ob = new insertionsort();

        // call the sort method to sort the array
        ob.sort(arr);

        // print the sorted arrat
        System.out.println("Sorted array: ");
        printArray(arr);
    }
}
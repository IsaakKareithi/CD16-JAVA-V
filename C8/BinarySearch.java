package C8;

import java.util.Scanner;

public class BinarySearch {
    // returnss index of x if it is present in arr[]
    int binarySearch(int arr[], int x) {
        int l = 0, r= arr.length - 1;
        while (l <= r){
            int m = l + (r-1)/2;

            // check if x is present at mid
            if (arr[m] == x)
                return m;

            // if x is greater ignore left half
            if (arr[m] < x)
                l = m + 1;

            //if x is smaller, ignore right half
            else
                r = m -1;
        }

        // if we reach here, then element was not present 
        return -1;
    }

    public static void main(String args[]) {
        Scanner scn = new Scanner(System.in);

        // prompt the user to enter the size of the array
        System.out.print("Enter the number of elements in the array: ");
        int n  = scn.nextInt();

        // create an array anf prompt the user to input its elements 
        int arr[] = new int[n];
        System.out.println("Enter the elements of the array (sorted in ascending order): ");

        for (int i = 0; i<n; i++){
            arr[i] = scn.nextInt();
        }

        //prompt the user to input the element to be searched
        System.out.print("Enter the element to be searched: ");
        int x = scn.nextInt();

        BinarySearch ob = new BinarySearch();
        int result = ob.binarySearch(arr, x);

        // output the result of the search
        if (result == -1)
            System.out.println("Element is not present in the array");
        else
            System.out.println("Element is present at index " + result);
    } 
}

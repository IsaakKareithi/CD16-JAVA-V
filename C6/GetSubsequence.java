import java.util.*;

public class GetSubsequence {

    // recursive function to print all possible subsequnces for a given array
    public static void printSubsequences(int[] arr, int index, ArrayList<Integer> path) {

        // print the subseuence wwhen reaching the leaf of the recursion tree
        if (index == arr.length) {

                // condition to avoid printing an empty subsequence
                if (path.size() > 0) {
                    System.out.println(path);
                }
                } else{
                    // subsequence without including the element at the current
                    printSubsequences (arr, index+1, path);

                    // include the element at the current index in the subsequence
                    path.add(arr[index]);

                    // subsequence including the elment at the current index
                    printSubsequences(arr, index+1, path);

                    // backtrack to remove the recently added element 
                    path.remove(path.size() -1);
                }
            }

        // main method - entry point of the program
        public static void main(String[] args) {

            // define the array for which subsequences are to be printed
            int[] arr = { 1, 2, 3 };

            // create an auxiliary space to store each path (subsequence)
            ArrayList<Integer> path = new ArrayList<>();

            // call the ethod to print all subsequences
            printSubsequences(arr, 0, path);

    }
}
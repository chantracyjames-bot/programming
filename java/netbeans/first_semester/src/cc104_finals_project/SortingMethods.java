/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cc104_finals_project;

/**
 *
 * @author tracy
 */
public class SortingMethods {
    // 1. Bubble Sort
    public static void bubbleSort(int[] arr) {      // Explanation ng Joke
        int n = arr.length;                         // gathers the size of the array to be sorted
        for (int i = 0; i < n - 1; i++) {           // the main loop, goes over the size of the array
                                                    // takes O(n^2) time
            boolean swapped = false;                // a flag that dictates if any sorting occured
            for (int j = 0; j < n - 1 - i; j++) {   // the sub-loop, compares adjacent two pairs
                if (arr[j] > arr[j + 1]) {          // swaps the pair if they are not sorted
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;                 // sets the boolean flag as true
                }
            }

            if (!swapped) {                         // stops the loop if no sorting occured
                break;                              // meaning, everything is in the correct placements
            }
        }
    }

    // 2. Selection Sort
    public static void selectionSort(int[] arr) {   // Explanation ng Joke Season 2
        int n = arr.length;                         // gathers the size of the array to be sorted                
        // i marks the target slot at the end of the current unsorted region
        for (int i = n - 1; i > 0; i--) {           // the main loop, takes O(n^2) time
                                                    // i marks the next element to be swapped
            int bestItem = i;                       // used to find the current largest element
            for (int j = 0; j < i; j++) {           // a sub-loop, used to scan for the largest element
                if (arr[j] > arr[bestItem]) {       // if a larger element is found, swaps it
                    bestItem = j;
                }
            }

            if (bestItem != i) {                    // swaps the elements if not the same value
                int temp = arr[i];
                arr[i] = arr[bestItem];
                arr[bestItem] = temp;
            }
        }
    }

    // 3. Insertion Sort
    public static void insertionSort(int[] arr) {   // Explanationtory sentences
        int n = arr.length;                         // gathers the size of the array to be sorted
        for (int i = 1; i < n; i++) {               // the main loop, takes O(n^2) time
            int k = arr[i];                         // stores the value at i
            int j = i - 1;                          // represents the value before i, the pseudo-sorted elemnts
            while (j >= 0 && arr[j] > k) {          // the sub-loop, subtracts and finds the sorted position of 
                arr[j + 1] = arr[j];                // shifts all elements to the right
                j--;
            }
            arr[j + 1] = k;                         // places the element to the correct position
        }
    }

    // 4. Merge Sort
    public static void mergeSort(int[] arr, int l, int r) { // Na para bang explanation
        if (l < r) {                                        // checks if the range have at least two elements
            int m = (l + r) / 2;                            // gathers the midpoint of the two indexes
            mergeSort(arr, l, m);                           // recursively sorts the first and second halves
            mergeSort(arr, m + 1, r);                       // takes O(n log n) time
            merge(arr, l, m, r);                            // merges the sorted halves
        }
    }
    
    private static void merge(int[] arr, int l, int m, int r) { // the merger function
        int n1 = m - l + 1;                                     // gathers the length of the left sub-array
        int n2 = r - m;                                         // gathers the length of the right sub-array

        int[] L = new int[n1];                                  // a temporary array to hold the left half
        int[] R = new int[n2];                                  // a temporary array to hold the right half

        for (int i = 0; i < n1; ++i) {                          // copies elements from the left halve to L
            L[i] = arr[l + i];
        }

        for (int j = 0; j < n2; ++j) {                          // copies elements from the right halve to R
            R[j] = arr[m + 1 + j];
        }

        int i = 0, j = 0;                                       // initial indexes of first and second subarrays
        int k = l;                                              // initializes to the starting index of l in array a

        while (i < n1 && j < n2) {                              // loops while R and L still have unmerged elements
            if (L[i] <= R[j]) {                                 // writes L[i] into a[k]
                                                                // advances i when L[i] is smaller than or equal to R[j]
                arr[k] = L[i];
                i++;
            }
            else {                                              // writes R[j] into a[k]
                                                                // advances j when R[j] is smaller than L[i]
                arr[k] = R[j];
                j++;
            }
            k++;                                                // advances k to the next slot in arr
        }

        while (i < n1) {                                        // copies any remaining elements from L into arr when R is exhausted first
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {                                        // copies any remaining elements from R into arr when L is exhausted first
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // 5. Quicksort
    public static void quickSort(int[] arr, int low, int high) {    // main function, takes O(n^2) time
        if (low < high) {                                           // checks if the array has at least two elements

            int pi = partition(arr, low, high);                     // pi is the partition return index of pivot

            quickSort(arr, low, pi - 1);                            // recursion calls for smaller element
            quickSort(arr, pi + 1, high);                           // recursion calls for greater or equals elements
        }
    }

    private static int partition(int[] arr, int low, int high) {    // partition function
        int pivot = arr[high];                                      // chooses the pivot, the rightmost element

        int i = low - 1;                                            // index of smaller element
                                                                    // indicates the right position of pivot found so far

        for (int j = low; j <= high - 1; j++) {                     // traverse arr[low..high] and move all smaller elements to the left side.
                                                                    // elements from low to i are smaller after every iteration
            if (arr[j] < pivot) {
                i++;                 
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];                                      // move pivot after smaller elements
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;                                               // return its position
    }

    // 6. Heap Sort
    public static void heapSort(int[] arr) {                // final one lesgo, takes O(n log n) time
        int n = arr.length;                                 // gathers the size of the array

        for (int i = n / 2 - 1; i >= 0; i--) {              // builds max-heap bottom-up from last non-leaf node to root 0
            heapify(arr, n, i);                             // ensures subtree rooted at i satisfies max-heap order
        }

        for (int i = n - 1; i > 0; i--) {                   // extracts max element one by one from back of heap
            int temp = arr[0];                              // saves current largest element 
            arr[0] = arr[i];                                // moves last active element to root 0
            arr[i] = temp;                                  // places largest element in its final sorted position at i

            heapify(arr, i, 0);                           // restores max-heap on reduced heap of size i
        }
    }

    private static void heapify(int[] arr, int n, int i) {  // restores max-heap property for subtree rooted at i (heap size n)

        int largest = i;                                    // assumes the current root node i is the largest
        int l = 2 * i + 1;                                  // index of the left child in a 0-based array heap
        int r = 2 * i + 2;                                  // index of the right child in a 0-based array heap

        if (l < n && arr[l] > arr[largest]) {               // checks if left child exists and is greater than current largest
            largest = l;                                    // updates largest index to the left child
        }

        if (r < n && arr[r] > arr[largest]) {               // checks if right child exists and is greater than current largest
            largest = r;                                    // updates largest index to the right child
        }

        if (largest != i) {                                 // if a child is larger than the root, swap them
            int temp = arr[i];                              // saves root value in temp
            arr[i] = arr[largest];                          // moves largest child value up to root i
            arr[largest] = temp;                            // places old root value into largest child's slot

            heapify(arr, n, largest);                       // recursively heapifies the affected subtree
        }
    }
}

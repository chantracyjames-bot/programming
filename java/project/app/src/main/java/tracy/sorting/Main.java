package tracy.sorting;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static Scanner in = new Scanner(System.in);
    private static int[] originalArr;
    private static int[] bubbleArr;
    private static int[] selectionArr;
    private static int[] insertionArr;
    private static int[] mergeArr;
    private static int[] quickArr;
    private static int[] heapArr;

    private static void gatherUserInput() {
        try {
            System.out.print("Enter number of items: ");
            int len = in.nextInt();
            in.nextLine();

            if (len < 1) {
                throw new NegativeArraySizeException();
            }

            originalArr = new int[len];
            for (int i = 0; i < len; i++) {
                System.out.print("Enter Number #" + (i + 1) + ": ");
                originalArr[i] = in.nextInt();
                in.nextLine();
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input.");
            System.exit(1);
        } catch (NegativeArraySizeException e) {
            System.out.println("No items to sort.");
            System.exit(1);
        }
    }

    private static void sortShowcase() {
        // 1. Bubble Sort
        bubbleArr = originalArr.clone();
        SortingAlgorithms.bubbleSort(bubbleArr);

        // 2. Selection Sort (max-to-end version)
        selectionArr = originalArr.clone();
        SortingAlgorithms.selectionSort(selectionArr);

        // 3. Insertion Sort
        insertionArr = originalArr.clone();
        SortingAlgorithms.insertionSort(insertionArr);

        // 4. Merge Sort
        mergeArr = originalArr.clone();
        SortingAlgorithms.mergeSort(mergeArr, 0, mergeArr.length - 1);

        // 5. Quick Sort
        quickArr = originalArr.clone();
        SortingAlgorithms.quickSort(quickArr, 0, quickArr.length - 1);

        // 6. Heap Sort
        heapArr = originalArr.clone();
        SortingAlgorithms.heapSort(heapArr);
    }

    private static void printShowcase() {
        System.out.println();
        System.out.println("0. Original Array :" + Arrays.toString(originalArr));
        System.out.println("1. Bubble Sort    :" + Arrays.toString(bubbleArr));
        System.out.println("2. Selection Sort :" + Arrays.toString(selectionArr));
        System.out.println("3. Insertion Sort :" + Arrays.toString(insertionArr));
        System.out.println("4. Merge Sort     :" + Arrays.toString(mergeArr));
        System.out.println("5. Quick Sort     :" + Arrays.toString(quickArr));
        System.out.println("6. Heap Sort      :" + Arrays.toString(heapArr));
    }

    public static void main(String[] args) {
        gatherUserInput();
        sortShowcase();
        printShowcase();
    }
}

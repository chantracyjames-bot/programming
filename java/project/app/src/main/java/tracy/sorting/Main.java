package tracy.sorting;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.Random;

public class Main {

    private static final String[] ALGORITHM_NAMES = {
        "Bubble Sort",
        "Selection Sort",
        "Insertion Sort",
        "Merge Sort",
        "Quick Sort",
        "Heap Sort"
    };

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> promptAndLaunch());
    }

    private static void promptAndLaunch() {
        String input = JOptionPane.showInputDialog(
            null,
            "Enter array elements separated by commas (or leave blank to generate 15 random numbers):\nExample: 45, 12, 89, 3, 27, 64, 18",
            "Input Array Configuration",
            JOptionPane.QUESTION_MESSAGE
        );

        // If user cancelled the dialog
        if (input == null) {
            System.exit(0);
        }

        int[] inputArray;
        try {
            if (input.trim().isEmpty()) {
                inputArray = generateRandomArray(15);
            } else {
                inputArray = Arrays.stream(input.split(","))
                                    .map(String::trim)
                                    .mapToInt(Integer::parseInt)
                                    .toArray();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                null,
                "Invalid input format! Please enter numbers separated by commas.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
            promptAndLaunch();
            return;
        }

        if (inputArray.length == 0) {
            JOptionPane.showMessageDialog(null, "Array cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            promptAndLaunch();
            return;
        }

        launchSimultaneousVisualizers(inputArray);
    }

    private static void launchSimultaneousVisualizers(int[] inputArray) {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Rectangle usableBounds = ge.getMaximumWindowBounds();

        int gap = 8;
        int beforeWidth = Math.min(340, usableBounds.width / 4);
        int beforeHeight = Math.min(300, usableBounds.height / 2);

        // 1. Show the Before Sorting (unsorted) array window
        SortingGUI beforeWindow = new SortingGUI(
            "Before Sorting (Unsorted)",
            inputArray,
            usableBounds.x + gap,
            usableBounds.y + gap
        );
        beforeWindow.setSize(beforeWidth, beforeHeight);
        beforeWindow.setVisible(true);

        // 2. Arrange the 6 algorithm windows in a 2x3 grid in the remaining space
        int cols = 3;
        int rows = 2;
        int gridAreaX = usableBounds.x + beforeWidth + gap * 2;
        int gridAreaWidth = Math.max(300, usableBounds.width - beforeWidth - gap * 3);

        int winWidth = Math.min(380, (gridAreaWidth - gap * (cols - 1)) / cols);
        int winHeight = Math.min(300, (usableBounds.height - gap * (rows + 1)) / rows);

        int startX = gridAreaX + Math.max(0, (gridAreaWidth - (cols * winWidth + (cols - 1) * gap)) / 2);
        int startY = usableBounds.y + Math.max(gap, (usableBounds.height - (rows * winHeight + (rows - 1) * gap)) / 2);

        SortingGUI[] windows = new SortingGUI[6];
        for (int i = 0; i < 6; i++) {
            int col = i % cols;
            int row = i / cols;
            int x = startX + col * (winWidth + gap);
            int y = startY + row * (winHeight + gap);

            windows[i] = new SortingGUI(ALGORITHM_NAMES[i], i, inputArray, x, y);
            windows[i].setSize(winWidth, winHeight);
            windows[i].setVisible(true);
        }

        for (SortingGUI window : windows) {
            window.startSortingProcess();
        }
    }

    private static int[] generateRandomArray(int size) {
        Random rand = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(85) + 15;
        }
        return arr;
    }
}
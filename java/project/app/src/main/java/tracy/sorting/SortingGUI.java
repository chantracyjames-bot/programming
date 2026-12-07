package tracy.sorting;

import javax.swing.*;
import java.awt.*;

public class SortingGUI extends JFrame {

    private final int algorithmIndex;
    private final String algoName;
    private final int[] arrayCopy;
    private final BarPanel barPanel = new BarPanel();
    private final JLabel algoHeaderLabel;
    private final JLabel statusLabel = new JLabel("Status: Ready", SwingConstants.CENTER);

    public SortingGUI(String algoName, int algorithmIndex, int[] inputArray, int windowX, int windowY) {
        super(algoName);
        this.algoName = algoName;
        this.algorithmIndex = algorithmIndex;
        this.arrayCopy = inputArray.clone();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 300);
        setLocation(windowX, windowY);

        setLayout(new BorderLayout(5, 5));

        algoHeaderLabel = new JLabel(algoName, SwingConstants.CENTER);
        algoHeaderLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        algoHeaderLabel.setBorder(BorderFactory.createEmptyBorder(6, 6, 2, 6));
        add(algoHeaderLabel, BorderLayout.NORTH);

        add(barPanel, BorderLayout.CENTER);

        statusLabel.setBorder(BorderFactory.createEmptyBorder(4, 5, 6, 5));
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        add(statusLabel, BorderLayout.SOUTH);

        barPanel.updateBars(arrayCopy.clone(), -1, -1);
    }

    public SortingGUI(String titleLabel, int[] inputArray, int windowX, int windowY) {
        super(titleLabel);
        this.algorithmIndex = -1;
        this.algoName = titleLabel;
        this.arrayCopy = inputArray.clone();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 300);
        setLocation(windowX, windowY);

        setLayout(new BorderLayout(5, 5));

        algoHeaderLabel = new JLabel(titleLabel, SwingConstants.CENTER);
        algoHeaderLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        algoHeaderLabel.setBorder(BorderFactory.createEmptyBorder(6, 6, 2, 6));
        add(algoHeaderLabel, BorderLayout.NORTH);

        add(barPanel, BorderLayout.CENTER);

        statusLabel.setText("Original Input (" + arrayCopy.length + " items): " + java.util.Arrays.toString(arrayCopy));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(4, 5, 6, 5));
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        add(statusLabel, BorderLayout.SOUTH);

        barPanel.updateBars(arrayCopy.clone(), -1, -1);
    }

    public void startSortingProcess() {
        new Thread(() -> {
            try {
                SwingUtilities.invokeLater(() -> statusLabel.setText("Status: Sorting..."));

                long startNs = System.nanoTime();
                runAlgorithm(algorithmIndex, arrayCopy);
                long elapsedNs = System.nanoTime() - startNs;
                double elapsedMs = elapsedNs / 1_000_000.0;

                SwingUtilities.invokeLater(() -> {
                    statusLabel.setText(String.format("Done! Time: %.3f ms", elapsedMs));
                    barPanel.updateBars(arrayCopy.clone(), -1, -1);
                });
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }

    private void runAlgorithm(int index, int[] target) {
        switch (index) {
            case 0 -> SortingMethods.bubbleSort(target);
            case 1 -> SortingMethods.selectionSort(target);
            case 2 -> SortingMethods.insertionSort(target);
            case 3 -> {
                if (target.length > 0) {
                    SortingMethods.mergeSort(target, 0, target.length - 1);
                }
            }
            case 4 -> {
                if (target.length > 0) {
                    SortingMethods.quickSort(target, 0, target.length - 1);
                }
            }
            case 5 -> SortingMethods.heapSort(target);
            default -> throw new IllegalArgumentException("Invalid algorithm index: " + index);
        }
    }
}
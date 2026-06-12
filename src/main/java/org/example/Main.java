package org.example;

import java.util.Arrays;
import java.util.Random;

public class Main {


    public static void main(String[] args) {
        System.out.println("Part 1: Basic Test");

        int[] smallArray = {3, 1, 2, 4};
        System.out.println("Small Array:");
        insertionSort(smallArray);

        int[] singleElement = {1};
        System.out.println("\nSingle Element Array:");
        insertionSort(singleElement);

        int[] emptyArray = {};
        System.out.println("\nEmpty Array:");
        insertionSort(emptyArray);

        System.out.println("\nPart 2: Time Analysis");

        // Best Case: Nearly Sorted Array
        int[] nearlySorted = {1, 2, 3, 4, 6, 5};
        long startBest = System.nanoTime();
        insertionSortSilent(nearlySorted);
        long endBest = System.nanoTime();
        System.out.println("Best-Case (Nearly Sorted) Time: " + (endBest - startBest) + " ns");

        // Worst Case: Reversed Array
        int[] reversed = {6, 5, 4, 3, 2, 1};
        long startWorst = System.nanoTime();
        insertionSortSilent(reversed);
        long endWorst = System.nanoTime();
        System.out.println("Worst-Case (Reversed) Time:     " + (endWorst - startWorst) + " ns");

        System.out.println("\n Part 3: Average Test using Random");

        int[] sizes = {100, 1000, 3000};

        for (int size : sizes) {
            long totalTime = 0;
            int runs = 5;

            for (int i = 0; i < runs; i++) {
                int[] randomArray = generateRandomArray(size);
                long start = System.nanoTime();
                insertionSortSilent(randomArray);
                long end = System.nanoTime();
                totalTime += (end - start);
            }

            long averageTime = totalTime / runs;
            System.out.println("Average time for size " + size + " (" + runs + " runs): " + averageTime + " ns");
        }

        System.out.println("\nPart 4: Stability Test");

        TestData[] stabilityArray = {
                new TestData(3, "Apple"),
                new TestData(2, "Banana"),
                new TestData(2, "Cherry"),
                new TestData(1, "Date")
        };

        System.out.println("Before Sort: " + Arrays.toString(stabilityArray));
        insertionSortObjects(stabilityArray);
        System.out.println("After Sort:  " + Arrays.toString(stabilityArray));
        System.out.println("Proof: 'Banana' remains before 'Cherry', preserving relative order of identical keys.");
    } // End of main method


    // Standerd Insertion Sort
    public static void insertionSort(int[] arr) {
        System.out.println("  Non-sorted: " + Arrays.toString(arr));
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
        System.out.println("  Sorted:     " + Arrays.toString(arr));
    }

    // Silent Sort
    public static void insertionSortSilent(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    // Sort Objects
    public static void insertionSortObjects(TestData[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            TestData key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].key > key.key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    // Random Array Helper
    public static int[] generateRandomArray(int size) {
        Random rand = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(10000);
        }
        return arr;
    }

    // --- NESTED DATA STRUCTURE FOR STABILITY ---
    static class TestData {
        int key;
        String label;

        TestData(int key, String label) {
            this.key = key;
            this.label = label;
        }

        @Override
        public String toString() {
            return "(" + key + ", " + label + ")";
        }
    }
}
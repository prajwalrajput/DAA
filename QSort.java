import java.util.Random;

public class QSort {
    static int detSteps = 0;  // Step counter for deterministic QuickSort
    static int randSteps = 0; // Step counter for randomized QuickSort

    // ----------------- RANDOMIZED QUICK SORT -----------------
    static void randQS(int[] arr, int low, int high) {
        if (low < high) {
            randSteps++; // counting recursive call
            Random rd = new Random();
            int pi = rd.nextInt(high - low + 1) + low;  // random pivot
            randSteps++; // pivot selection step
            int temp = arr[pi];
            arr[pi] = arr[high];
            arr[high] = temp;
            pi = partitionRand(arr, low, high);
            randQS(arr, low, pi - 1);
            randQS(arr, pi + 1, high);
        }
    }

    static int partitionRand(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            randSteps++; // loop comparison
            if (arr[j] < pivot) {
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                randSteps++; // swap step
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        randSteps++; // final swap
        return i + 1;
    }

    // ----------------- DETERMINISTIC QUICK SORT -----------------
    static void detQS(int[] arr, int low, int high) {
        if (low < high) {
            detSteps++; // counting recursive call
            int pi = partitionDet(arr, low, high);
            detQS(arr, low, pi - 1);
            detQS(arr, pi + 1, high);
        }
    }

    static int partitionDet(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            detSteps++; // loop comparison
            if (arr[j] < pivot) {
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                detSteps++; // swap step
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        detSteps++; // final swap
        return i + 1;
    }

    // ----------------- MAIN -----------------
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,5,4,6,7};
        int[] arr2 = arr1.clone();

        // Deterministic QuickSort
        detQS(arr1, 0, arr1.length - 1);
        System.out.println("Deterministic QuickSort Result:");
        for (int x : arr1) System.out.print(x + " ");
        System.out.println("\nSteps (Deterministic): " + detSteps);

        // Randomized QuickSort
        randQS(arr2, 0, arr2.length - 1);
        System.out.println("\nRandomized QuickSort Result:");
        for (int x : arr2) System.out.print(x + " ");
        System.out.println("\nSteps (Randomized): " + randSteps);
    }
}

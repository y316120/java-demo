import java.util.Arrays;
import java.util.Random;

public class RandomizedQuickSortDemo {
    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        int[] numbers = {42, 17, 8, 99, 23, 4, 16, 55, 31, 10};

        System.out.println("排序前: " + Arrays.toString(numbers));
        randomizedQuickSort(numbers, 0, numbers.length - 1);
        System.out.println("排序后: " + Arrays.toString(numbers));
    }

    private static void randomizedQuickSort(int[] array, int left, int right) {
        if (left >= right) {
            return;
        }

        int pivotIndex = randomPartition(array, left, right);
        randomizedQuickSort(array, left, pivotIndex - 1);
        randomizedQuickSort(array, pivotIndex + 1, right);
    }

    private static int randomPartition(int[] array, int left, int right) {
        int randomIndex = left + RANDOM.nextInt(right - left + 1);
        swap(array, randomIndex, right);
        return partition(array, left, right);
    }

    private static int partition(int[] array, int left, int right) {
        int pivot = array[right];
        int smallerBoundary = left - 1;

        for (int current = left; current < right; current++) {
            if (array[current] <= pivot) {
                smallerBoundary++;
                swap(array, smallerBoundary, current);
            }
        }

        swap(array, smallerBoundary + 1, right);
        return smallerBoundary + 1;
    }

    private static void swap(int[] array, int first, int second) {
        if (first == second) {
            return;
        }

        int temp = array[first];
        array[first] = array[second];
        array[second] = temp;
    }
}

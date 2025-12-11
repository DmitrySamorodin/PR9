public class SortingTest {
    public static void main(String[] args) {
        int size = 100000;
        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            numbers[i] = (int)(Math.random() * 1000000);
        }

        StopWatch timer = new StopWatch();
        selectionSort(numbers);
        timer.stop();

        System.out.println("Размер массива: " + size);
        System.out.println("Время сортировки: " + timer.getElapsedTime() + " мс");

        boolean sorted = isSorted(numbers);
        System.out.println("Массив отсортирован: " + sorted);
    }

    static void selectionSort(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
        }
    }

    static boolean isSorted(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] > array[i + 1]) {
                return false;
            }
        }
        return true;
    }
}

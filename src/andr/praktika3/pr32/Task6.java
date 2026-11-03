package andr.praktika3.pr32;

public class Task6 {

    public static void main(String[] args) {

        int[] numbers = new int[100000];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * 100000);
        }

        StopWatch stopwatch = new StopWatch();

        stopwatch.start();

        selectionSort(numbers);

        stopwatch.stop();

        System.out.println(
                "Время сортировки: "
                        + stopwatch.getElapsedTime()
                        + " мс"
        );
    }

    public static void selectionSort(int[] numbers) {

        for (int i = 0; i < numbers.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[j] < numbers[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = numbers[i];
            numbers[i] = numbers[minIndex];
            numbers[minIndex] = temp;
        }
    }
}
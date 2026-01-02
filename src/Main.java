import java.util.Arrays;

public class Main {

    // find maximum of array
    static Number findMaximum(Number[] numbers) {
        Number max = numbers[0];
        for (Number number : numbers) {
            if (Double.parseDouble(max.toString())
                    < Double.parseDouble(number.toString())) {
                max = number;
            }
        }
        return max;
    }

    // find any one duplicate number
    static Object findDuplicate(Object[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {

                if (numbers[i].equals(numbers[j])) {
                    return numbers[j];
                }

            }
        }
        return null;
    }

    // find all duplicate numbers
    static Object[] arrayVerags(Object[] data) {

        Object[] result = new Object[data.length];
        int index = 0;

        for (int i = 0; i < data.length; i++) {
            for (int j = i + 1; j < data.length; j++) {

                if (data[i].equals(data[j])) {
                    result[index++] = data[j];

                }

            }
        }

        return Arrays.copyOf(result, index);
    }

    public static void main(String[] args) {

        Object[] nums = {1, 2, 3, 4, 2, 5, 3};

        System.out.println("Any one duplicate: " + findDuplicate(nums));
        System.out.println("All duplicates: " + Arrays.toString(arrayVerags(nums)));
    }
}

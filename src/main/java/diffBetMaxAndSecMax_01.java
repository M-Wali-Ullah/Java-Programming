public class diffBetMaxAndSecMax_01 {
    /*
    1. Given an array:

    numbers[] = {11, 7, 2, 15, 6}

    Find the difference between the maximum and second maximum value.

    ✅ Output:4
     */
    public static void main(String[] args) {
        int[] numbers = {11, 7, 2, 15, 6};
        int max = numbers[0];
        int secondMax = numbers[0];

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > max) {
                secondMax = max;
                max = numbers[i];
            } else if (secondMax < numbers[i] && numbers[i] < max) {
                secondMax = numbers[i];
            }
        }

        int diffBetMaxAndSecondMax = max - secondMax;
        System.out.println(diffBetMaxAndSecondMax);
    }


}

public class numberOfFrequency_04 {
    /*
    4. Given an array with repeating elements:
    numbers[] = {1, 2, 2, 3, 3, 3, 4, 4, 4, 4}
    Count the occurrence of each number.

    ✅ Output:
    1: 1
    2: 2
    3: 3
    4: 4
     */
    public static void main(String[] args) {
        int[] numbers = {1, 2, 2, 3, 3, 3, 4, 4, 4, 4};

        for (int i = 0; i < numbers.length; i++) {
            int count = 0;
            boolean alreadyCounted = false;
            int num = numbers[i];
            for (int j = 0; j < i; j++) {
                if (numbers[j] == num) {
                    alreadyCounted = true;
                    break;
                }
            }

            if (!alreadyCounted) {
                for (int number : numbers) {
                    if (number == num) {
                        count++;
                    }
                }
                System.out.println(num + ": " + count);
            }
        }
    }
}

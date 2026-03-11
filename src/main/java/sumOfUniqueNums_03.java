public class sumOfUniqueNums_03 {
    /*
    3. Given an array with duplicates:

    numbers[] = {11, 7, 7, 11, 2, 15, 6, 6}

    Remove all duplicate values and then calculate the sum of the unique elements.

    ✅ Output:41
     */
    public static void main(String[] args) {
        int[] numbers = {11, 7, 7, 11, 2, 15, 6, 6};

        int sumOfUniqueNums = 0;

        for (int i = 0; i < numbers.length; i++) {
            boolean isDuplicate = false;

            for (int j = 0; j < i; j++) {
                if (numbers[j] == numbers[i]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                sumOfUniqueNums += numbers[i];
            }
        }

        System.out.println(sumOfUniqueNums);
    }
}
